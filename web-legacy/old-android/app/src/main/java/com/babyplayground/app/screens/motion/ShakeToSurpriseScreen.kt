package com.babyplayground.app.screens.motion

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun ShakeToSurpriseScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Shake to Surprise",
        description = "Shake device for a random effect (color burst/animal/sound)"
    )
}
