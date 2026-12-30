package tachiyomi.presentation.core.sound

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import androidx.compose.runtime.staticCompositionLocalOf
import tachiyomi.presentation.core.R

val LocalUiInteractionSoundEnabled = staticCompositionLocalOf { true }

/** Process-scoped short UI tap sound. The sample is loaded once and kept within a small stream pool. */
object UiInteractionSoundPlayer {
    @Volatile private var soundPool: SoundPool? = null
    @Volatile private var soundId: Int = 0
    @Volatile private var loaded = false

    @Synchronized
    private fun ensureLoaded(context: Context) {
        if (soundPool != null) return
        val attributes = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()
        val pool = SoundPool.Builder()
            .setAudioAttributes(attributes)
            .setMaxStreams(2)
            .build()
        soundPool = pool
        pool.setOnLoadCompleteListener { _, sampleId, status ->
            if (sampleId == soundId && status == 0) loaded = true
        }
        soundId = pool.load(context.applicationContext, R.raw.ui_tap, 1)
    }

    fun play(context: Context) {
        ensureLoaded(context)
        if (loaded) soundPool?.play(soundId, 0.38f, 0.38f, 1, 0, 1f)
    }
}
