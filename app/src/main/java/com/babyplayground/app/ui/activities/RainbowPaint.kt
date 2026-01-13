package com.babyplayground.app.ui.activities

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.navigation.NavController
import com.babyplayground.app.core.ui.BabyColors

data class PaintLine(
    val points: MutableList<Offset>,
    val color: Color,
    val width: Float = 40f
)

@Composable
fun RainbowPaintScreen(navController: NavController) {
    val lines = remember { mutableStateListOf<PaintLine>() }
    val colors = BabyColors.List
    
    // Simple logic: Change color every new line
    var colorIndex = 0

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragStart = { offset ->
                        val color = colors[colorIndex % colors.size]
                        colorIndex++
                        lines.add(PaintLine(mutableListOf(offset), color))
                    },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        val currentLine = lines.lastOrNull()
                        currentLine?.points?.add(change.position)
                    }
                )
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            lines.forEach { line ->
                if (line.points.size > 1) {
                    val path = androidx.compose.ui.graphics.Path()
                    path.moveTo(line.points.first().x, line.points.first().y)
                    for (i in 1 until line.points.size) {
                        path.lineTo(line.points[i].x, line.points[i].y)
                    }
                    
                    drawPath(
                        path = path,
                        color = line.color,
                        style = Stroke(
                            width = line.width,
                            cap = StrokeCap.Round,
                            join = StrokeJoin.Round
                        )
                    )
                }
            }
        }
        
        FloatingActionButton(
            onClick = { lines.clear() },
            modifier = Modifier.align(Alignment.BottomEnd).run { 
                // Add padding if needed via padding modifier, but let's keep it simple
                this
            },
            containerColor = BabyColors.FunBlue
        ) {
            Icon(Icons.Default.Refresh, contentDescription = "Clear")
        }
    }
}
