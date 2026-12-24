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
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.codedhaara.mealsapp.presentation.viewmodels.HomeViewModel
import com.codedhaara.mealsapp.presentation.widgets.CategoryListItem


@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel()
) {
    val categoriesList: List<String> = listOf(
        "Dessert",
        "Dessert",
        "Dessert",
        "Dessert",
        "Dessert",
        "Dessert",
        "Dessert",
        "Dessert",
        "Dessert",
        "Dessert",
    )
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(18.dp)
        ) {
            Text("Categories")

            LazyRow {
                items(categoriesList) {
                    CategoryListItem()
                }
            }
        }
    }
}