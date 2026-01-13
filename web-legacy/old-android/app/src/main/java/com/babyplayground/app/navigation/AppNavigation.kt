package com.babyplayground.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.babyplayground.app.screens.home.HomeScreen
import com.babyplayground.app.screens.learning.BigLettersScreen
import com.babyplayground.app.screens.learning.ColorNamingScreen
import com.babyplayground.app.screens.learning.MatchTheShapeScreen
import com.babyplayground.app.screens.learning.NumbersTapCounterScreen
import com.babyplayground.app.screens.motion.ShakeToSurpriseScreen
import com.babyplayground.app.screens.motion.TiltPlaygroundScreen
import com.babyplayground.app.screens.parent.SafeModeScreen
import com.babyplayground.app.screens.parent.SessionTimerScreen
import com.babyplayground.app.screens.sensory.CalmLavaLampScreen
import com.babyplayground.app.screens.sensory.SnowConfettiScreen
import com.babyplayground.app.screens.sensory.TwinklingStarsScreen
import com.babyplayground.app.screens.settings.SettingsScreen
import com.babyplayground.app.screens.sound.AnimalSoundsScreen
import com.babyplayground.app.screens.sound.BabyBeatboxScreen
import com.babyplayground.app.screens.sound.MusicalPadsScreen
import com.babyplayground.app.screens.visual.AnimalPeekABooScreen
import com.babyplayground.app.screens.visual.BigShapePopperScreen
import com.babyplayground.app.screens.visual.FloatingBubblesScreen
import com.babyplayground.app.screens.visual.MirrorModeScreen
import com.babyplayground.app.screens.visual.RainbowPaintScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) { HomeScreen(navController) }
        composable(Routes.SETTINGS) { SettingsScreen(navController) }

        // Visual
        composable(Routes.BIG_SHAPE_POPPER) { BigShapePopperScreen(navController) }
        composable(Routes.RAINBOW_PAINT) { RainbowPaintScreen(navController) }
        composable(Routes.FLOATING_BUBBLES) { FloatingBubblesScreen(navController) }
        composable(Routes.ANIMAL_PEEK_A_BOO) { AnimalPeekABooScreen(navController) }
        composable(Routes.MIRROR_MODE) { MirrorModeScreen(navController) }

        // Sound
        composable(Routes.MUSICAL_PADS) { MusicalPadsScreen(navController) }
        composable(Routes.BABY_BEATBOX) { BabyBeatboxScreen(navController) }
        composable(Routes.ANIMAL_SOUNDS) { AnimalSoundsScreen(navController) }

        // Learning
        composable(Routes.COLOR_NAMING) { ColorNamingScreen(navController) }
        composable(Routes.BIG_LETTERS) { BigLettersScreen(navController) }
        composable(Routes.NUMBERS_TAP_COUNTER) { NumbersTapCounterScreen(navController) }
        composable(Routes.MATCH_THE_SHAPE) { MatchTheShapeScreen(navController) }

        // Sensory
        composable(Routes.CALM_LAVA_LAMP) { CalmLavaLampScreen(navController) }
        composable(Routes.TWINKLING_STARS) { TwinklingStarsScreen(navController) }
        composable(Routes.SNOW_CONFETTI) { SnowConfettiScreen(navController) }

        // Motion
        composable(Routes.TILT_PLAYGROUND) { TiltPlaygroundScreen(navController) }
        composable(Routes.SHAKE_TO_SURPRISE) { ShakeToSurpriseScreen(navController) }

        // Parent
        composable(Routes.SAFE_MODE) { SafeModeScreen(navController) }
        composable(Routes.SESSION_TIMER) { SessionTimerScreen(navController) }
    }
}
