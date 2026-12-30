package tachiyomi.presentation.core.components.material

import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Handler
import android.os.Looper
import androidx.compose.runtime.compositionLocalOf

/** Enables short acknowledgement sounds for clickable Material surfaces. */
val LocalUiInteractionSoundsEnabled = compositionLocalOf { false }

/**
 * Plays a soft, short system acknowledgement tone. Any previous generator is stopped before
 * playback and each generator is released after the tone, preventing overlap and resource leaks.
 */
object UiInteractionSoundPlayer {
    private val handler = Handler(Looper.getMainLooper())

    @Volatile
    private var currentTone: ToneGenerator? = null

    @Synchronized
    fun play() {
        currentTone?.let {
            it.stopTone()
            it.release()
        }

        val tone = ToneGenerator(AudioManager.STREAM_SYSTEM, 22)
        currentTone = tone
        tone.startTone(ToneGenerator.TONE_PROP_ACK, 65)
        handler.postDelayed(
            {
                synchronized(this) {
                    if (currentTone === tone) {
                        tone.stopTone()
                        tone.release()
                        currentTone = null
                    }
                }
            },
            180L,
        )
    }
}
