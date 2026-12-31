package tachiyomi.presentation.core.components.material

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import tachiyomi.presentation.core.R
import kotlin.random.Random

/** Enables short acknowledgement sounds for clickable Material surfaces. */
val LocalUiInteractionSoundsEnabled = androidx.compose.runtime.compositionLocalOf { false }

/** Process-scoped UI tap sounds. One stream is reused and the sample varies between taps. */
object UiInteractionSoundPlayer {
    @Volatile private var pool: SoundPool? = null

    private val soundIds = IntArray(3)
    private val loadedSoundIds = mutableSetOf<Int>()

    private var previousSoundId: Int = 0
    private var streamId: Int = 0
    private var pendingPlay = false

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
                if (pool !== callbackPool) return@synchronized
                if (status == 0) loadedSoundIds.add(sampleId)
                if (pendingPlay && loadedSoundIds.isNotEmpty()) {
                    pendingPlay = false
                    playRandomLoaded(callbackPool)
                }
            }
        }
        soundIds[0] = soundPool.load(context.applicationContext, R.raw.ui_tap, 1)
        soundIds[1] = soundPool.load(context.applicationContext, R.raw.ui_tap_2, 1)
        soundIds[2] = soundPool.load(context.applicationContext, R.raw.ui_tap_3, 1)
    }

    fun preload(context: Context) {
        ensureLoaded(context)
    }

    @Synchronized
    fun play(context: Context) {
        ensureLoaded(context)
        val soundPool = pool ?: return
        if (availableSoundIds().isEmpty()) {
            // Keep the first tap instead of silently dropping it while the sound samples load.
            pendingPlay = true
            return
        }
        playRandomLoaded(soundPool)
    }

    private fun availableSoundIds(): List<Int> =
        soundIds.filter { it != 0 && it in loadedSoundIds }

    private fun playRandomLoaded(soundPool: SoundPool) {
        val available = availableSoundIds()
        if (available.isEmpty()) {
            pendingPlay = true
            return
        }
        val candidates = if (available.size > 1) {
            available.filterNot { it == previousSoundId }
        } else {
            available
        }
        val sampleId = candidates[Random.nextInt(candidates.size)]
        if (streamId != 0) soundPool.stop(streamId)
        streamId = soundPool.play(sampleId, 0.55f, 0.55f, 1, 0, 1f)
        previousSoundId = sampleId
    }

    @Synchronized
    fun release() {
        pool?.release()
        pool = null
        soundIds.fill(0)
        loadedSoundIds.clear()
        previousSoundId = 0
        streamId = 0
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

/** Adds the same acknowledgement sound to callbacks that carry a value. */
@Composable
fun <T> uiInteractionSoundChange(onChange: (T) -> Unit): (T) -> Unit {
    val context = LocalContext.current
    val soundsEnabled = LocalUiInteractionSoundsEnabled.current
    return { value ->
        if (soundsEnabled) UiInteractionSoundPlayer.play(context)
        onChange(value)
    }
}
