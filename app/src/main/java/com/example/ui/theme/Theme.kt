package com.example.ui.theme

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.domain.model.PaymentGateway

@Immutable
data class PolyBookExtendedColors(
    val isDark: Boolean,
    val success: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
    val warning: Color,
    val warningContainer: Color,
    val onWarningContainer: Color,
    val danger: Color,
    val dangerContainer: Color,
    val onDangerContainer: Color,
    val starGold: Color,
    val bkashAccent: Color,
    val bkashContainer: Color,
    val bkashButton: Color,
    val nagadAccent: Color,
    val nagadContainer: Color,
    val nagadButton: Color,
    val rocketAccent: Color,
    val rocketContainer: Color,
    val rocketButton: Color,
    val heroGradientStart: Color,
    val heroGradientMid: Color,
    val heroGradientEnd: Color,
    val blueprintGrid: Color,
    val cardBorderHighlight: Color
) {
    fun gatewayAccent(gateway: PaymentGateway?): Color = when (gateway) {
        PaymentGateway.BKASH -> bkashAccent
        PaymentGateway.NAGAD -> nagadAccent
        PaymentGateway.ROCKET -> rocketAccent
        null -> if (isDark) DarkBluePrimary else PolyBluePrimary
    }

    fun gatewayContainer(gateway: PaymentGateway?): Color = when (gateway) {
        PaymentGateway.BKASH -> bkashContainer
        PaymentGateway.NAGAD -> nagadContainer
        PaymentGateway.ROCKET -> rocketContainer
        null -> if (isDark) DarkBlueContainer else PolyBlueContainer
    }

    fun gatewayButtonColor(gateway: PaymentGateway): Color = when (gateway) {
        PaymentGateway.BKASH -> bkashButton
        PaymentGateway.NAGAD -> nagadButton
        PaymentGateway.ROCKET -> rocketButton
    }
}

private val LightExtendedColors = PolyBookExtendedColors(
    isDark = false,
    success = VerifiedGreen,
    successContainer = VerifiedGreenContainer,
    onSuccessContainer = VerifiedGreenOnContainer,
    warning = PendingAmber,
    warningContainer = PendingAmberContainer,
    onWarningContainer = PendingAmberOnContainer,
    danger = DangerRed,
    dangerContainer = DangerRedContainer,
    onDangerContainer = DangerRedOnContainer,
    starGold = StarGoldLight,
    bkashAccent = BkashPink,
    bkashContainer = BkashContainerLight,
    bkashButton = BkashPink,
    nagadAccent = NagadRed,
    nagadContainer = NagadContainerLight,
    nagadButton = NagadRed,
    rocketAccent = RocketPurple,
    rocketContainer = RocketContainerLight,
    rocketButton = RocketPurple,
    heroGradientStart = HeroLightStart,
    heroGradientMid = HeroLightMid,
    heroGradientEnd = HeroLightEnd,
    blueprintGrid = Color.White.copy(alpha = 0.08f),
    cardBorderHighlight = OutlineBlueSubtle
)

private val DarkExtendedColors = PolyBookExtendedColors(
    isDark = true,
    success = DarkVerifiedGreen,
    successContainer = DarkVerifiedGreenContainer,
    onSuccessContainer = DarkVerifiedGreenOnContainer,
    warning = DarkPendingAmber,
    warningContainer = DarkPendingAmberContainer,
    onWarningContainer = DarkPendingAmberOnContainer,
    danger = DarkDangerRed,
    dangerContainer = DarkDangerRedContainer,
    onDangerContainer = DarkDangerRedOnContainer,
    starGold = StarGoldDark,
    bkashAccent = BkashPinkDarkAccent,
    bkashContainer = BkashContainerDark,
    bkashButton = BkashPink,
    nagadAccent = NagadRedDarkAccent,
    nagadContainer = NagadContainerDark,
    nagadButton = Color(0xFFD61F25),
    rocketAccent = RocketPurpleDarkAccent,
    rocketContainer = RocketContainerDark,
    rocketButton = RocketPurple,
    heroGradientStart = HeroDarkStart,
    heroGradientMid = HeroDarkMid,
    heroGradientEnd = HeroDarkEnd,
    blueprintGrid = Color(0xFF7DB4FF).copy(alpha = 0.09f),
    cardBorderHighlight = Color(0xFF283E63)
)

val LocalPolyBookColors = staticCompositionLocalOf { LightExtendedColors }

val MaterialTheme.polyColors: PolyBookExtendedColors
    @Composable
    @ReadOnlyComposable
    get() = LocalPolyBookColors.current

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
    surfaceContainerHighest = SurfaceIceHighest,
    outline = OutlineBlueSoft,
    outlineVariant = OutlineBlueSubtle,
    error = DangerRed,
    onError = Color.White,
    errorContainer = DangerRedContainer,
    onErrorContainer = DangerRedOnContainer,
    inverseSurface = Color(0xFF16243A),
    inverseOnSurface = Color(0xFFF0F5FC),
    inversePrimary = DarkBluePrimary
)

private val PolyBookDarkColorScheme = darkColorScheme(
    primary = DarkBluePrimary,
    onPrimary = DarkBlueOnPrimary,
    primaryContainer = DarkBlueContainer,
    onPrimaryContainer = DarkBlueOnContainer,
    secondary = DarkAzureSecondary,
    onSecondary = DarkAzureOnSecondary,
    secondaryContainer = DarkAzureContainer,
    onSecondaryContainer = DarkAzureOnContainer,
    tertiary = DarkCyanTertiary,
    onTertiary = DarkCyanOnTertiary,
    tertiaryContainer = DarkCyanContainer,
    onTertiaryContainer = DarkCyanOnContainer,
    background = DarkBlueprintBg,
    onBackground = DarkInkLight,
    surface = DarkBlueprintSurface,
    onSurface = DarkInkLight,
    surfaceVariant = DarkBlueprintSurfaceHigh,
    onSurfaceVariant = DarkInkMuted,
    surfaceContainerLowest = DarkBlueprintSurfaceLowest,
    surfaceContainerLow = DarkBlueprintSurfaceLow,
    surfaceContainer = DarkBlueprintSurfaceMid,
    surfaceContainerHigh = DarkBlueprintSurfaceHigh,
    surfaceContainerHighest = DarkBlueprintSurfaceHighest,
    outline = DarkOutlineSoft,
    outlineVariant = DarkOutlineSubtle,
    error = DarkDangerRed,
    onError = DarkDangerOnError,
    errorContainer = DarkDangerRedContainer,
    onErrorContainer = DarkDangerRedOnContainer,
    inverseSurface = Color(0xFFE6EEF9),
    inverseOnSurface = Color(0xFF0E1B30),
    inversePrimary = PolyBluePrimary
)

val PolyBookShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Composable
private fun animateThemeColor(target: Color): Color =
    animateColorAsState(
        targetValue = target,
        animationSpec = tween(durationMillis = 240),
        label = "poly_theme_color"
    ).value

@Composable
private fun ColorScheme.animated(): ColorScheme = copy(
    primary = animateThemeColor(primary),
    onPrimary = animateThemeColor(onPrimary),
    primaryContainer = animateThemeColor(primaryContainer),
    onPrimaryContainer = animateThemeColor(onPrimaryContainer),
    secondary = animateThemeColor(secondary),
    background = animateThemeColor(background),
    onBackground = animateThemeColor(onBackground),
    surface = animateThemeColor(surface),
    onSurface = animateThemeColor(onSurface),
    surfaceVariant = animateThemeColor(surfaceVariant),
    onSurfaceVariant = animateThemeColor(onSurfaceVariant),
    surfaceContainerLowest = animateThemeColor(surfaceContainerLowest),
    surfaceContainerLow = animateThemeColor(surfaceContainerLow),
    surfaceContainer = animateThemeColor(surfaceContainer),
    surfaceContainerHigh = animateThemeColor(surfaceContainerHigh),
    outline = animateThemeColor(outline),
    outlineVariant = animateThemeColor(outlineVariant)
)

@Composable
fun PolyBookTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val targetScheme = if (darkTheme) PolyBookDarkColorScheme else PolyBookLightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(LocalPolyBookColors provides extendedColors) {
        MaterialTheme(
            colorScheme = targetScheme.animated(),
            typography = PolyBookTypography,
            shapes = PolyBookShapes,
            content = content
        )
    }
}
