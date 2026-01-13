package com.babyplayground.app.screens.parent

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun SafeModeScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Safe Mode / Lock Mode",
        description = "Prevent accidental exit (hold corner 3 seconds to unlock)"
    )
}
