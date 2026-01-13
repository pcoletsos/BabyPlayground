package com.babyplayground.app.screens.sound

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun BabyBeatboxScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Baby Beatbox Buttons",
        description = "Giant buttons for clap, kick, shaker, boop, etc."
    )
}
