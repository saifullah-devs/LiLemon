package com.firebasedemo.myapplication.presentation.auth

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.firebasedemo.myapplication.core.utils.SessionManager
import com.firebasedemo.myapplication.domain.models.AuthRequest
import com.firebasedemo.myapplication.data.remote.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    object Success : AuthState()
    data class Error(val message: String) : AuthState()
}

class AuthViewModel : ViewModel() {
    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    fun login(context: Context, email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            try {
                val response = RetrofitClient.authApi.login(AuthRequest(email, password))
                val body = response.body()

                if (response.isSuccessful && body?.session != null) {
                    val token = body.session.access_token

                    val sessionManager = SessionManager(context)
                    sessionManager.saveToken(token)

                    _authState.value = AuthState.Success
                } else {
                    _authState.value = AuthState.Error("Login failed. Check credentials.")
                }
            } catch (e: Exception) {
                _authState.value = AuthState.Error("Network error: ${e.localizedMessage}")
            }
        }
    }

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            try {
                val response = RetrofitClient.authApi.register(AuthRequest(email, password, name))
                if (response.isSuccessful) {
                    _authState.value = AuthState.Success
                } else {
                    _authState.value = AuthState.Error("Registration failed. Try again.")
                }
            } catch (e: Exception) {
                _authState.value = AuthState.Error("Network error: ${e.localizedMessage}")
            }
        }
    }

    fun logout(context: Context) {
        viewModelScope.launch {
            val sessionManager = SessionManager(context)
            sessionManager.clearSession()
            _authState.value = AuthState.Idle
        }
    }

    fun resetState() {
        _authState.value = AuthState.Idle
    }
}