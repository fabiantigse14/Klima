package com.klima.app.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = NeonLeaf,
    secondary = NeonLeafDim,
    tertiary = Pink80,
    background = DeepOcean,
    surface = DeepOceanDark,
    onBackground = NeonLeaf,
    onSurface = NeonLeaf
)

private val LightColorScheme = lightColorScheme(
    primary = NeonLeaf,
    secondary = NeonLeafDim,
    tertiary = Pink40,
    background = DeepOcean, // Forcing Dark Mode style even in light
    surface = DeepOceanDark
)

@Composable
fun KlimaTheme(
    darkTheme: Boolean = true, // Force Dark Mode as per spec
    dynamicColor: Boolean = false, // Disable dynamic color to stick to design
    content: @Composable () -> Unit
) {
    val colorScheme = DarkColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
