package com.babyplayground.app.ui.activities

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.babyplayground.app.data.TtsManager
import com.babyplayground.app.core.ui.BabyColors

data class NamedColor(val name: String, val color: Color)

@Composable
fun ColorNamingScreen(navController: NavController) {
    val context = LocalContext.current
    val ttsManager = remember { TtsManager(context) }
    
    val colors = listOf(
        NamedColor("Blue", BabyColors.FunBlue),
        NamedColor("Red", BabyColors.FunRed),
        NamedColor("Green", BabyColors.FunGreen),
        NamedColor("Yellow", BabyColors.FunYellow),
        NamedColor("Orange", BabyColors.FunOrange),
        NamedColor("Purple", BabyColors.FunPurple),
        NamedColor("Pink", BabyColors.FunPink)
    )
    
    var currentColor by remember { mutableStateOf(colors.first()) }
    
    DisposableEffect(Unit) {
        onDispose { ttsManager.shutdown() }
    }
    
    // Speak Initial
    LaunchedEffect(Unit) {
        ttsManager.speak(currentColor.name)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(currentColor.color)
            .clickable {
                var next = colors.random()
                while (next == currentColor) next = colors.random()
                currentColor = next
                ttsManager.speak(currentColor.name)
            },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = currentColor.name,
            fontSize = 60.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}
