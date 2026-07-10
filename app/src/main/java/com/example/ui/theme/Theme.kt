package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val LuxuryColorScheme = darkColorScheme(
    primary = GoldClassic,
    onPrimary = MatteBlack,
    primaryContainer = GoldDark,
    onPrimaryContainer = TextPrimary,
    
    secondary = EmeraldLight,
    onSecondary = MatteBlack,
    secondaryContainer = EmeraldDark,
    onSecondaryContainer = TextPrimary,
    
    tertiary = GoldLight,
    onTertiary = MatteBlack,
    
    background = MatteBlack,
    onBackground = TextPrimary,
    
    surface = DarkGrey,
    onSurface = TextPrimary,
    
    surfaceVariant = GlassCardBg,
    onSurfaceVariant = TextSecondary,
    
    outline = GoldClassic
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true, // Force luxury dark theme as specified in the style guidelines
    dynamicColor: Boolean = false, // Disable dynamic colors to preserve our branding
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = LuxuryColorScheme,
        typography = Typography,
        content = content
    )
}
