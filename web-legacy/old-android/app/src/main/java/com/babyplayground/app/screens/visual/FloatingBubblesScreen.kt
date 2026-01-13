package com.babyplayground.app.screens.visual

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun FloatingBubblesScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Floating Bubbles",
        description = "Bubbles float upward; tap to pop with animation + optional sound"
    )
}
