package com.babyplayground.app.ui.activities

import androidx.compose.animation.core.withInfiniteAnimationFrameMillis
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.navigation.NavController
import com.babyplayground.app.core.ui.BabyColors
import kotlinx.coroutines.isActive
import kotlin.random.Random

data class Bubble(
    val id: Long,
    var x: Float,
    var y: Float,
    val radius: Float,
    val speed: Float,
    val wobbleOffset: Float,
    val color: Color = Color.White.copy(alpha = 0.5f)
)

@Composable
fun FloatingBubblesScreen(navController: NavController) {
    val bubbles = remember { mutableStateListOf<Bubble>() }
    // Using simple loop to drive animation
    var time by remember { mutableStateOf(0L) }
    
    val density = LocalDensity.current
    
    // Spawn initial bubbles
    LaunchedEffect(Unit) {
        // Game loop
        while (isActive) {
            withFrameNanos { frameTime ->
                time = frameTime
                
                // Update bubbles
                val iter = bubbles.listIterator()
                while (iter.hasNext()) {
                    val bubble = iter.next()
                    bubble.y -= bubble.speed
                    // Side wobble
                    bubble.x += Math.sin((time / 1000000000.0) + bubble.wobbleOffset).toFloat() * 2f
                    
                    // Remove if off screen (assuming approx screen height, better to measure but this is safe)
                    if (bubble.y < -100f) {
                        iter.remove()
                    }
                }
                
                // Spawn new bubbles continuously
                if (Random.nextFloat() < 0.05f) { // Probabilistic spawning
                    bubbles.add(
                        Bubble(
                            id = System.nanoTime(),
                            x = Random.nextFloat() * 1000f + 100f, // Rough X range, will be clipped if outside
                            y = 2500f, // Start below screen (roughly)
                            radius = Random.nextFloat() * 80f + 40f,
                            speed = Random.nextFloat() * 5f + 2f,
                            wobbleOffset = Random.nextFloat() * 10f
                        )
                    )
                }
            }
        }
    }

    val colors = BabyColors.List
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(colors))
            .pointerInput(Unit) {
                detectTapGestures(onTap = { offset ->
                    // Check intersection
                    val hit = bubbles.find { 
                        val dx = it.x - offset.x
                        val dy = it.y - offset.y
                        (dx * dx + dy * dy) < (it.radius * it.radius * 1.5f) // Generous hit area
                    }
                    if (hit != null) {
                        bubbles.remove(hit)
                        // TODO: Play pop sound
                    }
                })
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            bubbles.forEach { bubble ->
                // Draw bubble
                drawCircle(
                    color = Color.White.copy(alpha = 0.3f),
                    radius = bubble.radius,
                    center = Offset(bubble.x, bubble.y)
                )
                // Shine
                drawCircle(
                    color = Color.White.copy(alpha = 0.8f),
                    radius = bubble.radius / 3,
                    center = Offset(bubble.x - bubble.radius / 3, bubble.y - bubble.radius / 3)
                )
                // Outline
                drawCircle(
                    color = Color.White.copy(alpha = 0.5f),
                    radius = bubble.radius,
                    center = Offset(bubble.x, bubble.y),
                    style = Stroke(width = 3f)
                )
            }
        }
    }
}
