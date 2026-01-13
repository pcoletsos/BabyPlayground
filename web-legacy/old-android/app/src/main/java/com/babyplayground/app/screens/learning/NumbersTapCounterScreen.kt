package com.babyplayground.app.screens.learning

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun NumbersTapCounterScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Numbers Tap Counter",
        description = "Tap anywhere to increase a big counter with fun animation"
    )
}
