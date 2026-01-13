package com.babyplayground.app.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.babyplayground.app.navigation.Routes
import com.babyplayground.app.ui.theme.Dimens

data class ActivityCardInfo(
    val route: String,
    val title: String,
    val subtitle: String,
    val emoji: String
)

val activities = listOf(
    // Visual
    ActivityCardInfo(Routes.BIG_SHAPE_POPPER, "Shape Popper", "Tap to pop shapes", "💥"),
    ActivityCardInfo(Routes.RAINBOW_PAINT, "Rainbow Paint", "Paint with colors", "🎨"),
    ActivityCardInfo(Routes.FLOATING_BUBBLES, "Bubbles", "Pop floating bubbles", "🧼"),
    ActivityCardInfo(Routes.ANIMAL_PEEK_A_BOO, "Peek-a-Boo", "See the animals", "🙈"),
    ActivityCardInfo(Routes.MIRROR_MODE, "Mirror", "Look at yourself", "🤳"),

    // Sound
    ActivityCardInfo(Routes.MUSICAL_PADS, "Musical Pads", "Play some notes", "🎶"),
    ActivityCardInfo(Routes.BABY_BEATBOX, "Beatbox", "Make some beats", "🥁"),
    ActivityCardInfo(Routes.ANIMAL_SOUNDS, "Animal Sounds", "Hear the animals", "🦓"),

    // Learning
    ActivityCardInfo(Routes.COLOR_NAMING, "Colors", "Learn the colors", "🌈"),
    ActivityCardInfo(Routes.BIG_LETTERS, "Letters", "Learn the alphabet", "🔤"),
    ActivityCardInfo(Routes.NUMBERS_TAP_COUNTER, "Counter", "Count the taps", "🔢"),
    ActivityCardInfo(Routes.MATCH_THE_SHAPE, "Shapes", "Match the shapes", "⭐"),

    // Sensory
    ActivityCardInfo(Routes.CALM_LAVA_LAMP, "Lava Lamp", "Watch the calm blobs", "💧"),
    ActivityCardInfo(Routes.TWINKLING_STARS, "Stars", "Twinkle twinkle", "✨"),
    ActivityCardInfo(Routes.SNOW_CONFETTI, "Confetti", "Let's celebrate", "🎉"),

    // Motion
    ActivityCardInfo(Routes.TILT_PLAYGROUND, "Tilt", "Roll the ball", "🏀"),
    ActivityCardInfo(Routes.SHAKE_TO_SURPRISE, "Shake", "Shake for a surprise", "😲"),
)


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    val showParentGate = remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Baby Playground") },
                actions = {
                    IconButton(onClick = { showParentGate.value = true }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = paddingValues,
            modifier = Modifier.padding(Dimens.spacing_medium)
        ) {
            items(activities) { activity ->
                ActivityCard(activity) {
                    navController.navigate(activity.route)
                }
            }
        }
    }

    if (showParentGate.value) {
        // For now, navigate directly. Parent Gate will be implemented later.
        navController.navigate(Routes.SETTINGS)
        showParentGate.value = false
    }
}

@Composable
fun ActivityCard(info: ActivityCardInfo, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(Dimens.spacing_medium)
            .aspectRatio(1f)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(Dimens.spacing_medium),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = info.emoji, style = MaterialTheme.typography.displayLarge)
            Text(text = info.title, style = MaterialTheme.typography.labelLarge, textAlign = TextAlign.Center)
            Text(text = info.subtitle, style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center)
        }
    }
}