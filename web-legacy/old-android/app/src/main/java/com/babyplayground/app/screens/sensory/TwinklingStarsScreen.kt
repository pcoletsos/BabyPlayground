package com.babyplayground.app.screens.sensory

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun TwinklingStarsScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Twinkling Stars Night Mode",
        description = "Tap to create stars that fade; optional lullaby toggle"
    )
}
