package com.codedhaara.mealsapp.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.codedhaara.mealsapp.presentation.screens.HomeScreen
import com.codedhaara.mealsapp.presentation.screens.MealDetailScreen


@Composable
fun AppNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {
        composable(route = Screen.Home.route) {
            HomeScreen(modifier = modifier, navController = navController)
        }
        composable(
            route = Screen.MealDetail.route
//                   + "?text={text}",
//            arguments = listOf(
//                navArgument("text") {
//                    type = NavType.StringType
//                    nullable = true
//                }
            )
         {
           // MealDetailScreen(text = it.arguments?.getString("text"))
            MealDetailScreen()
        }
    }

}
