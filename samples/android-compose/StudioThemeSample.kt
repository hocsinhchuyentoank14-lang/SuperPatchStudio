package io.superpatch.studio.sample

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

enum class ThemeMode { DARK, LIGHT, SYSTEM }

@Immutable
data class StudioExtendedColors(
    val isDark: Boolean,
    val bg: Color,
    val surface: Color,
    val surfaceElevated: Color,
    val border: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val accentPrimary: Color,
    val accentSecondary: Color,
    val accentOnPrimary: Color,
    val accentContainer: Color
)

val LocalStudioColors = staticCompositionLocalOf {
    StudioExtendedColors(
        isDark = true,
        bg = Color(0xFF0B0E14),
        surface = Color(0xFF121722),
        surfaceElevated = Color(0xFF1A2130),
        border = Color.White.copy(alpha = 0.08f),
        textPrimary = Color(0xFFE8EDF5),
        textSecondary = Color(0xFF94A3B8),
        accentPrimary = Color(0xFF1877F2),
        accentSecondary = Color(0xFF3B93FF),
        accentOnPrimary = Color.White,
        accentContainer = Color(0xFF1877F2).copy(alpha = 0.16f)
    )
}

fun TargetApp.accentPrimary(isDark: Boolean): Color = when (this) {
    TargetApp.FACEBOOK -> Color(0xFF1877F2)
    TargetApp.MESSENGER -> Color(0xFF6B5BFF)
    TargetApp.INSTAGRAM -> Color(0xFFE1306C)
    TargetApp.THREADS -> if (isDark) Color(0xFFF5F5F7) else Color(0xFF111318)
}

fun TargetApp.accentSecondary(isDark: Boolean): Color = when (this) {
    TargetApp.FACEBOOK -> Color(0xFF4599FF)
    TargetApp.MESSENGER -> Color(0xFF0084FF)
    TargetApp.INSTAGRAM -> Color(0xFFF77737)
    TargetApp.THREADS -> if (isDark) Color(0xFF9CA3AF) else Color(0xFF4B5563)
}

private val StudioShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

/**
 * Dynamic Obsidian Dark / Clean Light Material 3 theme that smoothly morphs accents
 * whenever the user switches between Facebook, Messenger, Instagram, and Threads.
 */
@Composable
fun StudioThemeSample(
    themeMode: ThemeMode = ThemeMode.DARK,
    selectedApp: TargetApp = TargetApp.FACEBOOK,
    content: @Composable () -> Unit
) {
    val systemDark = isSystemInDarkTheme()
    val isDark = when (themeMode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM -> systemDark
    }

    val animSpec = tween<Color>(durationMillis = 320)
    val primary by animateColorAsState(selectedApp.accentPrimary(isDark), animSpec, label = "primary")
    val secondary by animateColorAsState(selectedApp.accentSecondary(isDark), animSpec, label = "secondary")
    val onPrimary = if (selectedApp == TargetApp.THREADS && isDark) Color(0xFF0B0E14) else Color.White

    val extended = if (isDark) {
        StudioExtendedColors(
            isDark = true,
            bg = Color(0xFF0B0E14),
            surface = Color(0xFF121722),
            surfaceElevated = Color(0xFF1A2130),
            border = Color.White.copy(alpha = 0.08f),
            textPrimary = Color(0xFFE8EDF5),
            textSecondary = Color(0xFF94A3B8),
            accentPrimary = primary,
            accentSecondary = secondary,
            accentOnPrimary = onPrimary,
            accentContainer = primary.copy(alpha = 0.16f)
        )
    } else {
        StudioExtendedColors(
            isDark = false,
            bg = Color(0xFFF3F6FA),
            surface = Color.White,
            surfaceElevated = Color(0xFFE8EEF6),
            border = Color(0xFF0F172A).copy(alpha = 0.09f),
            textPrimary = Color(0xFF0F172A),
            textSecondary = Color(0xFF475569),
            accentPrimary = primary,
            accentSecondary = secondary,
            accentOnPrimary = onPrimary,
            accentContainer = primary.copy(alpha = 0.12f)
        )
    }

    val colorScheme = if (isDark) {
        darkColorScheme(
            primary = primary,
            onPrimary = onPrimary,
            secondary = secondary,
            background = extended.bg,
            surface = extended.surface,
            onSurface = extended.textPrimary
        )
    } else {
        lightColorScheme(
            primary = primary,
            onPrimary = onPrimary,
            secondary = secondary,
            background = extended.bg,
            surface = extended.surface,
            onSurface = extended.textPrimary
        )
    }

    CompositionLocalProvider(LocalStudioColors provides extended) {
        MaterialTheme(
            colorScheme = colorScheme,
            shapes = StudioShapes,
            content = content
        )
    }
}
