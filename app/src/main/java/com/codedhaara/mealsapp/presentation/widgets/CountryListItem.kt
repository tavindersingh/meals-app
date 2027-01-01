package com.codedhaara.mealsapp.presentation.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.codedhaara.mealsapp.presentation.screens.rememberShimmerBrush

@Composable
fun CountryListItem(modifier: Modifier = Modifier, country: String , loadingState: Boolean) {
    val brush = rememberShimmerBrush()
    Text(country,modifier = if(loadingState) Modifier.background(brush) else Modifier
        .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
        .padding(horizontal = 12.dp, vertical = 6.dp)
    )
}