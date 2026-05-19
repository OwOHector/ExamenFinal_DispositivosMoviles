package com.example.examen.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView

private val DarkColorScheme = darkColorScheme(
    primary = Orange80,
    secondary = OrangeGrey80,
    tertiary = WarmBeige80,
    background = Color(0xFF1A1208),
    surface = Color(0xFF2D1B00),
    onPrimary = Color(0xFF3E1A00),
    onSecondary = Color(0xFF3E2A15),
    onTertiary = Color(0xFF3E2E1A),
    onBackground = Color(0xFFFFF0E0),
    onSurface = Color(0xFFFFF0E0),
)

private val LightColorScheme = lightColorScheme(
    primary = Orange40,
    secondary = Green40,
    tertiary = Red40,
    background = BackgroundWarm,
    surface = SurfaceWarm,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    surfaceVariant = CardWarm,
    onSurfaceVariant = TextSecondary,
)

@Composable
fun ExamenTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
