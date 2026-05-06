package com.example.chefconnect.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import coil.compose.AsyncImage
import com.example.chefconnect.ui.viewmodel.MealState

@Composable
fun MealGridScreen(state: MealState, onMealClick: (String) -> Unit) {
    when (state) {
        is MealState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
        is MealState.Error -> {
            Snackbar { Text(state.message) }
        }
        is MealState.Success -> {
            LazyVerticalGrid(columns = GridCells.Fixed(2)) {
                items(state.meals) { meal ->
                    Card(onClick = { onMealClick(meal.idMeal) }) {
                        AsyncImage(
                            model = meal.strMealThumb,
                            contentDescription = meal.strMeal
                        )
                        Text(text = meal.strMeal)
                    }
                }
            }
        }
    }
}