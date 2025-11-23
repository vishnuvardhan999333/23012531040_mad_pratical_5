package com.example.mad_23012531040_5_pratical.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = PinkPrimary,
    onPrimary = BackgroundWhite,
    secondary = PinkDark,
    background = BackgroundWhite,
    onBackground = TextColor,
    surface = BackgroundWhite,
    onSurface = TextColor
)

@Composable
fun Practical5Theme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography,
        content = content
    )
}
