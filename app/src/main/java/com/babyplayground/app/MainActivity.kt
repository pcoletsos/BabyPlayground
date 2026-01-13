package com.babyplayground.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.babyplayground.app.core.ui.BabyPlaygroundTheme
import com.babyplayground.app.data.SettingsRepository
import com.babyplayground.app.ui.navigation.BabyNavigationGraph
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val settingsRepo = SettingsRepository(this)
        
        setContent {
            // Observe settings state
            val isCalmMode by settingsRepo.calmMode.collectAsState(initial = false)
            val isHighContrast by settingsRepo.highContrast.collectAsState(initial = false)
            // Note: High contrast mainly affects colors effectively handled by "Calm" or manual contrast logic.
            // For now, we map Calm Mode directly to the theme.
            
            BabyPlaygroundTheme(isCalmMode = isCalmMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                   val navController = rememberNavController()
                   BabyNavigationGraph(navController = navController)
                }
            }
        }
    }
}
