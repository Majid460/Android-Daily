package be.business.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = NightLagoon,
    secondary = MintGlow,
    tertiary = Ember,
    background = DuskSurface,
    surface = DuskSurface,
    surfaceVariant = DuskPanel,
    primaryContainer = LagoonBlue,
    secondaryContainer = Seafoam,
    tertiaryContainer = Clay,
    onPrimary = Ink,
    onSecondary = Ink,
    onTertiary = Ink
)

private val LightColorScheme = lightColorScheme(
    primary = LagoonBlue,
    secondary = Seafoam,
    tertiary = Clay,
    background = WarmSand,
    surface = ColorWhite,
    surfaceVariant = ColorMist,
    primaryContainer = ColorSky,
    secondaryContainer = ColorMint,
    tertiaryContainer = ColorPeach,
    onPrimary = ColorWhite,
    onSecondary = ColorWhite,
    onTertiary = ColorWhite,
    onBackground = Ink,
    onSurface = Ink
)

@Composable
fun AndroidPracticeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
