package tachiyomi.presentation.core.components.material

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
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
        soundPool.setOnLoadCompleteListener { _, sampleId, status ->
            if (sampleId == soundId) loaded = status == 0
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
        if (!loaded) return
        if (streamId != 0) soundPool.stop(streamId)
        streamId = soundPool.play(soundId, 0.38f, 0.38f, 1, 0, 1f)
    }

    @Synchronized
    fun release() {
        pool?.release()
        pool = null
        soundId = 0
        streamId = 0
        loaded = false
    }
}
