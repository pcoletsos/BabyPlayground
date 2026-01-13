package com.babyplayground.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.babyplayground.app.ui.home.HomeScreen
import com.babyplayground.app.ui.settings.SettingsScreen
import com.babyplayground.app.ui.activities.PlaceholderActivityScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Settings : Screen("settings")
    
    // Activities
    object BigShapePopper : Screen("big_shape_popper")
    object RainbowPaint : Screen("rainbow_paint")
    object FloatingBubbles : Screen("floating_bubbles")
    object AnimalPeekABoo : Screen("animal_peek_a_boo")
    object MirrorMode : Screen("mirror_mode")
    
    object MusicalPads : Screen("musical_pads")
    object BabyBeatbox : Screen("baby_beatbox")
    object AnimalSounds : Screen("animal_sounds")
    
    object ColorNaming : Screen("color_naming")
    object BigLetters : Screen("big_letters")
    object NumbersTap : Screen("numbers_tap")
    object MatchShape : Screen("match_shape")
    
    object CalmLavaLamp : Screen("calm_lava_lamp")
    object TwinklingStars : Screen("twinkling_stars")
    object SnowConfetti : Screen("snow_confetti")
    
    object TiltPlayground : Screen("tilt_playground")
    object ShakeSurprise : Screen("shake_surprise")
}

@Composable
fun BabyNavigationGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen(navController)
        }
        composable(Screen.Settings.route) {
            SettingsScreen(navController)
        }
        
        // Activities implementation
        composable(Screen.BigShapePopper.route) { com.babyplayground.app.ui.activities.BigShapePopperScreen(navController) }
        composable(Screen.RainbowPaint.route) { com.babyplayground.app.ui.activities.RainbowPaintScreen(navController) }
        composable(Screen.FloatingBubbles.route) { com.babyplayground.app.ui.activities.FloatingBubblesScreen(navController) }
        composable(Screen.AnimalPeekABoo.route) { com.babyplayground.app.ui.activities.AnimalPeekABooScreen(navController) }
        composable(Screen.MirrorMode.route) { com.babyplayground.app.ui.activities.MirrorModeScreen(navController) }
        
        composable(Screen.MusicalPads.route) { com.babyplayground.app.ui.activities.MusicalPadsScreen(navController) }
        composable(Screen.BabyBeatbox.route) { com.babyplayground.app.ui.activities.BabyBeatboxScreen(navController) }
        composable(Screen.AnimalSounds.route) { com.babyplayground.app.ui.activities.AnimalSoundsScreen(navController) }
        
        composable(Screen.ColorNaming.route) { com.babyplayground.app.ui.activities.ColorNamingScreen(navController) }
        composable(Screen.BigLetters.route) { com.babyplayground.app.ui.activities.BigLettersScreen(navController) }
        composable(Screen.NumbersTap.route) { com.babyplayground.app.ui.activities.NumbersTapScreen(navController) }
        composable(Screen.MatchShape.route) { com.babyplayground.app.ui.activities.MatchShapeScreen(navController) }
        
        composable(Screen.CalmLavaLamp.route) { com.babyplayground.app.ui.activities.CalmLavaLampScreen(navController) }
        composable(Screen.TwinklingStars.route) { com.babyplayground.app.ui.activities.TwinklingStarsScreen(navController) }
        composable(Screen.SnowConfetti.route) { com.babyplayground.app.ui.activities.SnowConfettiScreen(navController) }
        
        composable(Screen.TiltPlayground.route) { com.babyplayground.app.ui.activities.TiltPlaygroundScreen(navController) }
        composable(Screen.ShakeSurprise.route) { com.babyplayground.app.ui.activities.ShakeSurpriseScreen(navController) }
    }
}
