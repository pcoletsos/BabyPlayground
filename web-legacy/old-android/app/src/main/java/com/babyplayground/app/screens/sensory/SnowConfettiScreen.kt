package com.babyplayground.app.screens.sensory

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun SnowConfettiScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Snow / Confetti Generator",
        description = "Tap to trigger snowflakes or confetti burst"
    )
}
