package eu.kanade.tachiyomi.extension.util

import io.kotest.matchers.shouldBe
import mihon.domain.extension.model.ContentWarning
import org.junit.jupiter.api.Test

class ExtensionLoaderTest {

    @Test
    fun `uses the explicit extension library version when present`() {
        ExtensionLoader.resolveLibVersion(metadataLibVersion = 1.6f, versionName = "1.4.12") shouldBe 1.6
    }

    @Test
    fun `derives the extension library version from version name when metadata is absent`() {
        ExtensionLoader.resolveLibVersion(metadataLibVersion = 0.0f, versionName = "1.6.14") shouldBe 1.6
        ExtensionLoader.resolveLibVersion(metadataLibVersion = 0.0f, versionName = "1.4.3") shouldBe 1.4
    }

    @Test
    fun `returns null when neither metadata nor version name contains a valid library version`() {
        ExtensionLoader.resolveLibVersion(metadataLibVersion = 0.0f, versionName = "unknown") shouldBe null
    }

    @Test
    fun `does not silently accept an unverified future library version`() {
        val version = ExtensionLoader.resolveLibVersion(metadataLibVersion = 1.7f, versionName = "1.7.1")

        version shouldBe 1.7
        ExtensionLoader.SUPPORTED_LIB_VERSIONS.contains(version) shouldBe false
    }

    @Test
    fun `prefers the modern content warning metadata when it is present`() {
        ExtensionLoader.resolveContentWarning(
            hasContentWarningMetadata = true,
            contentWarningValue = 0,
            legacyNsfwValue = 1,
        ) shouldBe ContentWarning.SAFE

        ExtensionLoader.resolveContentWarning(
            hasContentWarningMetadata = true,
            contentWarningValue = 1,
            legacyNsfwValue = 0,
        ) shouldBe ContentWarning.MIXED

        ExtensionLoader.resolveContentWarning(
            hasContentWarningMetadata = true,
            contentWarningValue = 2,
            legacyNsfwValue = 0,
        ) shouldBe ContentWarning.NSFW
    }

    @Test
    fun `uses legacy nsfw metadata only when modern metadata is absent`() {
        ExtensionLoader.resolveContentWarning(
            hasContentWarningMetadata = false,
            contentWarningValue = 0,
            legacyNsfwValue = 1,
        ) shouldBe ContentWarning.NSFW

        ExtensionLoader.resolveContentWarning(
            hasContentWarningMetadata = false,
            contentWarningValue = 0,
            legacyNsfwValue = 0,
        ) shouldBe ContentWarning.SAFE
    }

}
