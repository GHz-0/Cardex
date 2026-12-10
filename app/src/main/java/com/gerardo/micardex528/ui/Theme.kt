package com.gerardo.micardex528.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat

// Oscuro: base casi negra de las capturas + acento turquesa; morado estilo Obsidian como secundario.
private val DarkColors = darkColorScheme(
    primary = Color(0xFF2EE6C5),
    onPrimary = Color(0xFF04201B),
    primaryContainer = Color(0xFF0F2B28),
    onPrimaryContainer = Color(0xFF8DF5E1),
    secondary = Color(0xFFA78BFA),
    onSecondary = Color(0xFF1B1038),
    secondaryContainer = Color(0xFF2A2145),
    onSecondaryContainer = Color(0xFFD9CEFF),
    tertiary = Color(0xFFFF5B4A),
    onTertiary = Color(0xFF2B0603),
    background = Color(0xFF0C0F12),
    onBackground = Color(0xFFE6E8EA),
    surface = Color(0xFF12161B),
    onSurface = Color(0xFFE6E8EA),
    surfaceVariant = Color(0xFF1A1F26),
    onSurfaceVariant = Color(0xFF8A939E),
    surfaceContainerHigh = Color(0xFF161B21),
    outline = Color(0xFF2A313A),
    outlineVariant = Color(0xFF20262D),
    error = Color(0xFFFF5B4A),
    onError = Color(0xFF2B0603),
)

// Claro: el tema por defecto de Obsidian (fondo blanco, panel gris, acento morado).
private val LightColors = lightColorScheme(
    primary = Color(0xFF6B4FD8),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFECE7FB),
    onPrimaryContainer = Color(0xFF3B2A8C),
    secondary = Color(0xFF0E9F8A),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFD9F4EF),
    onSecondaryContainer = Color(0xFF075A4E),
    tertiary = Color(0xFFD93A2B),
    onTertiary = Color(0xFFFFFFFF),
    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFF222222),
    surface = Color(0xFFF6F6F6),
    onSurface = Color(0xFF222222),
    surfaceVariant = Color(0xFFEDEDED),
    onSurfaceVariant = Color(0xFF6E6E6E),
    surfaceContainerHigh = Color(0xFFFFFFFF),
    outline = Color(0xFFDADADA),
    outlineVariant = Color(0xFFE6E6E6),
    error = Color(0xFFD93A2B),
    onError = Color(0xFFFFFFFF),
)

private val Mono = FontFamily.Monospace

// Mono para títulos y etiquetas (como en las capturas), sans para el texto de lectura.
private val AppTypography = Typography(
    displaySmall = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Bold, fontSize = 34.sp, lineHeight = 38.sp, letterSpacing = (-0.5).sp),
    headlineSmall = TextStyle(fontFamily = Mono, fontWeight = FontWeight.SemiBold, fontSize = 22.sp, lineHeight = 28.sp),
    titleMedium = TextStyle(fontWeight = FontWeight.Medium, fontSize = 16.sp, lineHeight = 22.sp),
    bodyLarge = TextStyle(fontSize = 16.sp, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontSize = 14.sp, lineHeight = 20.sp),
    labelLarge = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Medium, fontSize = 13.sp, letterSpacing = 1.sp),
    labelMedium = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Medium, fontSize = 12.sp, letterSpacing = 1.sp),
    labelSmall = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Medium, fontSize = 11.sp, letterSpacing = 2.5.sp),
)

@Composable
fun CardexTheme(dark: Boolean, content: @Composable () -> Unit) {
    val view = LocalView.current
    SideEffect {
        val window = (view.context as android.app.Activity).window
        WindowCompat.getInsetsController(window, view).apply {
            isAppearanceLightStatusBars = !dark
            isAppearanceLightNavigationBars = !dark
        }
    }
    MaterialTheme(
        colorScheme = if (dark) DarkColors else LightColors,
        typography = AppTypography,
        content = content,
    )
}
