package com.dhakhirat.talib.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density

private val Cream = Color(0xFFF7F0E3)
private val Paper = Color(0xFFFFFCF6)
private val Brown = Color(0xFF76543A)
private val DarkBrown = Color(0xFF493322)
private val DarkBackground = Color(0xFF211C18)
private val DarkSurface = Color(0xFF302820)
private val LightText = Color(0xFFF4EBDD)

@Composable
fun NotebookTheme(
    darkTheme: Boolean = false,
    fontSize: String = "medium",
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) {
        darkColorScheme(
            primary = Color(0xFFD6B18A),
            onPrimary = DarkBackground,
            secondary = Color(0xFFC5A17C),
            background = DarkBackground,
            onBackground = LightText,
            surface = DarkSurface,
            onSurface = LightText
        )
    } else {
        lightColorScheme(
            primary = Brown,
            onPrimary = Color.White,
            secondary = DarkBrown,
            background = Cream,
            onBackground = DarkBrown,
            surface = Paper,
            onSurface = DarkBrown
        )
    }

    val density = LocalDensity.current
    val multiplier = when (fontSize) {
        "small" -> 0.85f
        "large" -> 1.2f
        else -> 1f
    }

    CompositionLocalProvider(
        LocalDensity provides Density(
            density = density.density,
            fontScale = density.fontScale * multiplier
        )
    ) {
        MaterialTheme(
            colorScheme = colors,
            content = content
        )
    }
}
