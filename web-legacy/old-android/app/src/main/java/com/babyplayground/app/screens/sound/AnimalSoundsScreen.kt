package com.babyplayground.app.screens.sound

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun AnimalSoundsScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Animal Sounds Board",
        description = "Tap animal picture to play sound; include a “random animal” button"
    )
}
