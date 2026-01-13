package com.babyplayground.app.ui.activities

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.babyplayground.app.core.ui.BabyColors
import kotlin.math.hypot

@Composable
fun MatchShapeScreen(navController: NavController) {
    val density = LocalDensity.current
    var isMatched by remember { mutableStateOf(false) }
    
    // Target position (Center)
    val targetSize = with(density) { 200.dp.toPx() }
    
    // Draggable shape state
    var shapeOffset by remember { mutableStateOf(Offset(200f, 1000f)) } // Start somewhere bottom
    
    LaunchedEffect(isMatched) {
        if (isMatched) {
            // Wait and reset
            kotlinx.coroutines.delay(1000)
            isMatched = false
            shapeOffset = Offset(200f, 1000f)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        if (isMatched) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "YAY!", fontSize = 100.sp)
            }
        }
        
        Canvas(modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
               detectDragGestures { change, dragAmount ->
                   change.consume()
                   if (!isMatched) {
                       shapeOffset += dragAmount
                       
                       // Check match (Center is roughly w/2, h/2)
                       val centerX = size.width / 2
                       val centerY = size.height / 2
                       
                       val dist = hypot(shapeOffset.x - centerX, shapeOffset.y - centerY)
                       if (dist < 100f) {
                           shapeOffset = Offset(centerX.toFloat(), centerY.toFloat())
                           isMatched = true
                           // Play success sound
                       }
                   }
               }
            }
        ) {
            val cx = size.width / 2
            val cy = size.height / 2
            
            // Draw Target Outline (Square for simplicity for now)
            drawRect(
                color = Color.Gray,
                topLeft = Offset(cx - targetSize/2, cy - targetSize/2),
                size = Size(targetSize, targetSize),
                style = Stroke(width = 10f)
            )
            
            // Draw Draggable Shape (Square)
            val shapeSize = targetSize
            drawRect(
                color = if (isMatched) BabyColors.FunGreen else BabyColors.FunBlue,
                topLeft = Offset(shapeOffset.x - shapeSize/2, shapeOffset.y - shapeSize/2),
                size = Size(shapeSize, shapeSize),
                style = Fill
            )
        }
    }
}
// Helper for font size in canvas scope context if needed, but using Box text overlay

