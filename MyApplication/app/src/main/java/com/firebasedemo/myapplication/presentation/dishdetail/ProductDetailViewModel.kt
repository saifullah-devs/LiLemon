package com.firebasedemo.myapplication.presentation.dishdetail


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.firebasedemo.myapplication.domain.models.Product
import com.firebasedemo.myapplication.data.remote.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class DetailUiState {
    object Loading : DetailUiState()
    data class Success(val product: Product) : DetailUiState()
    data class Error(val message: String) : DetailUiState()
}

class ProductDetailViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    fun fetchProductDetails(productId: String) {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            try {
                val response = RetrofitClient.menuApi.getDishDetails(productId)

                if (response.isSuccessful && response.body() != null) {
                    _uiState.value = DetailUiState.Success(response.body()!!.dish)
                } else {
                    _uiState.value = DetailUiState.Error("Failed to load dish details.")
                }
            } catch (e: Exception) {
                _uiState.value = DetailUiState.Error("Network Error. Please try again.")
            }
        }
    }
}