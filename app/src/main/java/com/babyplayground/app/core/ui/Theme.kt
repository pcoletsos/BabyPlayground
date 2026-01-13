package com.babyplayground.app.core.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class BabyColorScheme(
    val background: Color,
    val surface: Color,
    val text: Color,
    val primary: Color,
    val accents: List<Color>
)

val LocalBabyColors = staticCompositionLocalOf {
    BabyColorScheme(
        background = Color.White,
        surface = Color.White,
        text = Color.Black,
        primary = Color.Blue,
        accents = emptyList()
    )
}

@Composable
fun BabyPlaygroundTheme(
    isDarkTheme: Boolean = isSystemInDarkTheme(),
    isCalmMode: Boolean = false,
    content: @Composable () -> Unit
) {
    // Determine colors
    val targetScheme = if (isCalmMode || isDarkTheme) {
        BabyColorScheme(
            background = BabyColors.CalmBackground,
            surface = BabyColors.CalmSurface,
            text = BabyColors.CalmText,
            primary = BabyColors.Primary,
            accents = BabyColors.List.map { it.copy(alpha = 0.7f) } // Muted accents
        )
    } else {
        BabyColorScheme(
            background = BabyColors.LightBackground,
            surface = BabyColors.LightSurface,
            text = BabyColors.LightText,
            primary = BabyColors.Primary,
            accents = BabyColors.List
        )
    }

    // Animate color changes
    val animatedBackground = animateColorAsState(targetScheme.background, tween(1000), label = "bg")
    val animatedSurface = animateColorAsState(targetScheme.surface, tween(1000), label = "surface")
    val animatedText = animateColorAsState(targetScheme.text, tween(1000), label = "text")

    val finalScheme = targetScheme.copy(
        background = animatedBackground.value,
        surface = animatedSurface.value,
        text = animatedText.value
    )
    
    // Map to Material 3 for compatibility with generic components
    val materialScheme = if (isCalmMode || isDarkTheme) {
        darkColorScheme(
            primary = BabyColors.Primary,
            background = finalScheme.background,
            surface = finalScheme.surface,
            onBackground = finalScheme.text,
            onSurface = finalScheme.text
        )
    } else {
        lightColorScheme(
            primary = BabyColors.Primary,
            background = finalScheme.background,
            surface = finalScheme.surface,
            onBackground = finalScheme.text,
            onSurface = finalScheme.text
        )
    }

    CompositionLocalProvider(
        LocalBabyColors provides finalScheme
    ) {
        MaterialTheme(
            colorScheme = materialScheme,
            typography = MaterialTheme.typography, // TODO: Custom Typography
            content = content
        )
    }
}

object BabyTheme {
    val colors: BabyColorScheme
        @Composable
        get() = LocalBabyColors.current
}
