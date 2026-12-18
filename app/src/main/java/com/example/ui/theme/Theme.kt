package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val TripTortureColorScheme = darkColorScheme(
    primary = VibrantCoral,
    onPrimary = MidnightNavy,
    primaryContainer = CoralMutedContainer,
    onPrimaryContainer = VibrantCoral,
    secondary = MutedGold,
    onSecondary = MidnightNavy,
    secondaryContainer = GoldMutedContainer,
    onSecondaryContainer = MutedGold,
    tertiary = SoftTeal,
    onTertiary = MidnightNavy,
    tertiaryContainer = TealMutedContainer,
    onTertiaryContainer = SoftTeal,
    background = MidnightNavy,
    onBackground = OffWhite,
    surface = DeepBlueGrey,
    onSurface = OffWhite,
    surfaceVariant = ElevatedCardNavy,
    onSurfaceVariant = MutedGrey,
    outline = GlassBorder,
    outlineVariant = SubtleSlate,
    error = ErrorCrimson,
    onError = MidnightNavy,
    scrim = ScrimDark
)

val TripTortureShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun TripTortureTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = TripTortureColorScheme,
        typography = TripTortureTypography,
        shapes = TripTortureShapes,
        content = content
    )
}
