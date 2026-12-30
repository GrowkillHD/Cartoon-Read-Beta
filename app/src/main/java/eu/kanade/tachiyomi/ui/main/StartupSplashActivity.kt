package eu.kanade.tachiyomi.ui.main

import android.content.Intent
import android.os.Build
import android.os.Bundle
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
        val originalIntent = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(EXTRA_ORIGINAL_INTENT, Intent::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(EXTRA_ORIGINAL_INTENT)
        }

        val launchIntent = originalIntent?.let { Intent(it) } ?: Intent(this, MainActivity::class.java)
        launchIntent.setClass(this, MainActivity::class.java)
        launchIntent.putExtra(MainActivity.EXTRA_STARTUP_SPLASH_COMPLETE, true)
        startActivity(launchIntent)
        finish()
        overridePendingTransition(0, 0)
    }

    companion object {
        const val EXTRA_ORIGINAL_INTENT = "eu.kanade.tachiyomi.extra.ORIGINAL_LAUNCH_INTENT"
    }
}
