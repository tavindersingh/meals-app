package com.codedhaara.mealsapp.presentation.screens


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.codedhaara.mealsapp.navigation.Screen
import com.codedhaara.mealsapp.presentation.viewmodels.HomeViewModel
import com.codedhaara.mealsapp.presentation.widgets.CategoryListItem
import com.codedhaara.mealsapp.presentation.widgets.CountryListItem
import com.codedhaara.mealsapp.presentation.widgets.MealByCountryItem


@Composable
fun HomeScreen(
    modifier: Modifier,
    navController: NavController,
    viewModel: HomeViewModel = viewModel()
) {
//    val categoriesList = viewModel.uiState.collectAsState().value.categories
//    val countryList by viewModel.uiState.collectAsState().value.countries

    val state by viewModel.uiState.collectAsState()


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(18.dp)
    ) {
        Text("Categories")

        LazyRow(modifier = Modifier.padding(bottom = 20.dp)) {
            items(state.categories) {
                CategoryListItem(
                    thumbnail = it.strCategoryThumb,
                    categoryTitle = it.strCategory,
                    description = it.strCategoryDescription,
                )
            }
        }

        Text(
            "Meals by Country",
            fontWeight = FontWeight.Bold,
            fontSize = 25.sp,
            lineHeight = 23.sp,
        )
        LazyRow() {
            items(state.countries) {
                CountryListItem(modifier = Modifier.padding(horizontal = 10.dp), it.strCountry)
            }
        }
        LazyRow(){
            items(state.mealsByCountry){
                MealByCountryItem(meal = it, onClickMeal = { navController.navigate(route = Screen.MealDetail.route)})

            }
        }

    }
}