package com.babyplayground.app.ui.activities

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.navigation.NavController
import com.babyplayground.app.core.ui.BabyColors
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

data class PoppableShape(
    val id: Long,
    val x: Float,
    val y: Float,
    val type: ShapeType,
    val color: Color,
    val scale: Animatable<Float, *> = Animatable(0f),
    val alpha: Animatable<Float, *> = Animatable(1f)
)

enum class ShapeType { CIRCLE, HEART, STAR, SQUARE }

@Composable
fun BigShapePopperScreen(navController: NavController) { // Renamed from Placeholder
    val scope = rememberCoroutineScope()
    val shapes = remember { mutableStateListOf<PoppableShape>() }
    val colors = BabyColors.List

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .pointerInput(Unit) {
                detectTapGestures(onTap = { offset ->
                    // Spawn a shape on tap
                    val newShape = PoppableShape(
                        id = System.nanoTime(),
                        x = offset.x,
                        y = offset.y,
                        type = ShapeType.values().random(),
                        color = colors.random()
                    )
                    shapes.add(newShape)
                    
                    scope.launch {
                        // Pop in
                        newShape.scale.animateTo(1.5f, tween(300))
                        newShape.scale.animateTo(1.0f, tween(200))
                        
                        // Wait
                        delay(1000)
                        
                        // Fade out
                        launch { newShape.scale.animateTo(2.0f, tween(1000)) }
                        newShape.alpha.animateTo(0f, tween(1000))
                        shapes.remove(newShape)
                    }
                })
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            shapes.forEach { shape ->
                val size = 200f * shape.scale.value
                val alpha = shape.alpha.value
                
                if (alpha > 0) {
                    when (shape.type) {
                        ShapeType.CIRCLE -> {
                            drawCircle(
                                color = shape.color,
                                radius = size / 2,
                                center = Offset(shape.x, shape.y),
                                alpha = alpha
                            )
                        }
                        ShapeType.SQUARE -> {
                            drawRect(
                                color = shape.color,
                                topLeft = Offset(shape.x - size / 2, shape.y - size / 2),
                                size = Size(size, size),
                                alpha = alpha
                            )
                        }
                        ShapeType.HEART -> {
                            val path = Path().apply {
                                val w = size
                                val h = size
                                val x = shape.x - w/2
                                val y = shape.y - h/2
                                moveTo(x + w / 2, y + h / 5)
                                cubicTo(x + 5 * w / 14, y, x, y + h / 15, x, y + 2 * h / 5)
                                cubicTo(x, y + 2 * h / 3, x + w / 2, y + 4 * h / 5, x + w / 2, y + h)
                                cubicTo(x + w / 2, y + 4 * h / 5, x + w, y + 2 * h / 3, x + w, y + 2 * h / 5)
                                cubicTo(x + w, y + h / 15, x + 9 * w / 14, y, x + w / 2, y + h / 5)
                            }
                            drawPath(path, shape.color, alpha = alpha)
                        }
                        ShapeType.STAR -> {
                             val path = Path().apply {
                                val cx = shape.x
                                val cy = shape.y
                                val outerRadius = size / 2
                                val innerRadius = size / 5
                                for (i in 0 until 5) {
                                    val angleOuter = Math.toRadians((i * 72 - 90).toDouble())
                                    val angleInner = Math.toRadians((i * 72 + 36 - 90).toDouble())
                                    val x1 = (cx + Math.cos(angleOuter) * outerRadius).toFloat()
                                    val y1 = (cy + Math.sin(angleOuter) * outerRadius).toFloat()
                                    val x2 = (cx + Math.cos(angleInner) * innerRadius).toFloat()
                                    val y2 = (cy + Math.sin(angleInner) * innerRadius).toFloat()
                                    if (i == 0) moveTo(x1, y1) else lineTo(x1, y1)
                                    lineTo(x2, y2)
                                }
                                close()
                            }
                            drawPath(path, shape.color, alpha = alpha)
                        }
                    }
                }
            }
        }
    }
}
