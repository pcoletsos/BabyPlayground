package com.babyplayground.app.ui.activities

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavController
import com.babyplayground.app.core.ui.BabyColors

@Composable
fun AnimalPeekABooScreen(navController: NavController) {
    var isVisible by remember { mutableStateOf(false) }
    var currentAnimal by remember { mutableStateOf("🐶") }
    
    val animals = listOf("🐶", "🐱", "🦁", "🐮", "🐷", "🐸", "🐵", "🐔", "🦆", "🦉", "🦋", "🦄")
    val colors = BabyColors.List
    var bgColor by remember { mutableStateOf(colors.first()) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColor)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                if (isVisible) {
                    isVisible = false
                } else {
                    currentAnimal = animals.random()
                    bgColor = colors.random()
                    isVisible = true
                    // TODO: Play sound
                }
            },
        contentAlignment = Alignment.Center
    ) {
        if (!isVisible) {
            Text(
                text = "Tap to peek!",
                fontSize = 40.sp,
                color = Color.White.copy(alpha = 0.8f)
            )
        }
        
        AnimatedVisibility(
            visible = isVisible,
            enter = scaleIn(animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)) + fadeIn(),
            exit = scaleOut() + fadeOut()
        ) {
            Text(
                text = currentAnimal,
                fontSize = 200.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}
