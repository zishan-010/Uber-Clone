package com.example.uberclone.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = BlackPrimary,
    secondary = GreenAccent,
    background = GrayBg
)

private val DarkColors = darkColorScheme(
    primary = BlackPrimary,
    secondary = GreenAccent
)

@Composable
fun UberCloneTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography,
        content = content
    )
}