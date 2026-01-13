package com.babyplayground.app.core.ui

import androidx.compose.ui.graphics.Color

// Semantic Palette
object BabyColors {
    // Primary - Soft, engaging blue/purple
    val Primary = Color(0xFF81A1C1) // Muted blue
    val PrimaryVariant = Color(0xFF5E81AC)
    
    // Playful Accents (Pastel)
    val FunRed = Color(0xFFE06C75) // Muted red
    val FunOrange = Color(0xFFD19A66)
    val FunYellow = Color(0xFFEBCB8B)
    val FunGreen = Color(0xFFA3BE8C)
    val FunBlue = Color(0xFF88C0D0)
    val FunPurple = Color(0xFFB48EAD)
    val FunPink = Color(0xFFFF8CA1)

    // Calm / Night Palette
    val CalmBackground = Color(0xFF2E3440)
    val CalmSurface = Color(0xFF3B4252)
    val CalmText = Color(0xFFECEFF4)

    // Light / Day Palette
    val LightBackground = Color(0xFFFFFCF5) // Warm white
    val LightSurface = Color(0xFFFFFFFF)
    val LightText = Color(0xFF2E3440)
    
    // Utility
    val Error = Color(0xFFBF616A)
    val Success = Color(0xFFA3BE8C)
    
    val List = listOf(FunRed, FunOrange, FunYellow, FunGreen, FunBlue, FunPurple, FunPink)
}
