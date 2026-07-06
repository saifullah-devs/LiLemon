package com.firebasedemo.myapplication.presentation.menu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.firebasedemo.myapplication.data.remote.*
import com.firebasedemo.myapplication.domain.models.Category
import com.firebasedemo.myapplication.domain.models.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.joinAll

sealed class MenuUiState {
    object Loading : MenuUiState()
    data class Success(
        val categories: List<Category>,
        val menu: List<Product>,
        val selectedCategory: String
    ) : MenuUiState()
    data class Error(val message: String) : MenuUiState()
}

class MenuViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<MenuUiState>(MenuUiState.Loading)
    val uiState: StateFlow<MenuUiState> = _uiState.asStateFlow()

    private var categories: List<Category> = emptyList()
    private var allMenu: List<Product> = emptyList()
    private var currentCategory: String = "All"

    init {
        fetchMenuData()
    }

    fun fetchMenuData() {
        viewModelScope.launch {
            _uiState.value = MenuUiState.Loading

            val job1 = launch { fetchCategories() }
            val job2 = launch { fetchMenu() }

            joinAll(job1, job2)

            _uiState.value = MenuUiState.Success(
                categories = categories,
                menu = allMenu,
                selectedCategory = currentCategory
            )
        }
    }

    fun filterByCategory(categoryName: String) {
        currentCategory = categoryName

        val filteredMenu = if (categoryName == "All") {
            allMenu
        } else {
            allMenu.filter { it.category?.name == categoryName }
        }

        _uiState.value = MenuUiState.Success(
            categories = categories,
            menu = filteredMenu,
            selectedCategory = currentCategory
        )
    }

    private suspend fun fetchCategories() {
        try {
            val res = RetrofitClient.menuApi.getCategories()
            if (res.isSuccessful) categories = res.body()?.categories ?: emptyList()
        } catch (e: Exception) {
            print(e)
        }
    }

    private suspend fun fetchMenu() {
        try {
            val res = RetrofitClient.menuApi.getMenu()
            if (res.isSuccessful) {
                allMenu = res.body()?.menu ?: emptyList()
            }
        } catch (e: Exception) {
            print(e)
        }
    }
}