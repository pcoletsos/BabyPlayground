package com.babyplayground.app.ui.activities

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.babyplayground.app.data.TtsManager

import com.babyplayground.app.core.ui.BabyColors

@Composable
fun BigLettersScreen(navController: NavController) {
    val context = LocalContext.current
    val ttsManager = remember { TtsManager(context) }
    val alphabet = ('A'..'Z').toList()
    var currentIndex by remember { mutableIntStateOf(0) }
    val colors = BabyColors.List
    
    DisposableEffect(Unit) {
        onDispose { ttsManager.shutdown() }
    }
    
     LaunchedEffect(currentIndex) {
         ttsManager.speak(alphabet[currentIndex].toString())
     }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors[currentIndex % colors.size])
            .clickable {
                currentIndex = (currentIndex + 1) % alphabet.size
            },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = alphabet[currentIndex].toString(),
            fontSize = 250.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
fun NumbersTapScreen(navController: NavController) {
    val context = LocalContext.current
    val ttsManager = remember { TtsManager(context) }
    var number by remember { mutableIntStateOf(1) }
    val colors = BabyColors.List
    
    DisposableEffect(Unit) {
        onDispose { ttsManager.shutdown() }
    }
    
    LaunchedEffect(number) {
        ttsManager.speak(number.toString())
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors[number % colors.size])
            .clickable {
                if (number < 20) number++ else number = 1
            },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = number.toString(),
            fontSize = 250.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}
