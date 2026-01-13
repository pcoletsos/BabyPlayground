package com.babyplayground.app.screens.visual

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun AnimalPeekABooScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Animal Peek-a-Boo",
        description = "Tap to show a random animal big in the center; tap again to hide"
    )
}
