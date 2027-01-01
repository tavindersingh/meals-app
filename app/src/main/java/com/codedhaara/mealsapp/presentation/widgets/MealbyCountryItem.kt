package com.codedhaara.mealsapp.presentation.widgets

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.codedhaara.mealsapp.domain.entity.Meal
import com.codedhaara.mealsapp.presentation.screens.rememberShimmerBrush

@Composable
fun MealByCountryItem(
    modifier: Modifier = Modifier,
    meal: Meal,
    onClickMeal: () -> Unit,
    index: String,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope,
    loadingStatus: Boolean,

) {
    val brush = rememberShimmerBrush()
    with(sharedTransitionScope) {
        Column(
            modifier = modifier
                .padding(15.dp)
                .clickable(onClick = onClickMeal)
        ) {
            AsyncImage(
                model = meal.strMealThumb, contentDescription = null,
                modifier = if(loadingStatus) Modifier.background(brush) else Modifier.sharedElement(
                    sharedTransitionScope.rememberSharedContentState(key = "image-$index"),
                    animatedVisibilityScope = animatedVisibilityScope
                )
            )
            Text(meal.strMeal)
        }
    }
}