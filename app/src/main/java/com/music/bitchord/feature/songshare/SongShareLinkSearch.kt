package com.music.bitchord.feature.songshare

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import com.music.bitchord.data.Http
import com.music.bitchord.data.innertube.Innertube
import com.music.bitchord.data.innertube.InnertubeParser
import com.music.bitchord.data.model.ROW_ART_PX
import com.music.bitchord.data.model.SearchFilter
import com.music.bitchord.data.model.SearchResult
import com.music.bitchord.data.model.Song
import com.music.bitchord.data.model.artworkAt
import com.music.bitchord.data.settings.AppSettings
import com.music.bitchord.data.sources.TrackMatcher
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.Request
import java.io.IOException

object SongShareLinkSearch {

    private val YT_VIDEO_ID_REGEX = Regex("^[A-Za-z0-9_-]{11}$")
    private const val MAX_CANDIDATES = 8

    fun initialCandidateFor(song: Song): SongShareLinkCandidate? {
        val isStreamed = song.localUri.isNullOrBlank() && song.localPath.isNullOrBlank()
        if (!isStreamed || !YT_VIDEO_ID_REGEX.matches(song.videoId)) return null
        return SongShareLinkCandidate(
            videoId = song.videoId,
            title = song.title,
            artist = song.artist,
            durationText = song.durationText,
            thumbnailUrl = song.thumbnailUrl.artworkAt(ROW_ART_PX) ?: song.thumbnailUrl,
            isRecommended = true,
        )
    }

    fun defaultQueryFor(song: Song): String {
        val target = TrackMatcher.targetOf(song)
        return TrackMatcher.queries(target).firstOrNull()?.takeIf { it.isNotBlank() }
            ?: listOf(song.title, song.artist)
                .map(String::trim)
                .filter(String::isNotBlank)
                .joinToString(" ")
    }

    suspend fun searchCandidates(song: Song, query: String): Result<List<SongShareLinkCandidate>> =
        withContext(Dispatchers.IO) {
            if (AppSettings.offlineMode.value) {
                return@withContext Result.failure(IOException("Offline mode is enabled"))
            }
            val cleanQuery = query.trim()
            if (cleanQuery.isBlank()) {
                return@withContext Result.success(emptyList())
            }
            try {
                val songsOnlyRaw = Innertube.searchForShare(cleanQuery, SearchFilter.SONGS.params)
                val songsOnly = extractTrackSongs(
                    InnertubeParser.parseSearchPage(songsOnlyRaw, includeVideos = false).rows,
                )
                val rawTracks = if (songsOnly.isNotEmpty()) {
                    songsOnly
                } else {
                    val allRaw = Innertube.searchForShare(cleanQuery, SearchFilter.ALL.params)
                    extractTrackSongs(
                        InnertubeParser.parseSearchPage(allRaw, includeVideos = true).rows,
                    )
                }

                val deduped = rawTracks
                    .filter { it.videoId.isNotBlank() }
                    .distinctBy { it.videoId }

                if (deduped.isEmpty()) {
                    return@withContext Result.success(emptyList())
                }

                val rankedMatches = TrackMatcher.ranked(deduped, TrackMatcher.targetOf(song))
                val bestId = rankedMatches.firstOrNull()?.videoId
                val ordered = (rankedMatches + deduped).distinctBy { it.videoId }.take(MAX_CANDIDATES)

                Result.success(
                    ordered.map { item ->
                        SongShareLinkCandidate(
                            videoId = item.videoId,
                            title = item.title,
                            artist = item.artist,
                            durationText = item.durationText,
                            thumbnailUrl = item.thumbnailUrl.artworkAt(ROW_ART_PX) ?: item.thumbnailUrl,
                            isRecommended = item.videoId == bestId,
                        )
                    },
                )
            } catch (ce: CancellationException) {
                throw ce
            } catch (t: Throwable) {
                Result.failure(t)
            }
        }

    suspend fun fetchCandidateThumbnail(url: String?): Bitmap? = withContext(Dispatchers.IO) {
        if (url.isNullOrBlank() || AppSettings.offlineMode.value) return@withContext null
        runCatching {
            val request = Request.Builder()
                .url(url)
                .header(Http.HEADER_EXPLICIT_YTM_SEARCH, "1")
                .build()
            Http.client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) return@use null
                val bytes = response.body?.bytes() ?: return@use null
                BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
            }
        }.getOrNull()
    }

    private fun extractTrackSongs(rows: List<SearchResult>): List<Song> =
        rows.mapNotNull { row ->
            when (row) {
                is SearchResult.TopTrack -> row.song
                is SearchResult.Track -> row.song
                is SearchResult.Browse -> null
            }
        }
}
