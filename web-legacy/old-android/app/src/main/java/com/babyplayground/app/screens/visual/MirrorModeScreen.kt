package com.babyplayground.app.screens.visual

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun MirrorModeScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Mirror Mode (Webcam)",
        description = "Mirror camera view with tap-to-add sparkles/stickers"
    )
}
