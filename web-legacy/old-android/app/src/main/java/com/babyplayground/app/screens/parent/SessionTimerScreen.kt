package com.babyplayground.app.screens.parent

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun SessionTimerScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Session Timer",
        description = "Gentle reminder after X minutes (“Time for a break 💛”)"
    )
}
