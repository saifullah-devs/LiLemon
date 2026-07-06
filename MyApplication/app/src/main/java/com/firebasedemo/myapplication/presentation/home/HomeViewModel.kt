package com.firebasedemo.myapplication.presentation.home


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.firebasedemo.myapplication.data.remote.*
import com.firebasedemo.myapplication.domain.models.Category
import com.firebasedemo.myapplication.domain.models.Product
import com.firebasedemo.myapplication.domain.models.WeeklySpecial
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.joinAll

// Represents the different states of the Home Screen
sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(
        val categories: List<Category>,
        val weeklySpecials: List<WeeklySpecial>,
        val menu: List<Product>
    ) : HomeUiState()
    data class Error(val message: String) : HomeUiState()
}
class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    // Separate state variables for each component
    private var categories: List<Category> = emptyList()
    private var weeklySpecials: List<WeeklySpecial> = emptyList()
    private var menu: List<Product> = emptyList()

    init {
        fetchHomeData()
    }

    fun fetchHomeData() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading

            val job1 = launch { fetchCategories() }
            val job2 = launch { fetchWeeklySpecials() }
            val job3 = launch { fetchMenu() }

            joinAll(job1, job2, job3)

            _uiState.value = HomeUiState.Success(
                categories = categories,
                weeklySpecials = weeklySpecials,
                menu = menu
            )
        }
    }

    private suspend fun fetchCategories() {
        try {
            val res = RetrofitClient.menuApi.getCategories()
            if (res.isSuccessful) categories = res.body()?.categories ?: emptyList()
        } catch (e: Exception) {
            print(e);
        }
    }

    private suspend fun fetchWeeklySpecials() {
        try {
            val res = RetrofitClient.menuApi.getWeeklySpecials()
            if (res.isSuccessful) weeklySpecials = res.body()?.weekly_specials ?: emptyList()
        } catch (e: Exception) {
            print(e);

        }
    }

    private suspend fun fetchMenu() {
        try {
            val res = RetrofitClient.menuApi.getMenu()
            if (res.isSuccessful) menu = res.body()?.menu ?: emptyList()
        } catch (e: Exception) {
            print(e);
        }
    }
}