package com.babyplayground.app.screens.learning

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun ColorNamingScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Color Naming Mode",
        description = "Background becomes a color + large text label; optional voice"
    )
}
