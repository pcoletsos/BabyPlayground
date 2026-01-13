package com.babyplayground.app.ui.activities

import android.media.ToneGenerator
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.babyplayground.app.data.AudioEngine
import com.babyplayground.app.data.TtsManager
import com.babyplayground.app.core.ui.BabyColors

@Composable
fun MusicalPadsScreen(navController: NavController) {
    val notes = listOf(
        Pair("Do", ToneGenerator.TONE_DTMF_1),
        Pair("Re", ToneGenerator.TONE_DTMF_2),
        Pair("Mi", ToneGenerator.TONE_DTMF_3),
        Pair("Fa", ToneGenerator.TONE_DTMF_4),
        Pair("So", ToneGenerator.TONE_DTMF_5),
        Pair("La", ToneGenerator.TONE_DTMF_6),
        Pair("Ti", ToneGenerator.TONE_DTMF_7),
        Pair("Do!", ToneGenerator.TONE_DTMF_8)
    )
    val colors = BabyColors.List + listOf(BabyColors.FunBlue)

    Column(modifier = Modifier.fillMaxSize()) {
        notes.zip(colors).chunked(2).forEach { rowItems ->
            Row(modifier = Modifier.weight(1f).fillMaxWidth()) {
                rowItems.forEach { (note, color) ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxSize()
                            .padding(4.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(color)
                            .clickable {
                                AudioEngine.playTone(note.second, 200)
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = note.first, fontSize = 40.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun BabyBeatboxScreen(navController: NavController) {
    val beats = listOf(
        Pair("🥁", ToneGenerator.TONE_CDMA_PIP),
        Pair("👏", ToneGenerator.TONE_CDMA_ABBR_INTERCEPT),
        Pair("🔔", ToneGenerator.TONE_SUP_RINGTONE),
        Pair("🔊", ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD)
    )
    val colors = BabyColors.List.shuffled().take(4)

    Column(modifier = Modifier.fillMaxSize()) {
        beats.zip(colors).forEach { (beat, color) ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
                    .padding(8.dp)
                    .clip(RoundedCornerShape(32.dp))
                    .background(color)
                    .clickable {
                         AudioEngine.playTone(beat.second, 150)
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(text = beat.first, fontSize = 80.sp)
            }
        }
    }
}

@Composable
fun AnimalSoundsScreen(navController: NavController) {
    val context = LocalContext.current
    val ttsManager = remember { TtsManager(context) }
    val animals = listOf(
        Pair("🐶", "Woof Woof"),
        Pair("🐱", "Meow"),
        Pair("🦁", "Roar"),
        Pair("🐮", "Moo"),
        Pair("🐷", "Oink"),
        Pair("🦆", "Quack")
    )
    val colors = BabyColors.List.take(6)
    
    DisposableEffect(Unit) {
        onDispose { ttsManager.shutdown() }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        animals.zip(colors).chunked(2).forEach { row ->
            Row(modifier = Modifier.weight(1f).fillMaxWidth()) {
                row.forEach { (animal, color) ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxSize()
                            .padding(8.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .background(color)
                            .clickable {
                                ttsManager.speak(animal.second)
                            },
                        contentAlignment = Alignment.Center
                    ) {
                         Text(text = animal.first, fontSize = 60.sp)
                    }
                }
            }
        }
    }
}
