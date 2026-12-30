package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Cartoon Pop, Cartoon Read's default theme: raspberry, grape, teal and sunny yellow on paper or ink.
 */
internal object TachiyomiColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFFF8FB1),
        onPrimary = Color(0xFF4D0426),
        primaryContainer = Color(0xFF8F1748),
        onPrimaryContainer = Color(0xFFFFD9E4),
        inversePrimary = Color(0xFFC92A63),
        secondary = Color(0xFFC7B2FF), // Unread badge
        onSecondary = Color(0xFF2C0C74), // Unread badge text
        secondaryContainer = Color(0xFF4B3A86), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFFFFE08A), // Navigation bar selector icon
        tertiary = Color(0xFF5EEAD4), // Downloaded badge
        onTertiary = Color(0xFF003730), // Downloaded badge text
        tertiaryContainer = Color(0xFF005046),
        onTertiaryContainer = Color(0xFF9CF2E4),
        background = Color(0xFF17132A),
        onBackground = Color(0xFFEEE6FA),
        surface = Color(0xFF17132A),
        onSurface = Color(0xFFEEE6FA),
        surfaceVariant = Color(0xFF221D3B), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFFCFC3DD),
        surfaceTint = Color(0xFFFF8FB1),
        inverseSurface = Color(0xFFEEE6FA),
        inverseOnSurface = Color(0xFF2D2840),
        error = Color(0xFFFFB4AB),
        onError = Color(0xFF690005),
        errorContainer = Color(0xFF93000A),
        onErrorContainer = Color(0xFFFFDAD6),
        outline = Color(0xFF988CA8),
        outlineVariant = Color(0xFF4A425E),
        surfaceContainerLowest = Color(0xFF110E21),
        surfaceContainerLow = Color(0xFF1D1833),
        surfaceContainer = Color(0xFF221D3B), // Navigation bar background
        surfaceContainerHigh = Color(0xFF2C2647),
        surfaceContainerHighest = Color(0xFF373053),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFFC92A63),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFFFD9E4),
        onPrimaryContainer = Color(0xFF3F001C),
        inversePrimary = Color(0xFFFFB1C8),
        secondary = Color(0xFF6A3DD9), // Unread badge
        onSecondary = Color(0xFFFFFFFF), // Unread badge text
        secondaryContainer = Color(0xFFFFE08A), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFF2A1840), // Navigation bar selector icon
        tertiary = Color(0xFF007A6E), // Downloaded badge
        onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
        tertiaryContainer = Color(0xFF9CF2E4),
        onTertiaryContainer = Color(0xFF00201C),
        background = Color(0xFFFFF9F0),
        onBackground = Color(0xFF231A33),
        surface = Color(0xFFFFF9F0),
        onSurface = Color(0xFF231A33),
        surfaceVariant = Color(0xFFFCEBE6), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFF54455A),
        surfaceTint = Color(0xFFC92A63),
        inverseSurface = Color(0xFF382E47),
        inverseOnSurface = Color(0xFFFBEEFF),
        error = Color(0xFFBA1A1A),
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFFDAD6),
        onErrorContainer = Color(0xFF410002),
        outline = Color(0xFF857287),
        outlineVariant = Color(0xFFD9C5D8),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFFFF4EA),
        surfaceContainer = Color(0xFFFCEBE6), // Navigation bar background
        surfaceContainerHigh = Color(0xFFF8E5E4),
        surfaceContainerHighest = Color(0xFFF3E0E2),
    )
}
