package dev.brahmkshatriya.echo.extension

import dev.brahmkshatriya.echo.common.models.Lyrics
import dev.brahmkshatriya.echo.common.models.Track
import dev.brahmkshatriya.echo.common.settings.Setting
import dev.brahmkshatriya.echo.common.settings.SettingTextInput
import dev.brahmkshatriya.echo.common.settings.Settings

/** AMLL DB via api.amll.dev. The lyrics are Apple-style TTML keyed by an AMLL id. */
internal class AmllSource : LyricsSource {

    private val throttle = Throttle(350)

    override suspend fun search(track: Track, settings: Settings?): List<Lyrics> {
        val query = track.query()
        if (query.title.isBlank()) return emptyList()
        val base = baseUrl(settings)
        val url = base + "/search?musicName=" + Http.encode(track.title) +
            "&artistName=" + Http.encode(query.artist) +
            if (query.album.isNotBlank()) "&albumName=" + Http.encode(query.album) else ""
        throttle.await()
        val body = runCatching { Http.get(url) }.getOrNull() ?: return emptyList()
        val items = runCatching {
            Http.json(body).obj()?.obj("data")?.arr("items").objects()
        }.getOrNull() ?: return emptyList()

        return items.mapNotNull { item ->
            val id = item.long("id") ?: return@mapNotNull null
            val titles = item.arr("musicNames").strings()
            val artists = item.arr("artistNames").strings()
            val title = titles.firstOrNull() ?: return@mapNotNull null
            val artist = artists.firstOrNull().orEmpty()
            val best = titles.maxOf { Match.titleScore(track.title, it) }
            Triple(id, Candidate(title, artist), best)
        }.filter { it.third >= 3 }
            .sortedByDescending { it.third }
            .take(6)
            .map { (id, candidate, _) ->
                Lyrics(
                    id = "amll:$id",
                    title = candidate.title,
                    subtitle = candidate.artist + " • AMLL",
                    lyrics = null,
                    extras = mapOf("id" to id.toString()),
                )
            }
    }

    override suspend fun load(lyrics: Lyrics, settings: Settings?): Lyrics {
        val id = lyrics.extras["id"] ?: throw LyricsException("AMLL candidate is missing its id")
        val base = baseUrl(settings)
        throttle.await()
        val root = Http.json(Http.get("$base/get?id=" + Http.encode(id) + "&format=ttml")).obj()
            ?: throw LyricsException("AMLL returned an empty response")
        val ttml = root.obj("data")?.str("lyrics")
            ?: throw LyricsException("AMLL has no lyrics document for this id")
        val lines = Ttml.parse(ttml)
        if (lines.isEmpty()) throw LyricsException("AMLL TTML could not be parsed")
        return lyrics.copy(lyrics = timed(lines, wordLevel = lines.any { it.words.size > 1 }))
    }

    private fun baseUrl(settings: Settings?): String {
        val override = settings?.getString(KEY_ENDPOINT)?.trim().orEmpty()
        val base = override.ifEmpty { BASE_URL }
        return base.trimEnd('/')
    }

    companion object {
        const val KEY_ENDPOINT = "endpoint"
        private const val BASE_URL = "https://api.amll.dev/v1/lyrics"

        fun settings(): List<Setting> = listOf(
            SettingTextInput(
                title = "API endpoint",
                key = KEY_ENDPOINT,
                summary = "Leave blank for https://api.amll.dev/v1/lyrics",
                defaultValue = "",
            ),
        )
    }
}
