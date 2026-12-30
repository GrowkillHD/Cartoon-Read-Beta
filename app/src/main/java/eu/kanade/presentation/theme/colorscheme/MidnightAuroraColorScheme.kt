package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/** Midnight blue with aurora cyan, violet and mint accents. */
internal object MidnightAuroraColorScheme : BaseColorScheme() {
    override val darkScheme = darkColorScheme(
        primary = Color(0xFF8DE0FF),
        onPrimary = Color(0xFF003545),
        primaryContainer = Color(0xFF005066),
        onPrimaryContainer = Color(0xFFC2F1FF),
        secondary = Color(0xFFB8A1FF),
        onSecondary = Color(0xFF2D1A63),
        secondaryContainer = Color(0xFF47347D),
        onSecondaryContainer = Color(0xFFE9DDFF),
        tertiary = Color(0xFF8CE6C3),
        onTertiary = Color(0xFF003829),
        tertiaryContainer = Color(0xFF00513C),
        onTertiaryContainer = Color(0xFFA8F2D2),
        background = Color(0xFF0B1020),
        onBackground = Color(0xFFE1E8F8),
        surface = Color(0xFF0B1020),
        onSurface = Color(0xFFE1E8F8),
        surfaceVariant = Color(0xFF252D45),
        onSurfaceVariant = Color(0xFFC2CBE0),
        outline = Color(0xFF8994AD),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFF006780),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFBDEBFA),
        onPrimaryContainer = Color(0xFF001F29),
        secondary = Color(0xFF6242A6),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFE9DDFF),
        onSecondaryContainer = Color(0xFF24104F),
        tertiary = Color(0xFF216C53),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFB2F1D8),
        onTertiaryContainer = Color(0xFF002116),
        background = Color(0xFFF2F7FF),
        onBackground = Color(0xFF171D2B),
        surface = Color(0xFFF2F7FF),
        onSurface = Color(0xFF171D2B),
        surfaceVariant = Color(0xFFDCE5F5),
        onSurfaceVariant = Color(0xFF414A5E),
        outline = Color(0xFF717B91),
    )
}
