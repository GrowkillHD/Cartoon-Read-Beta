package eu.kanade.presentation.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import eu.kanade.tachiyomi.R

/** Comic lettering for headings only. Body text keeps the system font, which is easier to read. */
private val ComicFontFamily = FontFamily(
    Font(R.font.comic_relief_regular, FontWeight.Normal),
    Font(R.font.comic_relief_bold, FontWeight.Bold),
)

private fun TextStyle.comic() = copy(fontFamily = ComicFontFamily, fontWeight = FontWeight.Bold)

internal val CartoonTypography: Typography = Typography().let { base ->
    base.copy(
        displayLarge = base.displayLarge.comic(),
        displayMedium = base.displayMedium.comic(),
        displaySmall = base.displaySmall.comic(),
        headlineLarge = base.headlineLarge.comic(),
        headlineMedium = base.headlineMedium.comic(),
        headlineSmall = base.headlineSmall.comic(),
        titleLarge = base.titleLarge.comic(),
        titleMedium = base.titleMedium.comic(),
        titleSmall = base.titleSmall.comic(),
    )
}

internal val CartoonShapes = Shapes(
    extraSmall = RoundedCornerShape(10.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp),
)
