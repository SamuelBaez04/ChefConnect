package com.example.chefconnect.ui.viewmodel

import com.example.chefconnect.data.model.Meal

sealed class MealState {
    object Loading : MealState()
    data class Success(val meals: List<Meal>) : MealState()
    data class Error(val message: String) : MealState()
}