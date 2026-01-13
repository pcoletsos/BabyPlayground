package com.babyplayground.app.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.babyplayground.app.core.ui.BabyColors
import com.babyplayground.app.ui.components.ActivityCard
import com.babyplayground.app.ui.components.ParentGateDialog
import com.babyplayground.app.ui.navigation.Screen

data class ActivityItem(
    val title: String,
    val icon: String,
    val route: String,
    val color: androidx.compose.ui.graphics.Color
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    var showParentGate by remember { mutableStateOf(false) }

    if (showParentGate) {
        ParentGateDialog(
            onDismiss = { showParentGate = false },
            onSuccess = {
                showParentGate = false
                navController.navigate(Screen.Settings.route)
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Baby Playground") },
                actions = {
                    IconButton(onClick = { showParentGate = true }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                }
            )
        }
    ) { padding ->
        val activities = listOf(
            ActivityItem("Popper", "🎈", Screen.BigShapePopper.route, BabyColors.FunBlue),
            ActivityItem("Painting", "🎨", Screen.RainbowPaint.route, BabyColors.FunPink),
            ActivityItem("Bubbles", "🫧", Screen.FloatingBubbles.route, BabyColors.FunGreen),
            ActivityItem("Peek-a-Boo", "🙈", Screen.AnimalPeekABoo.route, BabyColors.FunYellow),
            ActivityItem("Mirror", "🪞", Screen.MirrorMode.route, BabyColors.FunOrange),
            ActivityItem("Music", "🎹", Screen.MusicalPads.route, BabyColors.FunBlue),
            ActivityItem("Beatbox", "🥁", Screen.BabyBeatbox.route, BabyColors.FunPink),
            ActivityItem("Animals", "🐮", Screen.AnimalSounds.route, BabyColors.FunGreen),
            ActivityItem("Colors", "🌈", Screen.ColorNaming.route, BabyColors.FunYellow),
            ActivityItem("Letters", "abc", Screen.BigLetters.route, BabyColors.FunOrange),
            ActivityItem("Numbers", "123", Screen.NumbersTap.route, BabyColors.FunBlue),
            ActivityItem("Shapes", "🟦", Screen.MatchShape.route, BabyColors.FunPink),
            ActivityItem("Lava Lamp", "💡", Screen.CalmLavaLamp.route, BabyColors.FunGreen),
            ActivityItem("Stars", "✨", Screen.TwinklingStars.route, BabyColors.FunYellow),
            ActivityItem("Confetti", "🎊", Screen.SnowConfetti.route, BabyColors.FunOrange),
            ActivityItem("Tilt", "⚖️", Screen.TiltPlayground.route, BabyColors.FunBlue),
            ActivityItem("Shake", "📳", Screen.ShakeSurprise.route, BabyColors.FunPink)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2), // 2 columns for large buttons
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            items(activities) { activity ->
                ActivityCard(
                    title = activity.title,
                    icon = activity.icon,
                    onClick = { navController.navigate(activity.route) },
                    color = activity.color
                )
            }
        }
    }
}
