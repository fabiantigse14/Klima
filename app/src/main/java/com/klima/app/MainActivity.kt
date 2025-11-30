package com.klima.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.klima.app.ui.screens.DashboardScreen
import com.klima.app.ui.screens.OnboardingScreen
import com.klima.app.ui.screens.WelcomeScreen
import com.klima.app.ui.theme.KlimaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KlimaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = androidx.compose.material3.MaterialTheme.colorScheme.background
                ) {
                    KlimaApp()
                }
            }
        }
    }
}

@Composable
fun KlimaApp() {
    // Simple state-based navigation for demo purposes
    enum class Screen { Welcome, Onboarding, Dashboard }
    var currentScreen by remember { mutableStateOf(Screen.Welcome) }

    when (currentScreen) {
        Screen.Welcome -> WelcomeScreen(onNavigateToAuth = { currentScreen = Screen.Onboarding })
        Screen.Onboarding -> OnboardingScreen(onFinished = { currentScreen = Screen.Dashboard })
        Screen.Dashboard -> DashboardScreen()
    }
}
