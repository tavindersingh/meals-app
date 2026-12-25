package com.codedhaara.mealsapp.navigation

sealed class Screen (val route: String) {
    object Home: Screen("home")
    object MealDetail: Screen("meal_detail")
}