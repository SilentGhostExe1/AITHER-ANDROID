package com.aithergroup.aither.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AitherColors = darkColorScheme(
    primary = Color(0xFF9B7BFF),
    onPrimary = Color(0xFF170D32),
    secondary = Color(0xFF68C7F5),
    background = Color(0xFF09090F),
    surface = Color(0xFF14141E),
    surfaceVariant = Color(0xFF222231),
    onBackground = Color(0xFFF5F2FF),
    onSurface = Color(0xFFF5F2FF)
)

@Composable
fun AitherTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AitherColors,
        content = content
    )
}
