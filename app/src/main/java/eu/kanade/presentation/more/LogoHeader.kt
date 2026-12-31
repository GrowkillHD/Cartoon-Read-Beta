package eu.kanade.presentation.more

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import eu.kanade.tachiyomi.BuildConfig
import eu.kanade.tachiyomi.R
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.i18n.stringResource

const val CREATOR_NAME = "GrowkillHD"

fun appVersionLabel(): String = "(Beta) v${BuildConfig.VERSION_NAME.removeSuffix("-beta")}"

@Composable
fun CreatorMark(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.ic_creator_wrench),
        contentDescription = stringResource(MR.strings.creator_badge_description),
        modifier = modifier,
    )
}

@Composable
private fun CreatorBadge(onClick: (() -> Unit)?) {
    val transition = rememberInfiniteTransition(label = "creatorNeonGradient")
    val offset by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "creatorNeonGradientOffset",
    )
    val gradientColors = listOf(
        Color(0xFF075BFF),
        Color(0xFF00C8FF),
        Color(0xFF536DFF),
        Color(0xFF075BFF),
    )
    val shape = RoundedCornerShape(18.dp)
    val gradient = Brush.linearGradient(
        colors = gradientColors,
        start = Offset(x = offset * 460f, y = 0f),
        end = Offset(x = offset * 460f + 760f, y = 110f),
    )

    Row(
        modifier = Modifier
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .background(gradient, shape)
            .border(1.dp, Brush.linearGradient(gradientColors), shape)
            .padding(horizontal = 12.dp, vertical = 7.dp),
        horizontalArrangement = Arrangement.spacedBy(7.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = stringResource(MR.strings.made_by, CREATOR_NAME),
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White,
        )
        CreatorMark(Modifier.size(18.dp))
    }
}

@Composable
fun LogoHeader(
    iconPadding: PaddingValues = PaddingValues(),
    onCreatorClick: (() -> Unit)? = null,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier.padding(iconPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Image(
                painter = painterResource(R.drawable.cartoonread_mascot),
                contentDescription = null,
                modifier = Modifier.size(128.dp),
            )
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = stringResource(MR.strings.app_name),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    text = appVersionLabel(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                CreatorBadge(onClick = onCreatorClick)
            }
        }

        HorizontalDivider()
    }
}
