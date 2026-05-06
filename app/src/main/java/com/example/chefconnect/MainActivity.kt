package com.example.chefconnect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.chefconnect.ui.screens.CategoriesScreen
import com.example.chefconnect.ui.theme.ChefConnectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ChefConnectTheme {
                ChefConnectApp()
            }
        }
    }
}

@Composable
fun ChefConnectApp() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            // Aquí configuras tu NavigationBar para saltar entre Home, Search y Favorites
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("home") {
                CategoriesScreen(onCategoryClick = { navController.navigate("grid/$it") })
            }

            composable("grid/{category}") { backStackEntry ->
                val category = backStackEntry.arguments?.getString("category")
                // Llama a MealGridScreen pasándole el estado del ViewModel
            }

            composable("detail/{idMeal}") { backStackEntry ->
                val idMeal = backStackEntry.arguments?.getString("idMeal")
                // Llama a MealDetailScreen
            }
        }
    }
}