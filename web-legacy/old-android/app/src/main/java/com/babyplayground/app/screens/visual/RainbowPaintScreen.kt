package com.babyplayground.app.screens.visual

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun RainbowPaintScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Rainbow Paint Mode",
        description = "Drag to paint thick colorful trails that slowly disappear"
    )
}
