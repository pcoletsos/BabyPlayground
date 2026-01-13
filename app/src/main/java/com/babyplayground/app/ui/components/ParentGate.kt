package com.babyplayground.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog

@Composable
fun ParentGateDialog(
    onDismiss: () -> Unit,
    onSuccess: () -> Unit
) {
    var showDialog by remember { mutableStateOf(true) }
    // Simple gate: Ask 3 questions or just a math question. 
    // Requirement says: "hold a corner for 3 seconds OR simple math question"
    // Let's implement simple math question for now as it is easier to discover for parents but hard for babies.
    
    val num1 = remember { (2..9).random() }
    val num2 = remember { (2..9).random() }
    val answer = num1 + num2
    
    // We will show 3 options
    val options = remember {
        val wrong1 = answer + (1..3).random()
        val wrong2 = answer - (1..3).random()
        listOf(answer, wrong1, wrong2).shuffled()
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = onDismiss,
            title = { Text("Parent Gate") },
            text = {
                Column {
                    Text("To access settings, please answer:", style = MaterialTheme.typography.bodyLarge)
                    Text("$num1 + $num2 = ?", style = MaterialTheme.typography.displayMedium)
                     options.forEach { option ->
                         BigButton(
                             text = option.toString(),
                             onClick = {
                                 if (option == answer) {
                                     showDialog = false
                                     onSuccess()
                                 } else {
                                     onDismiss()
                                 }
                             },
                             modifier = Modifier.padding(4.dp)
                         )
                     }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = onDismiss) {
                    Text("Cancel")
                }
            }
        )
    }
}
