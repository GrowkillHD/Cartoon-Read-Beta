package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/** Soft cherry-blossom pink with warm plum and petal accents. */
internal object SakuraBloomColorScheme : BaseColorScheme() {
    override val darkScheme = darkColorScheme(
        primary = Color(0xFFFFB1C8),
        onPrimary = Color(0xFF5C1230),
        primaryContainer = Color(0xFF82304D),
        onPrimaryContainer = Color(0xFFFFD9E3),
        secondary = Color(0xFFF4B5D0),
        onSecondary = Color(0xFF4B2038),
        secondaryContainer = Color(0xFF65364F),
        onSecondaryContainer = Color(0xFFFFD9E8),
        tertiary = Color(0xFFF6D39C),
        onTertiary = Color(0xFF432C05),
        tertiaryContainer = Color(0xFF5E451B),
        onTertiaryContainer = Color(0xFFFFE2B0),
        background = Color(0xFF21151D),
        onBackground = Color(0xFFF5E0E8),
        surface = Color(0xFF21151D),
        onSurface = Color(0xFFF5E0E8),
        surfaceVariant = Color(0xFF3C2934),
        onSurfaceVariant = Color(0xFFDCC1CE),
        outline = Color(0xFFA88A99),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFFA53B63),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFFFD9E3),
        onPrimaryContainer = Color(0xFF3F001C),
        secondary = Color(0xFF87506B),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFFFD9E8),
        onSecondaryContainer = Color(0xFF351027),
        tertiary = Color(0xFF775A25),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFFFE2B0),
        onTertiaryContainer = Color(0xFF271900),
        background = Color(0xFFFFF7FA),
        onBackground = Color(0xFF261820),
        surface = Color(0xFFFFF7FA),
        onSurface = Color(0xFF261820),
        surfaceVariant = Color(0xFFF3DDE6),
        onSurfaceVariant = Color(0xFF51404A),
        outline = Color(0xFF83717B),
    )
}
