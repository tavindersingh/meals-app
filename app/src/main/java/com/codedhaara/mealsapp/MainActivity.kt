package com.codedhaara.mealsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codedhaara.mealsapp.navigation.AppNavHost
import com.codedhaara.mealsapp.presentation.screens.HomeScreen
import com.codedhaara.mealsapp.ui.theme.MealsAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MealsAppTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = { AppTopBar() },
                ) { innerPadding ->
                    AppNavHost(modifier = Modifier.padding(innerPadding))
//                    HomeScreen(modifier = Modifier.padding(innerPadding))
                }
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
            modifier = Modifier.padding(start =16.dp, top = 20.dp),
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
                .padding(horizontal = 16.dp),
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

@Preview
@Composable
fun TopBarPreview() {
    MealsAppTheme {
        AppTopBar()
    }
}

