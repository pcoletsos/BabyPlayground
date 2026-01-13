package com.babyplayground.app.screens.sound

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.babyplayground.app.screens.PlaceholderScreen

@Composable
fun MusicalPadsScreen(navController: NavController) {
    PlaceholderScreen(
        navController = navController,
        title = "Musical Pads",
        description = "Fullscreen grid of large pads, each plays a note/chime/drum sound"
    )
}
