package com.babyplayground.app.screens.motion

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun TiltPlaygroundScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Tilt Playground (Mobile)",
        description = "Tilt device to roll a big ball with simple physics"
    )
}
