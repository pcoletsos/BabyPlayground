package com.babyplayground.app.screens.learning

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun MatchTheShapeScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Match the Shape (Super Easy)",
        description = "Drag a big shape into matching outline (2–3 shapes)"
    )
}
