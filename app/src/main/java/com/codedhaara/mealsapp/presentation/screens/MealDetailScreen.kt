package com.codedhaara.mealsapp.presentation.screens

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.style.ExperimentalFoundationStyleApi
import androidx.compose.foundation.style.graphicsLayer
import androidx.compose.foundation.style.lerp
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.rememberAsyncImagePainter
import com.codedhaara.mealsapp.domain.entity.Meal
import com.codedhaara.mealsapp.presentation.viewmodels.MealsViewModel
import com.codedhaara.mealsapp.presentation.widgets.TagListItem

@Composable
fun MealDetailScreen(
    modifier: Modifier = Modifier,
    mealId: String,
    mealsViewModel: MealsViewModel = viewModel(),
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope,
) {

    LaunchedEffect(Unit) {
        mealsViewModel.fetchMealsById(mealId)
    }

    val uiState by mealsViewModel.uiState.collectAsState()
    val meal = uiState.meal
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    meal?.let { currentMeal ->
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .nestedScroll(scrollBehavior.nestedScrollConnection),
            topBar = {
                MealsTopBar(
                    modifier = modifier,
                    scrollBehavior = scrollBehavior,
                    sharedTransitionScope = sharedTransitionScope,
                    animatedVisibilityScope = animatedVisibilityScope,
                    meal = meal
                )
            }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                currentMeal.strTags?.let {
                    val tags = mealsViewModel.getMealTags(it)
                    if (tags.isNotEmpty()) {
                        item {
                            LazyRow(
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                items(tags) { tag ->
                                    TagListItem(modifier, tag)
                                }
                            }
                        }
                    }
                }

                item {
                    Text(
                        text = "Ingredients",
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                item {
                    val ingredientMeasures = mealsViewModel.getIngredientMeasures(currentMeal)
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 1200.dp),
                        userScrollEnabled = false,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(ingredientMeasures) { (ingredient, measure) ->
                            Box(
                                modifier = Modifier
                                    .background(
                                        color = Color.White,
                                        shape = RoundedCornerShape(20.dp)
                                    )
                                    .height(120.dp)
                                    .padding(12.dp)
                            ) {
                                Column(
                                    modifier= Modifier.fillMaxSize(),
                                    verticalArrangement = Arrangement.SpaceEvenly,
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                ) {
                                    Text(
                                        text = ingredient,
                                        color = Color.Black,

                                        )
                                    if (measure.isNotBlank()) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = measure,
                                            color = Color.Black,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


@OptIn(ExperimentalFoundationStyleApi::class)
@Composable
fun MealsTopBar(
    modifier: Modifier = Modifier,
    scrollBehavior: TopAppBarScrollBehavior,
    meal: Meal,
    sharedTransitionScope: SharedTransitionScope,
    animatedVisibilityScope: AnimatedVisibilityScope
) {
    val fraction = scrollBehavior.state.collapsedFraction
    val painter = rememberAsyncImagePainter(model = meal.strMealThumb)

    val statusBarHeight = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
    val barHeight = lerp(220.dp, 64.dp + statusBarHeight, fraction)

    with(sharedTransitionScope) {
        Box(
            Modifier
                .height(barHeight)
                .fillMaxWidth()
        ) {
            Image(
                painter,
                null,
                Modifier
                    .sharedElement(
                        sharedTransitionScope.rememberSharedContentState(key = "image-${meal.idMeal}"),
                        animatedVisibilityScope = animatedVisibilityScope
                    )
                    .fillMaxSize()
                    .graphicsLayer { alpha = 1f - fraction },
                contentScale = ContentScale.FillWidth
            )
            LargeTopAppBar(
                title = { Text(meal.strMeal) },
                colors = TopAppBarDefaults.topAppBarColors(Color.Transparent),
                scrollBehavior = scrollBehavior
            )
        }
    }
}
