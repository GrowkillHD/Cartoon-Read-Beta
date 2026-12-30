package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/** Deep indigo surfaces with northern-light teal and violet accents. */
internal object MidnightAuroraColorScheme : BaseColorScheme() {
    override val darkScheme = darkColorScheme(
        primary = Color(0xFF8FE8D4), onPrimary = Color(0xFF00382F),
        primaryContainer = Color(0xFF005145), onPrimaryContainer = Color(0xFFACF5E1),
        inversePrimary = Color(0xFF006B5B),
        secondary = Color(0xFFC4B7FF), onSecondary = Color(0xFF30245F),
        secondaryContainer = Color(0xFF493D79), onSecondaryContainer = Color(0xFFE2DBFF),
        tertiary = Color(0xFF9ACBFF), onTertiary = Color(0xFF003354),
        tertiaryContainer = Color(0xFF124B70), onTertiaryContainer = Color(0xFFCDE5FF),
        background = Color(0xFF0D1428), onBackground = Color(0xFFE4E9FF),
        surface = Color(0xFF0D1428), onSurface = Color(0xFFE4E9FF),
        surfaceVariant = Color(0xFF202B46), onSurfaceVariant = Color(0xFFC0C9E5),
        surfaceTint = Color(0xFF8FE8D4),
        inverseSurface = Color(0xFFE4E9FF), inverseOnSurface = Color(0xFF20283B),
        error = Color(0xFFFFB4AB), onError = Color(0xFF690005),
        errorContainer = Color(0xFF93000A), onErrorContainer = Color(0xFFFFDAD6),
        outline = Color(0xFF8995B5), outlineVariant = Color(0xFF404B67),
        surfaceContainerLowest = Color(0xFF080E1F), surfaceContainerLow = Color(0xFF151E36),
        surfaceContainer = Color(0xFF202B46), surfaceContainerHigh = Color(0xFF293653),
        surfaceContainerHighest = Color(0xFF34415F),
    )
    override val lightScheme = lightColorScheme(
        primary = Color(0xFF006B5B), onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFACF5E1), onPrimaryContainer = Color(0xFF002019),
        inversePrimary = Color(0xFF62D8C1),
        secondary = Color(0xFF594B91), onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFE6DEFF), onSecondaryContainer = Color(0xFF1B104D),
        tertiary = Color(0xFF245F88), onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFCDE5FF), onTertiaryContainer = Color(0xFF001D33),
        background = Color(0xFFF7F8FF), onBackground = Color(0xFF171D31),
        surface = Color(0xFFF7F8FF), onSurface = Color(0xFF171D31),
        surfaceVariant = Color(0xFFE2E7F6), onSurfaceVariant = Color(0xFF424A60),
        surfaceTint = Color(0xFF006B5B),
        inverseSurface = Color(0xFF2C3247), inverseOnSurface = Color(0xFFEEF0FF),
        error = Color(0xFFBA1A1A), onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFFDAD6), onErrorContainer = Color(0xFF410002),
        outline = Color(0xFF737B91), outlineVariant = Color(0xFFC3C9DD),
        surfaceContainerLowest = Color(0xFFFFFFFF), surfaceContainerLow = Color(0xFFF0F2FC),
        surfaceContainer = Color(0xFFE9ECF8), surfaceContainerHigh = Color(0xFFE1E5F2),
        surfaceContainerHighest = Color(0xFFD9DEED),
    )
}
