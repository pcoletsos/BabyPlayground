package com.babyplayground.app.ui.activities

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.navigation.NavController
import com.babyplayground.app.core.ui.BabyColors
import kotlinx.coroutines.isActive
import kotlin.random.Random

@Composable
fun CalmLavaLampScreen(navController: NavController) {
    val transition = rememberInfiniteTransition(label = "lava")
    val shift by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(20000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "shift"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(BabyColors.FunPurple, BabyColors.FunPink)))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            
            // Draw blobs
            drawCircle(
                color = Color.Red.copy(alpha = 0.2f),
                radius = 300f,
                center = Offset(w * 0.3f, h * 0.4f + shift)
            )
            drawCircle(
                color = Color.Blue.copy(alpha = 0.2f),
                radius = 400f,
                center = Offset(w * 0.7f, h * 0.6f - shift)
            )
            drawCircle(
                color = Color.Yellow.copy(alpha = 0.1f),
                radius = 250f,
                center = Offset(w * 0.5f, h * 0.5f + shift * 0.5f)
            )
        }
    }
}

@Composable
fun TwinklingStarsScreen(navController: NavController) {
    val stars = remember { List(50) { Offset(Random.nextFloat(), Random.nextFloat()) } }
    val transition = rememberInfiniteTransition(label = "stars")
    val alpha by transition.animateFloat(
        initialValue = 0.2f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )

    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            stars.forEachIndexed { index, star ->
                val currentAlpha = if (index % 2 == 0) alpha else 1f - alpha
                drawCircle(
                    color = Color.White.copy(alpha = currentAlpha),
                    radius = if (index % 3 == 0) 8f else 4f,
                    center = Offset(star.x * w, star.y * h)
                )
            }
        }
    }
}

data class Particle(
    var x: Float,
    var y: Float,
    val speed: Float,
    val color: Color
)

@Composable
fun SnowConfettiScreen(navController: NavController) {
    val particles = remember { mutableStateListOf<Particle>() }
    val colors = listOf(Color.White, Color.Cyan, Color.Magenta, Color.Yellow)

    LaunchedEffect(Unit) {
        while (isActive) {
            withFrameNanos { 
                // Spawn
                if (Random.nextFloat() < 0.1f) {
                    particles.add(
                        Particle(
                            x = Random.nextFloat() * 1000f, // Approx width
                            y = -50f,
                            speed = Random.nextFloat() * 5f + 2f,
                            color = colors.random()
                        )
                    )
                }
                
                // Update
                val iter = particles.listIterator()
                while (iter.hasNext()) {
                    val p = iter.next()
                    p.y += p.speed
                    p.x += Math.sin(p.y / 50.0).toFloat()
                    if (p.y > 3000f) iter.remove()
                }
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            particles.forEach { p ->
                drawCircle(
                    color = p.color,
                    radius = 8f,
                    center = Offset(p.x, p.y)
                )
            }
        }
    }
}
