package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/** Soft sakura pinks and plum accents, balanced for light and dark reading surfaces. */
internal object SakuraBloomColorScheme : BaseColorScheme() {
    override val darkScheme = darkColorScheme(
        primary = Color(0xFFFFB1C8), onPrimary = Color(0xFF5B1033),
        primaryContainer = Color(0xFF7A294D), onPrimaryContainer = Color(0xFFFFD9E4),
        inversePrimary = Color(0xFF9A4267),
        secondary = Color(0xFFD8B8FF), onSecondary = Color(0xFF40245E),
        secondaryContainer = Color(0xFF583B77), onSecondaryContainer = Color(0xFFF0DBFF),
        tertiary = Color(0xFFFFD28D), onTertiary = Color(0xFF482900),
        tertiaryContainer = Color(0xFF654014), onTertiaryContainer = Color(0xFFFFDDB0),
        background = Color(0xFF21131D), onBackground = Color(0xFFF8E9EF),
        surface = Color(0xFF21131D), onSurface = Color(0xFFF8E9EF),
        surfaceVariant = Color(0xFF392633), onSurfaceVariant = Color(0xFFDCC3CF),
        surfaceTint = Color(0xFFFFB1C8),
        inverseSurface = Color(0xFFF8E9EF), inverseOnSurface = Color(0xFF382832),
        error = Color(0xFFFFB4AB), onError = Color(0xFF690005),
        errorContainer = Color(0xFF93000A), onErrorContainer = Color(0xFFFFDAD6),
        outline = Color(0xFFA88A98), outlineVariant = Color(0xFF59414E),
        surfaceContainerLowest = Color(0xFF190E16), surfaceContainerLow = Color(0xFF2C1C27),
        surfaceContainer = Color(0xFF392633), surfaceContainerHigh = Color(0xFF44303D),
        surfaceContainerHighest = Color(0xFF503B49),
    )
    override val lightScheme = lightColorScheme(
        primary = Color(0xFF9A4267), onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFFFD9E4), onPrimaryContainer = Color(0xFF3F001C),
        inversePrimary = Color(0xFFFFB1C8),
        secondary = Color(0xFF76528E), onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFF0DBFF), onSecondaryContainer = Color(0xFF2B1049),
        tertiary = Color(0xFF805A16), onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFFFDDB0), onTertiaryContainer = Color(0xFF291800),
        background = Color(0xFFFFF7F9), onBackground = Color(0xFF291821),
        surface = Color(0xFFFFF7F9), onSurface = Color(0xFF291821),
        surfaceVariant = Color(0xFFF4E1E8), onSurfaceVariant = Color(0xFF55414B),
        surfaceTint = Color(0xFF9A4267),
        inverseSurface = Color(0xFF3E2B35), inverseOnSurface = Color(0xFFFFECF2),
        error = Color(0xFFBA1A1A), onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFFDAD6), onErrorContainer = Color(0xFF410002),
        outline = Color(0xFF89727D), outlineVariant = Color(0xFFDCC5CF),
        surfaceContainerLowest = Color(0xFFFFFFFF), surfaceContainerLow = Color(0xFFFFF0F4),
        surfaceContainer = Color(0xFFF8E8EE), surfaceContainerHigh = Color(0xFFF1E0E7),
        surfaceContainerHighest = Color(0xFFEAD8E1),
    )
}
