package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Professional color scheme — deep indigo with refined surfaces.
 *
 * Key colors:
 * Primary #3949AB
 * Secondary #5C6BC0
 * Tertiary #26A69A
 */
internal object TachiyomiColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFB4C5FF),
        onPrimary = Color(0xFF1A237E),
        primaryContainer = Color(0xFF283593),
        onPrimaryContainer = Color(0xFFDEE1FF),
        inversePrimary = Color(0xFF3949AB),
        secondary = Color(0xFFB4C5FF),
        onSecondary = Color(0xFF1A237E),
        secondaryContainer = Color(0xFF283593),
        onSecondaryContainer = Color(0xFFDEE1FF),
        tertiary = Color(0xFF4DB6AC),
        onTertiary = Color(0xFF003731),
        tertiaryContainer = Color(0xFF00695C),
        onTertiaryContainer = Color(0xFF9FF2E8),
        background = Color(0xFF121218),
        onBackground = Color(0xFFE4E1E9),
        surface = Color(0xFF121218),
        onSurface = Color(0xFFE4E1E9),
        surfaceVariant = Color(0xFF1E1D26),
        onSurfaceVariant = Color(0xFFC7C5D0),
        surfaceTint = Color(0xFFB4C5FF),
        inverseSurface = Color(0xFFE4E1E9),
        inverseOnSurface = Color(0xFF121218),
        error = Color(0xFFFFB4AB),
        onError = Color(0xFF690005),
        errorContainer = Color(0xFF93000A),
        onErrorContainer = Color(0xFFFFDAD6),
        outline = Color(0xFF908F99),
        outlineVariant = Color(0xFF44444F),
        surfaceContainerLowest = Color(0xFF0D0D12),
        surfaceContainerLow = Color(0xFF16161D),
        surfaceContainer = Color(0xFF1E1D26),
        surfaceContainerHigh = Color(0xFF28272F),
        surfaceContainerHighest = Color(0xFF33323A),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFF3949AB),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFDEE1FF),
        onPrimaryContainer = Color(0xFF00105C),
        inversePrimary = Color(0xFFB4C5FF),
        secondary = Color(0xFF3949AB),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFDEE1FF),
        onSecondaryContainer = Color(0xFF00105C),
        tertiary = Color(0xFF00695C),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFF9FF2E8),
        onTertiaryContainer = Color(0xFF00201C),
        background = Color(0xFFFAF8FF),
        onBackground = Color(0xFF1A1B21),
        surface = Color(0xFFFAF8FF),
        onSurface = Color(0xFF1A1B21),
        surfaceVariant = Color(0xFFE8E7F0),
        onSurfaceVariant = Color(0xFF45464F),
        surfaceTint = Color(0xFF3949AB),
        inverseSurface = Color(0xFF2F3036),
        inverseOnSurface = Color(0xFFF1F0F7),
        error = Color(0xFFBA1A1A),
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFFDAD6),
        onErrorContainer = Color(0xFF410002),
        outline = Color(0xFF767680),
        outlineVariant = Color(0xFFC7C5D0),
        surfaceContainerLowest = Color(0xFFF5F3FA),
        surfaceContainerLow = Color(0xFFF0EEF5),
        surfaceContainer = Color(0xFFEAE8F0),
        surfaceContainerHigh = Color(0xFFE4E2EA),
        surfaceContainerHighest = Color(0xFFDEDCE4),
    )
}
