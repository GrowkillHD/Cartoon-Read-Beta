package tachiyomi.presentation.core.components.material

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import tachiyomi.presentation.core.R

/** Enables short acknowledgement sounds for clickable Material surfaces. */
val LocalUiInteractionSoundsEnabled = androidx.compose.runtime.compositionLocalOf { false }

/**
 * Process-scoped UI tap sound. One stream is reused and stopped before the next tap,
 * avoiding overlapping tones and per-click player allocation.
 */
object UiInteractionSoundPlayer {
    @Volatile private var pool: SoundPool? = null

    @Volatile private var soundId: Int = 0

    @Volatile private var loaded = false
    @Volatile private var pendingPlay = false
    private var streamId: Int = 0

    @Synchronized
    private fun ensureLoaded(context: Context) {
        if (pool != null) return
        val attributes = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()
        val soundPool = SoundPool.Builder()
            .setAudioAttributes(attributes)
            .setMaxStreams(1)
            .build()
        pool = soundPool
        soundPool.setOnLoadCompleteListener { callbackPool, sampleId, status ->
            synchronized(this) {
                // The load callback can race with load() returning its sample ID.
                if (pool === callbackPool && (soundId == 0 || sampleId == soundId)) {
                    loaded = status == 0
                    if (loaded && pendingPlay) {
                        pendingPlay = false
                        playLoaded(callbackPool, sampleId)
                    }
                }
            }
        }
        soundId = soundPool.load(context.applicationContext, R.raw.ui_tap, 1)
    }

    fun preload(context: Context) {
        ensureLoaded(context)
    }

    @Synchronized
    fun play(context: Context) {
        ensureLoaded(context)
        val soundPool = pool ?: return
        if (!loaded) {
            // Keep the first tap instead of silently dropping it while the WAV loads.
            pendingPlay = true
            return
        }
        playLoaded(soundPool, soundId)
    }

    private fun playLoaded(soundPool: SoundPool, sampleId: Int) {
        if (streamId != 0) soundPool.stop(streamId)
        streamId = soundPool.play(sampleId, 0.55f, 0.55f, 1, 0, 1f)
    }

    @Synchronized
    fun release() {
        pool?.release()
        pool = null
        soundId = 0
        streamId = 0
        loaded = false
        pendingPlay = false
    }
}


/** Adds the user's tap sound to clickable Material components outside the custom Surface. */
@Composable
fun uiInteractionSoundClick(onClick: () -> Unit): () -> Unit {
    val context = LocalContext.current
    val soundsEnabled = LocalUiInteractionSoundsEnabled.current
    return {
        if (soundsEnabled) UiInteractionSoundPlayer.play(context)
        onClick()
    }
}
