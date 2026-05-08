package com.techarena.hub.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = CyanAccent,
    onPrimary = OnCyanPrimary,
    primaryContainer = NavySurfaceVariant,
    onPrimaryContainer = CyanAccent,
    secondary = CyanAccentDark,
    onSecondary = OnCyanPrimary,
    secondaryContainer = NavySurfaceVariant,
    onSecondaryContainer = OnNavyPrimary,
    tertiary = CyanAccentDark,
    background = NavyBase,
    onBackground = OnNavyPrimary,
    surface = NavySurface,
    onSurface = OnNavyPrimary,
    surfaceVariant = NavySurfaceVariant,
    onSurfaceVariant = OnNavySecondary,
    outline = NavyOutline,
    error = ErrorColor,
    onError = OnNavyPrimary,
)

@Composable
fun ProductAppTCHARTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
