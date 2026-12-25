package com.codedhaara.mealsapp.presentation.widgets

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.codedhaara.mealsapp.domain.entity.Meal

@Composable
fun MealByCountryItem(modifier: Modifier = Modifier, meal: Meal, onClickMeal:()->Unit) {
    Column(modifier = modifier.padding(15.dp).clickable( onClick = onClickMeal)
    ){
        AsyncImage(model = meal.strMealThumb, contentDescription = null)
        Text(meal.strMeal)
    }
}