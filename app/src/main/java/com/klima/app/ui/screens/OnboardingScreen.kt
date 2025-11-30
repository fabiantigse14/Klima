package com.klima.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.unit.dp
import com.klima.app.ui.components.SquircleShape
import com.klima.app.ui.components.GlassCard
import kotlin.math.roundToInt

@Composable
fun OnboardingScreen(onFinished: () -> Unit) {
    var currentStep by remember { mutableStateOf(0) }
    val steps = listOf("Transporte", "Dieta", "Vivienda")
    val haptic = LocalHapticFeedback.current

    // State for inputs
    var transportValue by remember { mutableStateOf(0f) }
    var dietSelection by remember { mutableStateOf("Omnívoro") }
    var housingValue by remember { mutableStateOf(false) } // e.g., Green Energy

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        LinearProgressIndicator(
            progress = (currentStep + 1) / 3f,
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primary
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f), verticalArrangement = Arrangement.Center) {
            Text(
                text = steps[currentStep],
                style = MaterialTheme.typography.displayMedium,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Pregunta ${currentStep + 1} de 3",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = 0.7f)
            )

            Spacer(modifier = Modifier.height(48.dp))

            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    when (currentStep) {
                        0 -> { // Transport - Slider
                            Text("Kilómetros diarios en coche", color = Color.White)
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "${transportValue.roundToInt()} km",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Slider(
                                value = transportValue,
                                onValueChange = {
                                    transportValue = it
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                },
                                valueRange = 0f..100f,
                                colors = SliderDefaults.colors(
                                    thumbColor = MaterialTheme.colorScheme.primary,
                                    activeTrackColor = MaterialTheme.colorScheme.primary
                                )
                            )
                        }
                        1 -> { // Diet - Pickers (Simplified as Buttons)
                             Text("Tipo de dieta", color = Color.White)
                             Spacer(modifier = Modifier.height(16.dp))
                             listOf("Omnívoro", "Vegetariano", "Vegano").forEach { type ->
                                 OutlinedButton(
                                     onClick = {
                                         dietSelection = type
                                         haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                     },
                                     modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                                     colors = ButtonDefaults.outlinedButtonColors(
                                         containerColor = if (dietSelection == type) MaterialTheme.colorScheme.primary.copy(alpha = 0.2f) else Color.Transparent,
                                         contentColor = if (dietSelection == type) MaterialTheme.colorScheme.primary else Color.White
                                     )
                                 ) {
                                     Text(type)
                                 }
                             }
                        }
                        2 -> { // Housing - Toggle
                            Text("¿Usas energía renovable?", color = Color.White)
                            Spacer(modifier = Modifier.height(16.dp))
                            Switch(
                                checked = housingValue,
                                onCheckedChange = {
                                    housingValue = it
                                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = MaterialTheme.colorScheme.primary,
                                    checkedTrackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                                )
                            )
                        }
                    }
                }
            }
        }

        Button(
            onClick = {
                if (currentStep < 2) currentStep++ else onFinished()
            },
            shape = SquircleShape,
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text(if (currentStep < 2) "Siguiente" else "Finalizar")
        }
    }
}
