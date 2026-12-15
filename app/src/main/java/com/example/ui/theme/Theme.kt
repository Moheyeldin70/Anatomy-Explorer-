package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val ObsidianColorScheme = darkColorScheme(
    primary = ClinicalCyan,
    onPrimary = Color(0xFF04222A),
    primaryContainer = ClinicalCyanContainer,
    onPrimaryContainer = Color(0xFFA5F3FC),
    secondary = ArterialCrimson,
    onSecondary = Color.White,
    secondaryContainer = ArterialCrimsonContainer,
    onSecondaryContainer = Color(0xFFFFD9DF),
    tertiary = VenousBlue,
    onTertiary = Color(0xFF062030),
    background = ObsidianBg,
    onBackground = Color(0xFFF1F5F9),
    surface = ObsidianSurface,
    onSurface = Color(0xFFF1F5F9),
    surfaceVariant = ObsidianSurfaceVariant,
    onSurfaceVariant = Color(0xFF94A3B8),
    outline = ObsidianOutline,
    outlineVariant = Color(0xFF1E293B)
)

private val DaylightColorScheme = lightColorScheme(
    primary = DaylightPrimary,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE0F2FE),
    onPrimaryContainer = Color(0xFF0C4A6E),
    secondary = DaylightSecondary,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE4E6),
    onSecondaryContainer = Color(0xFF881337),
    tertiary = Color(0xFF0EA5E9),
    onTertiary = Color.White,
    background = DaylightBg,
    onBackground = Color(0xFF0F172A),
    surface = DaylightSurface,
    onSurface = Color(0xFF0F172A),
    surfaceVariant = DaylightSurfaceVariant,
    onSurfaceVariant = Color(0xFF475569),
    outline = DaylightOutline,
    outlineVariant = Color(0xFFE2E8F0)
)

val CorAtlasShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun CorAtlasTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) ObsidianColorScheme else DaylightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = CorAtlasTypography,
        shapes = CorAtlasShapes,
        content = content
    )
}
