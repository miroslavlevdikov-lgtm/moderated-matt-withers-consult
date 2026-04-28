package service.mattwithersconsult.app.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = TMWRSPrimaryDark,
    secondary = TMWRSAccent,
    tertiary = TMWRSAccent,
    background = TMWRSBackgroundDark,
    surface = TMWRSSurfaceDark,
    onPrimary = TMWRSOnPrimaryDark,
    onSecondary = TMWRSOnPrimaryDark,
    onBackground = TMWRSOnSurfaceDark,
    onSurface = TMWRSOnSurfaceDark,
    outline = TMWRSBorderDark,
    surfaceVariant = TMWRSSurfaceDark,
    onSurfaceVariant = TMWRSMutedDark,
)

private val LightColorScheme = lightColorScheme(
    primary = TMWRSPrimary,
    secondary = TMWRSAccent,
    tertiary = TMWRSAccent,
    background = TMWRSBackground,
    surface = TMWRSSurface,
    onPrimary = TMWRSOnPrimary,
    onSecondary = TMWRSOnPrimary,
    onBackground = TMWRSOnSurface,
    onSurface = TMWRSOnSurface,
    outline = TMWRSBorder,
    surfaceVariant = TMWRSSurface,
    onSurfaceVariant = TMWRSMuted,
)

@Composable
fun ServiceSkeletonTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
