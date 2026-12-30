package eu.kanade.domain.manga.interactor

import dev.zacsweers.metro.Inject
import eu.kanade.domain.ui.UiPreferences
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn
import tachiyomi.domain.library.service.LibraryPreferences
import tachiyomi.domain.manga.interactor.GetMangaByUrlAndSourceId

/** Ids of the series whose covers get a gold border, empty while the setting is off. */
@Inject
class GetGoldBorderMangaIds(
    private val uiPreferences: UiPreferences,
    private val libraryPreferences: LibraryPreferences,
    private val getMangaByUrlAndSourceId: GetMangaByUrlAndSourceId,
) {
    fun subscribe(): Flow<Set<Long>> = combine(
        uiPreferences.goldFavoriteBorder.changes(),
        libraryPreferences.goldFavorites.changes(),
    ) { isEnabled, favoriteKeys ->
        if (!isEnabled) return@combine emptySet<Long>()
        favoriteKeys.mapNotNullTo(mutableSetOf()) { key ->
            val sourceId = key.substringBefore(':').toLong()
            val url = key.substringAfter(':')
            getMangaByUrlAndSourceId.await(url, sourceId)?.id
        }
    }
        .flowOn(Dispatchers.IO)
}
