package com.babyplayground.app.screens.learning

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun BigLettersScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Big Letters & Phonics",
        description = "Tap/press key to show a giant letter; optional “A is for Apple”"
    )
}
