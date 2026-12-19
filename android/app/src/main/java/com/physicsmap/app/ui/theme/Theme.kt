package com.physicsmap.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import com.physicsmap.app.data.model.ThemeMode

@Immutable
data class HardwareColors(
    val isDarkChassis: Boolean,
    val chassisBackground: Color,
    val moduleSurface: Color,
    val moduleAltSurface: Color,
    val hairline: Color,
    val microDot: Color,
    val circuitTrace: Color,
    val oledSurface: Color,
    val oledBorder: Color,
    val oledOnSurface: Color,
    val oledMuted: Color,
    val oledGridDot: Color,
    val signalRed: Color,
    val warningAccent: Color,
    val inkPrimary: Color,
    val inkMuted: Color,
)

val LightHardwareColors = HardwareColors(
    isDarkChassis = false,
    chassisBackground = LightBackground,
    moduleSurface = LightSurfaceLowest,
    moduleAltSurface = LightSurfaceLow,
    hairline = LightOutlineVariant,
    microDot = Color(0xFFD0D4DC),
    circuitTrace = LightOutline,
    oledSurface = OledPitchBlack,
    oledBorder = Color(0xFF1F2229),
    oledOnSurface = OledTextPrimary,
    oledMuted = OledTextMuted,
    oledGridDot = OledGridDot,
    signalRed = LightSignalRed,
    warningAccent = LightWarning,
    inkPrimary = LightOnBackground,
    inkMuted = LightOnSurfaceVariant,
)

val DarkHardwareColors = HardwareColors(
    isDarkChassis = true,
    chassisBackground = DarkBackground,
    moduleSurface = DarkSurfaceLow,
    moduleAltSurface = DarkSurface,
    hairline = DarkOutlineVariant,
    microDot = Color(0xFF1E2128),
    circuitTrace = DarkOutline,
    oledSurface = OledDeepBlack,
    oledBorder = DarkOutlineVariant,
    oledOnSurface = DarkOnBackground,
    oledMuted = DarkOutline,
    oledGridDot = Color(0xFF1B1E24),
    signalRed = DarkSignalRed,
    warningAccent = DarkWarning,
    inkPrimary = DarkOnBackground,
    inkMuted = DarkOnSurfaceVariant,
)

val LocalHardwareColors = staticCompositionLocalOf { LightHardwareColors }

private val LightColorScheme = lightColorScheme(
    primary = LightOnBackground,
    onPrimary = Color.White,
    primaryContainer = LightSurfaceLow,
    onPrimaryContainer = LightOnBackground,
    secondary = LightOnSurfaceVariant,
    onSecondary = Color.White,
    secondaryContainer = LightSurface,
    onSecondaryContainer = LightOnBackground,
    tertiary = LightSignalRed,
    onTertiary = Color.White,
    tertiaryContainer = LightErrorContainer,
    onTertiaryContainer = LightOnErrorContainer,
    error = LightSignalRed,
    onError = Color.White,
    errorContainer = LightErrorContainer,
    onErrorContainer = LightOnErrorContainer,
    background = LightBackground,
    onBackground = LightOnBackground,
    surface = LightBackground,
    onSurface = LightOnBackground,
    surfaceVariant = LightSurface,
    onSurfaceVariant = LightOnSurfaceVariant,
    outline = LightOutline,
    outlineVariant = LightOutlineVariant,
    inverseSurface = OledPitchBlack,
    inverseOnSurface = OledTextPrimary,
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkOnBackground,
    onPrimary = OledPitchBlack,
    primaryContainer = DarkSurfaceHigh,
    onPrimaryContainer = DarkOnBackground,
    secondary = DarkOnSurfaceVariant,
    onSecondary = DarkSurfaceLow,
    secondaryContainer = DarkSurface,
    onSecondaryContainer = DarkOnBackground,
    tertiary = DarkSignalRed,
    onTertiary = Color(0xFF212121),
    tertiaryContainer = DarkErrorContainer,
    onTertiaryContainer = DarkOnErrorContainer,
    error = Color(0xFFFF6961),
    onError = Color(0xFF450B08),
    errorContainer = DarkErrorContainer,
    onErrorContainer = DarkOnErrorContainer,
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkBackground,
    onSurface = DarkOnBackground,
    surfaceVariant = DarkSurfaceHigh,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
    inverseSurface = LightBackground,
    inverseOnSurface = LightOnBackground,
)

@Composable
fun PhysicsKnowledgeMapTheme(
    themeMode: ThemeMode = ThemeMode.LIGHT_CHASSIS,
    content: @Composable () -> Unit,
) {
    val useDark = when (themeMode) {
        ThemeMode.LIGHT_CHASSIS -> false
        ThemeMode.NOTHING_DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    val hwColors = if (useDark) DarkHardwareColors else LightHardwareColors
    val colorScheme = if (useDark) DarkColorScheme else LightColorScheme

    CompositionLocalProvider(LocalHardwareColors provides hwColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = PhysicsTypography,
            content = content,
        )
    }
}
