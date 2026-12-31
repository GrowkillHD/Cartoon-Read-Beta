package mihon.baselineprofile

import androidx.benchmark.macro.BaselineProfileMode
import androidx.benchmark.macro.CompilationMode
import androidx.benchmark.macro.FrameTimingMetric
import androidx.benchmark.macro.StartupMode
import androidx.benchmark.macro.junit4.MacrobenchmarkRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.uiautomator.By
import androidx.test.uiautomator.Until
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Captures frame timing while navigating to and scrolling the More screen.
 *
 * Run on a physical device for representative results:
 * ./gradlew :baseline-profile:connectedBenchmarkReleaseAndroidTest
 */
@RunWith(AndroidJUnit4::class)
class MoreScreenFrameBenchmark {

    @get:Rule
    val rule = MacrobenchmarkRule()

    @Test
    fun scrollMoreScreen() {
        rule.measureRepeated(
            packageName = TARGET_PACKAGE_NAME,
            metrics = listOf(FrameTimingMetric()),
            compilationMode = CompilationMode.Partial(BaselineProfileMode.Require),
            startupMode = StartupMode.WARM,
            iterations = 10,
            setupBlock = {
                pressHome()
            },
            measureBlock = {
                startActivityAndWait()
                device.wait(Until.findObject(By.text("More")), 10_000).click()
                device.waitForIdle()

                repeat(3) {
                    val width = device.displayWidth
                    val height = device.displayHeight
                    device.swipe(width / 2, height * 3 / 4, width / 2, height / 4, 20)
                    device.waitForIdle()
                }
            },
        )
    }
}
