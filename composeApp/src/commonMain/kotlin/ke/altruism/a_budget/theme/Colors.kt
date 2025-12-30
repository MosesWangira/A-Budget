package ke.altruism.a_budget.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val LightColorScheme = lightColorScheme(
    primary = Color(0xFF1565C0),            // Blue 700
    onPrimary = Color.White,
    primaryContainer = Color(0xFF90CAF9),
    onPrimaryContainer = Color(0xFF00315F),

    secondary = Color(0xFF6D4C41),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD7CCC8),
    onSecondaryContainer = Color(0xFF3E2723),

    tertiary = Color(0xFF00897B),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFF4DB6AC),
    onTertiaryContainer = Color(0xFF00201A),

    background = Color(0xFFF7F9FC),
    onBackground = Color(0xFF1A1C1E),

    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1A1A1A),

    surfaceVariant = Color(0xFFE1E3E6),
    onSurfaceVariant = Color(0xFF44474F)
)


val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF90CAF9),
    onPrimary = Color(0xFF00315F),
    primaryContainer = Color(0xFF0D47A1),
    onPrimaryContainer = Color.White,

    secondary = Color(0xFFD7CCC8),
    onSecondary = Color(0xFF3E2723),
    secondaryContainer = Color(0xFF5D4037),
    onSecondaryContainer = Color.White,

    tertiary = Color(0xFF4DB6AC),
    onTertiary = Color(0xFF00201A),
    tertiaryContainer = Color(0xFF00796B),
    onTertiaryContainer = Color.White,

    background = Color(0xFF0F141A),
    onBackground = Color(0xFFE3E5E8),

    surface = Color(0xFF121212),
    onSurface = Color(0xFFE3E3E3),

    surfaceVariant = Color(0xFF44474F),
    onSurfaceVariant = Color(0xFFE1E3E6)
)
