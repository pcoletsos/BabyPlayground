package com.babyplayground.app.ui.activities

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.media.ToneGenerator
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.babyplayground.app.data.AudioEngine
import com.babyplayground.app.core.ui.BabyColors
import kotlin.math.abs

@Composable
fun TiltPlaygroundScreen(navController: NavController) {
    val context = LocalContext.current
    val sensorManager = remember { context.getSystemService(Context.SENSOR_SERVICE) as SensorManager }
    val accelerometer = remember { sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER) }
    
    // Ball State
    var ballX by remember { mutableStateOf(500f) }
    var ballY by remember { mutableStateOf(1000f) }
    
    DisposableEffect(Unit) {
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                event?.let {
                    // Invert x/y for landscape/table-top logic, or just standard mapping
                    // y/x depends on screen orientation. Assuming Portrait for simplicity.
                    val dx = -it.values[0] * 5f
                    val dy = it.values[1] * 5f
                    
                    ballX = (ballX + dx).coerceIn(50f, 1000f) // Clamped to arbitrary screen bounds
                    ballY = (ballY + dy).coerceIn(50f, 2000f)
                }
            }
            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }
        sensorManager.registerListener(listener, accelerometer, SensorManager.SENSOR_DELAY_GAME)
        onDispose { sensorManager.unregisterListener(listener) }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BabyColors.FunBlue)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            // Draw hole
            drawCircle(Color.Black.copy(alpha=0.5f), radius=80f, center=Offset(size.width/2, size.height/2))
            
            // Draw ball
            drawCircle(BabyColors.FunOrange, radius=60f, center=Offset(ballX, ballY))
            
            // Simple goal check
            val dist = kotlin.math.hypot(ballX - size.width/2, ballY - size.height/2)
            if (dist < 50f) {
                // Goal logic, maybe sound
                // Using simplistic check to avoid spamming
            }
        }
    }
}

@Composable
fun ShakeSurpriseScreen(navController: NavController) {
    val context = LocalContext.current
    val sensorManager = remember { context.getSystemService(Context.SENSOR_SERVICE) as SensorManager }
    val accelerometer = remember { sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER) }
    
    var surpriseText by remember { mutableStateOf("Shake Me! 📱") }
    var backgroundColor by remember { mutableStateOf(BabyColors.FunYellow) }
    
    val surprises = listOf("🦁", "🚀", "🌈", "🎸", "🍦", "🎁", "🎈")
    val colors = BabyColors.List
    
    DisposableEffect(Unit) {
        var lastUpdate = 0L
        var lastX = 0f
        var lastY = 0f
        var lastZ = 0f
        
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                event?.let {
                    val curTime = System.currentTimeMillis()
                    if ((curTime - lastUpdate) > 100) {
                        val diffTime = (curTime - lastUpdate)
                        lastUpdate = curTime
                        
                        val x = it.values[0]
                        val y = it.values[1]
                        val z = it.values[2]
                        
                        val speed = abs(x + y + z - lastX - lastY - lastZ) / diffTime * 10000
                        
                        if (speed > 800) { // Shake Threshold
                            surpriseText = surprises.random()
                            backgroundColor = colors.random()
                            AudioEngine.playTone(ToneGenerator.TONE_DTMF_0, 100)
                        }
                        
                        lastX = x
                        lastY = y
                        lastZ = z
                    }
                }
            }
            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }
        sensorManager.registerListener(listener, accelerometer, SensorManager.SENSOR_DELAY_GAME)
        onDispose { sensorManager.unregisterListener(listener) }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .clickable {
                 // Also click to surprise
                 surpriseText = surprises.random()
                 backgroundColor = colors.random()
            },
        contentAlignment = Alignment.Center
    ) {
        Text(text = surpriseText, fontSize = 200.sp)
    }
}
