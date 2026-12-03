package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val PolyBookLightColorScheme = lightColorScheme(
    primary = PolyBluePrimary,
    onPrimary = Color.White,
    primaryContainer = PolyBlueContainer,
    onPrimaryContainer = PolyBlueOnContainer,
    secondary = PolyAzureSecondary,
    onSecondary = Color.White,
    secondaryContainer = PolyAzureContainer,
    onSecondaryContainer = PolyAzureOnContainer,
    tertiary = PolyCyanTertiary,
    onTertiary = Color.White,
    tertiaryContainer = PolyCyanContainer,
    onTertiaryContainer = PolyCyanOnContainer,
    background = SurfacePorcelain,
    onBackground = InkNavy,
    surface = SurfacePureWhite,
    onSurface = InkNavy,
    surfaceVariant = SurfaceIceMedium,
    onSurfaceVariant = InkSlate,
    surfaceContainerLowest = SurfacePureWhite,
    surfaceContainerLow = SurfaceIceLow,
    surfaceContainer = SurfaceIceMedium,
    surfaceContainerHigh = SurfaceIceHigh,
    outline = OutlineBlueSoft,
    outlineVariant = OutlineBlueSubtle,
    error = DangerRed,
    onError = Color.White,
    errorContainer = DangerRedContainer,
    onErrorContainer = DangerRed
)

private val PolyBookDarkColorScheme = darkColorScheme(
    primary = DarkBluePrimary,
    onPrimary = DarkBlueOnPrimary,
    primaryContainer = DarkBlueContainer,
    onPrimaryContainer = Color.White,
    secondary = Color(0xFF74B3FF),
    onSecondary = Color(0xFF03234B),
    secondaryContainer = Color(0xFF14355E),
    onSecondaryContainer = Color(0xFFDCEBFF),
    tertiary = Color(0xFF67D7E5),
    onTertiary = Color(0xFF00363D),
    background = DarkBlueprintBg,
    onBackground = DarkInkLight,
    surface = DarkBlueprintSurface,
    onSurface = DarkInkLight,
    surfaceVariant = DarkBlueprintSurfaceHigh,
    onSurfaceVariant = DarkInkMuted,
    surfaceContainerLowest = DarkBlueprintBg,
    surfaceContainerLow = DarkBlueprintSurface,
    surfaceContainer = DarkBlueprintSurfaceHigh,
    outline = Color(0xFF32496E),
    outlineVariant = Color(0xFF213452),
    error = Color(0xFFFF8A80),
    onError = Color(0xFF5F0A0A)
)

val PolyBookShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun PolyBookTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) PolyBookDarkColorScheme else PolyBookLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = PolyBookTypography,
        shapes = PolyBookShapes,
        content = content
    )
}
