package com.babyplayground.app.screens.visual

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun BigShapePopperScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Big Shape Popper",
        description = "Tap to spawn giant circles/stars/hearts that fade out"
    )
}
