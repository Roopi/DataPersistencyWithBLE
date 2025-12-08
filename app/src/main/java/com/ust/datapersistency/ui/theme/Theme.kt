package com.ust.datapersistency.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme // 1. Import darkColorScheme
import androidx.compose.material3.lightColorScheme // 2. Import lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = Purple200,
    secondary = Purple500,
    tertiary = Teal200
)

// 4. Updated Light Color Scheme using lightColorScheme
private val LightColorScheme = lightColorScheme(
    primary = Purple700,
    secondary = Purple200,
    tertiary = Teal200
)

@Composable
fun BleChatTheme(
        darkTheme: Boolean = isSystemInDarkTheme(),
        content: @Composable () -> Unit
) {
    val colors = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colors, // 5. Use 'colorScheme' parameter
        shapes = Shapes,
        typography = Typography,
        content = content
    )
}
