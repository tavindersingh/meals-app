package com.codedhaara.mealsapp.presentation.screens


import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.codedhaara.mealsapp.R
import com.codedhaara.mealsapp.presentation.viewmodels.HomeViewModel
import com.codedhaara.mealsapp.presentation.widgets.CategoryListItem
import com.codedhaara.mealsapp.presentation.widgets.CategoryListItemShimmer
import com.codedhaara.mealsapp.presentation.widgets.CountryListItem
import com.codedhaara.mealsapp.presentation.widgets.MealByCountryItem
import kotlin.collections.listOf


@Composable
fun HomeScreen(
    modifier: Modifier,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope,
    onMealClick: (String) -> Unit,
    viewModel: HomeViewModel = viewModel(),
) {

    val state by viewModel.uiState.collectAsState()
    val loadingStatus = state.isLoading
    val isCategoriesLoading = loadingStatus || state.categories.isEmpty()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(18.dp)
    ) {
        AppTopBar()
        Text("Categories", modifier = Modifier.padding(top = 15.dp, bottom = 15.dp))

        LazyRow(modifier = Modifier.padding(bottom = 20.dp)) {
            if (isCategoriesLoading) {
                items(6) {
                    CategoryListItemShimmer()
                }
            } else {
                items(state.categories) {
                    CategoryListItem(
                        thumbnail = it.strCategoryThumb,
                        categoryTitle = it.strCategory,
                        description = it.strCategoryDescription,
                        isLoading = false,
                    )
                }
            }
        }

        Text(
            "Meals by Country",
            fontWeight = FontWeight.Bold,
            fontSize = 25.sp,
            lineHeight = 23.sp,
        )
        LazyRow(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(state.countries) {
                CountryListItem(modifier = Modifier.padding(horizontal = 10.dp),it.strCountry,loadingStatus)
            }
        }

        LazyRow {
            items(state.mealsByCountry) { item ->
                MealByCountryItem(
                    meal = item,
                    onClickMeal = { onMealClick(item.idMeal) },
                    sharedTransitionScope = sharedTransitionScope,
                    animatedVisibilityScope = animatedVisibilityScope,
                    index = item.idMeal,
                    loadingStatus = loadingStatus,
                    
                )
            }
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar() {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 20.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            "What are you ",
            modifier = Modifier.padding(start = 16.dp, top = 20.dp),
            fontWeight = FontWeight(800),
            fontSize = 36.sp,
            lineHeight = 40.sp,
        )
        Text(
            text = "cooking today?",
            modifier = Modifier.padding(start = 16.dp),
            fontWeight = FontWeight(800),
            fontSize = 36.sp,
            lineHeight = 40.sp,
        )

        SearchBar(
            modifier = Modifier
                .fillMaxWidth()
                .padding(0.dp),
            query = "",
            onQueryChange = { },
            onSearch = {},
            active = false,
            onActiveChange = { },
            windowInsets = WindowInsets(0.dp),
            placeholder = { Text("Search a meal or ingredient") },
            leadingIcon = {
                Icon(
                    painter = painterResource(R.drawable.icon_search),
                    contentDescription = "Search Icon",
                )
            }
        ) {
        }
    }
}

@Composable
fun rememberShimmerBrush(): Brush {
    val transition = rememberInfiniteTransition(label = "")
    val translateAnim = transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = ""
    )

    return Brush.linearGradient(
        colors = listOf(
            Color.LightGray.copy(alpha = 0.6f),
            Color.LightGray.copy(alpha = 0.2f),
            Color.LightGray.copy(alpha = 0.6f),
        ),
        start = Offset.Zero,
        end = Offset(x = translateAnim.value, y = translateAnim.value)
    )
}

