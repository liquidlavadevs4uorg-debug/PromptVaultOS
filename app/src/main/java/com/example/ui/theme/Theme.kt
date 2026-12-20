package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class NeumorphicColors(
  val background: Color,
  val surface: Color,
  val surfaceElevated: Color,
  val shadowDark: Color,
  val shadowLight: Color,
  val accent: Color,
  val accentGlow: Color,
  val textPrimary: Color,
  val textSecondary: Color,
  val isDark: Boolean,
)

val DarkNeumorphic = NeumorphicColors(
  background = ObsidianDark,
  surface = ObsidianSurface,
  surfaceElevated = ObsidianElevated,
  shadowDark = ObsidianShadowDark,
  shadowLight = ObsidianShadowLight,
  accent = ElectricCyan,
  accentGlow = ElectricCyanGlow,
  textPrimary = TextDarkPrimary,
  textSecondary = TextDarkSecondary,
  isDark = true,
)

val LightNeumorphic = NeumorphicColors(
  background = FrostedWhite,
  surface = FrostedSurface,
  surfaceElevated = FrostedElevated,
  shadowDark = FrostedShadowDark,
  shadowLight = FrostedShadowLight,
  accent = CyanAccentLight,
  accentGlow = Color(0x220090A8),
  textPrimary = TextLightPrimary,
  textSecondary = TextLightSecondary,
  isDark = false,
)

val LocalNeumorphicColors = staticCompositionLocalOf { DarkNeumorphic }

private val DarkColorScheme = darkColorScheme(
  primary = ElectricCyan,
  onPrimary = ObsidianDark,
  background = ObsidianDark,
  surface = ObsidianSurface,
  onBackground = TextDarkPrimary,
  onSurface = TextDarkPrimary,
  surfaceVariant = ObsidianElevated,
  onSurfaceVariant = TextDarkSecondary,
)

private val LightColorScheme = lightColorScheme(
  primary = CyanAccentLight,
  onPrimary = FrostedElevated,
  background = FrostedWhite,
  surface = FrostedSurface,
  onBackground = TextLightPrimary,
  onSurface = TextLightPrimary,
  surfaceVariant = FrostedElevated,
  onSurfaceVariant = TextLightSecondary,
)

@Composable
fun PromptVaultTheme(
  darkTheme: Boolean = true, // Default to obsidian dark mode as primary aesthetic
  content: @Composable () -> Unit,
) {
  val neumorphicColors = if (darkTheme) DarkNeumorphic else LightNeumorphic
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  CompositionLocalProvider(LocalNeumorphicColors provides neumorphicColors) {
    MaterialTheme(
      colorScheme = colorScheme,
      typography = Typography,
      content = content,
    )
  }
}
