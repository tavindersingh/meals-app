package com.codedhaara.mealsapp.presentation.widgets

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun CountryListItem(modifier: Modifier = Modifier, country: String) {
    Text(country)
}