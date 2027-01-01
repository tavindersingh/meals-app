package com.codedhaara.mealsapp.presentation.widgets

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.codedhaara.mealsapp.presentation.screens.rememberShimmerBrush
import com.codedhaara.mealsapp.presentation.viewmodels.HomeViewModel


@Composable
fun CategoryListItem(
    thumbnail :String ,
    categoryTitle: String,
    description: String,
    isLoading: Boolean = false
) {
    val brush = rememberShimmerBrush()

    Column(
        modifier = Modifier.padding(end = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .width(80.dp)
                .height(80.dp)
                .border(
                    width = 1.dp,
                    color = Color.Black,
                    shape = RoundedCornerShape(
                        percent = 100
                    )
                )
                .padding(4.dp)
                .clip(CircleShape)
                .then(if (isLoading) Modifier.background(brush) else Modifier)
        ) {
            AsyncImage(
                model = thumbnail,
                contentDescription = description,
                contentScale = ContentScale.Crop,
            )
        }
        Spacer(
            modifier = Modifier.height(5.dp)
        )
        Text(
            text = categoryTitle,
            style = TextStyle(
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp,
            ),
            modifier = if (isLoading) Modifier.background(brush) else Modifier
        )
    }
}

@Composable
fun CategoryListItemShimmer(
    modifier: Modifier = Modifier
) {
    val brush = rememberShimmerBrush()

    Column(
        modifier = modifier.padding(end = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(brush)
        )
        Spacer(
            modifier = Modifier.height(8.dp)
        )
        Box(
            modifier = Modifier
                .width(60.dp)
                .height(16.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(brush)
        )
    }
}