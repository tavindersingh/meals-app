package com.codedhaara.mealsapp.presentation.widgets

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage

@Composable
fun CategoryListItem() {
    Column(
        modifier = Modifier.padding(end = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .width(100.dp)
                .height(100.dp)
                .border(
                    width = 1.dp,
                    color = Color.Black,
                    shape = RoundedCornerShape(
                        percent = 100
                    )
                )
                .padding(4.dp)
        ) {
            AsyncImage(
                model = "https://www.themealdb.com/images/category/dessert.png",
                contentDescription = "Dessert",
                contentScale = ContentScale.Crop
            )
        }
        Spacer(
            modifier = Modifier.height(5.dp)
        )
        Text("Dessert")
    }
}