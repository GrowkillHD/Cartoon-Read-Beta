package eu.kanade.tachiyomi.ui.main

import android.content.Intent
import android.os.Bundle
import androidx.core.os.BundleCompat
import eu.kanade.presentation.more.StartupSplashScreen
import eu.kanade.presentation.theme.TachiyomiTheme
import eu.kanade.tachiyomi.ui.base.activity.BaseActivity
import eu.kanade.tachiyomi.util.view.setComposeContent

/**
 * A no-content startup interstitial. MainActivity and its existing biometric delegate are
 * launched only after this activity has displayed its five-second brand animation.
 */
class StartupSplashActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setComposeContent {
            TachiyomiTheme {
                StartupSplashScreen(onFinished = ::openMainActivity)
            }
        }
    }

    private fun openMainActivity() {
        val originalIntent = intent.extras?.let {
            BundleCompat.getParcelable(it, EXTRA_ORIGINAL_INTENT, Intent::class.java)
        }

        val launchIntent = originalIntent?.let { Intent(it) } ?: Intent(this, MainActivity::class.java)
        launchIntent.setClass(this, MainActivity::class.java)
        launchIntent.putExtra(MainActivity.EXTRA_STARTUP_SPLASH_COMPLETE, true)
        // MainActivity finishes the original launcher instance before this activity is shown.
        // Recreate MainActivity as the task root so its isTaskRoot guard does not immediately
        // finish the replacement activity and leave the user at the launcher.
        launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        startActivity(launchIntent)
        finish()
    }

    companion object {
        const val EXTRA_ORIGINAL_INTENT = "eu.kanade.tachiyomi.extra.ORIGINAL_LAUNCH_INTENT"
    }
}
