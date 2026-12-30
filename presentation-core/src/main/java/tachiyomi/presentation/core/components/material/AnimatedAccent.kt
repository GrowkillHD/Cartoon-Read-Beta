package tachiyomi.presentation.core.components.material

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush

/** Low-frequency theme-derived accent movement for primary controls and selected theme outlines. */
@Composable
fun rememberAnimatedAccentBrush(enabled: Boolean): Brush? {
    val transition = rememberInfiniteTransition(label = "cartoonReadAccent")
    val animationSpec: AnimationSpec<Float> = if (enabled) {
        infiniteRepeatable(
            animation = tween(durationMillis = 5200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse,
        )
    } else {
        snap()
    }
    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = animationSpec,
        label = "cartoonReadAccentProgress",
    )
    if (!enabled) return null

    val scheme = MaterialTheme.colorScheme
    return Brush.linearGradient(
        colors = listOf(scheme.primary, scheme.tertiary, scheme.secondary, scheme.primary),
        start = Offset(progress * 420f, 0f),
        end = Offset((progress + 0.8f) * 420f, 420f),
    )
}
