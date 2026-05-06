package com.example.chefconnect.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.chefconnect.data.repository.MealRepository
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class)
class MealViewModel(private val repository: MealRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<MealState>(MealState.Loading)
    val uiState: StateFlow<MealState> = _uiState

    private val searchQuery = MutableStateFlow("")

    private val exceptionHandler = CoroutineExceptionHandler { _, exception ->
        _uiState.value = MealState.Error("Error: ${exception.message}")
    }

    init {
        setupSearchDebounce()
    }

    private fun setupSearchDebounce() {
        viewModelScope.launch(exceptionHandler) {
            searchQuery
                .debounce(500L)
                .filter { it.isNotBlank() }
                .collect { query ->
                    _uiState.value = MealState.Loading
                    val response = repository.searchMeals(query)
                    _uiState.value = MealState.Success(response.meals ?: emptyList())
                }
        }
    }

    fun onSearchQueryChanged(query: String) {
        searchQuery.value = query
    }

    fun fetchMealsByCategory(category: String) {
        viewModelScope.launch(exceptionHandler) {
            _uiState.value = MealState.Loading
            val response = repository.getMeals(category)
            _uiState.value = MealState.Success(response.meals ?: emptyList())
        }
    }
}