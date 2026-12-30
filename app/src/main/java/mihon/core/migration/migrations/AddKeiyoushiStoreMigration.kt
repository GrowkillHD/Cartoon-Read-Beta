package mihon.core.migration.migrations

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoSet
import dev.zacsweers.metro.Inject
import eu.kanade.domain.source.service.SourcePreferences
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import mihon.core.migration.Migration
import mihon.core.migration.MigrationContext
import mihon.domain.extension.model.ExtensionStore
import mihon.domain.extension.repository.ExtensionStoreRepository

// Stored from fixed values rather than fetched, so it is there even when the first launch is offline.
private val keiyoushiStore = ExtensionStore(
    indexUrl = "https://github.com/keiyoushi/extensions/raw/repo/index.pb",
    name = "Keiyoushi",
    badgeLabel = "KEI",
    signingKey = "9add655a78e96c4ec7a53ef89dccb557cb5d767489fac5e785d671a5a75d4da2",
    contact = ExtensionStore.Contact(
        website = "https://keiyoushi.github.io",
        discord = "https://discord.gg/3FbCpdKbdY",
    ),
    isLegacy = false,
    extensionListUrl = null,
    iconUrl = "https://keiyoushi.github.io/android-chrome-192x192.png",
)

@Inject
@ContributesIntoSet(AppScope::class)
class AddKeiyoushiStoreMigration(
    private val sourcePreferences: SourcePreferences,
    private val repository: ExtensionStoreRepository,
) : Migration {
    override val version: Float = Migration.ALWAYS

    override suspend fun invoke(migrationContext: MigrationContext): Boolean = withContext(Dispatchers.IO) {
        // Only once, so someone who removes the repository doesn't get it back.
        val addedKeiyoushiStore = sourcePreferences.addedKeiyoushiStore
        if (addedKeiyoushiStore.get()) return@withContext true

        val userAddedIt = repository.getAll().any { it.signingKey == keiyoushiStore.signingKey }
        if (!userAddedIt) repository.upsert(keiyoushiStore)
        addedKeiyoushiStore.set(true)
        return@withContext true
    }
}
