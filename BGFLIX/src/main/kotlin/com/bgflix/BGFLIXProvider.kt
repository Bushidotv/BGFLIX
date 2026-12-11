package com.bgflix

import android.net.Uri
import com.lagradost.cloudstream3.*
import com.lagradost.cloudstream3.utils.*
import org.jsoup.Jsoup
import org.jsoup.nodes.Element
import java.net.URLEncoder
import org.json.JSONObject
import org.json.JSONArray
import android.util.Base64
import java.net.URI
import java.util.concurrent.ConcurrentHashMap
import kotlin.random.Random
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody.Companion.toRequestBody

class BGFLIXProvider : MainAPI() {
    override var mainUrl = "https://v3-cinemeta.strem.io"
    private val seirsandukUrl = "https://www.seirsanduk.online"
    override var name = "BGFLIX"
    override val supportedTypes = setOf(TvType.Live, TvType.Movie, TvType.TvSeries)
    override var lang = "bg"
    override val hasMainPage = true
    override val hasQuickSearch = true

    override val mainPage = mainPageOf(
        "live_all" to "\u0412\u0441\u0438\u0447\u043a\u0438 \u043d\u0430 \u0436\u0438\u0432\u043e",
        "live_sports" to "\u041d\u0430 \u0436\u0438\u0432\u043e: \u0421\u043f\u043e\u0440\u0442",
        "live_movies" to "\u041d\u0430 \u0436\u0438\u0432\u043e: \u0424\u0438\u043b\u043c\u0438 & \u0421\u0435\u0440\u0438\u0430\u043b\u0438",
        "live_kids" to "\u041d\u0430 \u0436\u0438\u0432\u043e: \u0414\u0435\u0442\u0441\u043a\u0438 \u043a\u0430\u043d\u0430\u043b\u0438",
        "live_music" to "\u041d\u0430 \u0436\u0438\u0432\u043e: \u041c\u0443\u0437\u0438\u043a\u0430",
        "live_docs" to "\u041d\u0430 \u0436\u0438\u0432\u043e: \u0414\u043e\u043a\u0443\u043c\u0435\u043d\u0442\u0430\u043b\u043d\u0438",
        "stream_nfx_movie" to "\ud83d\udd34 Netflix: \u041f\u043e\u043f\u0443\u043b\u044f\u0440\u043d\u0438 & \u041d\u043e\u0432\u0438 \u0424\u0438\u043b\u043c\u0438",
        "stream_nfx_series" to "\ud83d\udd34 Netflix: \u041f\u043e\u043f\u0443\u043b\u044f\u0440\u043d\u0438 & \u041d\u043e\u0432\u0438 \u0421\u0435\u0440\u0438\u0430\u043b\u0438",
        "stream_amp_movie" to "\ud83d\udd35 Prime Video: \u041f\u043e\u043f\u0443\u043b\u044f\u0440\u043d\u0438 & \u041d\u043e\u0432\u0438 \u0424\u0438\u043b\u043c\u0438",
        "stream_amp_series" to "\ud83d\udd35 Prime Video: \u041f\u043e\u043f\u0443\u043b\u044f\u0440\u043d\u0438 & \u041d\u043e\u0432\u0438 \u0421\u0435\u0440\u0438\u0430\u043b\u0438",
        "stream_dnp_movie" to "\ud83c\udff0 Disney+: \u041f\u043e\u043f\u0443\u043b\u044f\u0440\u043d\u0438 & \u041d\u043e\u0432\u0438 \u0424\u0438\u043b\u043c\u0438",
        "stream_dnp_series" to "\ud83c\udff0 Disney+: \u041f\u043e\u043f\u0443\u043b\u044f\u0440\u043d\u0438 & \u041d\u043e\u0432\u0438 \u0421\u0435\u0440\u0438\u0430\u043b\u0438",
        "stream_hbm_movie" to "\ud83d\udfe3 HBO Max: \u041f\u043e\u043f\u0443\u043b\u044f\u0440\u043d\u0438 & \u041d\u043e\u0432\u0438 \u0424\u0438\u043b\u043c\u0438",
        "stream_hbm_series" to "\ud83d\udfe3 HBO Max: \u041f\u043e\u043f\u0443\u043b\u044f\u0440\u043d\u0438 & \u041d\u043e\u0432\u0438 \u0421\u0435\u0440\u0438\u0430\u043b\u0438",
        "stream_atp_series" to "\ud83c\udf4f Apple TV+: \u0418\u0437\u0431\u0440\u0430\u043d\u0438 \u0421\u0435\u0440\u0438\u0430\u043b\u0438 & \u0424\u0438\u043b\u043c\u0438",
        "curated_docs" to "\ud83c\udf0d \u0414\u043e\u043a\u0443\u043c\u0435\u043d\u0442\u0430\u043b\u043d\u0438",
        "cinemeta_movie_top" to "\u0422\u043e\u043f \u041f\u043e\u043f\u0443\u043b\u044f\u0440\u043d\u0438 \u0424\u0438\u043b\u043c\u0438 (HD)",
        "cinemeta_movie_Action" to "\u0422\u043e\u043f \u0410\u043a\u0448\u044a\u043d (HD)",
        "cinemeta_movie_Comedy" to "\u0422\u043e\u043f \u041a\u043e\u043c\u0435\u0434\u0438\u044f (HD)",
        "cinemeta_movie_Horror" to "\u0422\u043e\u043f \u0423\u0436\u0430\u0441\u0438 (HD)",
        "cinemeta_movie_Thriller" to "\u0422\u043e\u043f \u0422\u0440\u0438\u043b\u044a\u0440\u0438 (HD)",
        "cinemeta_movie_Sci-Fi" to "\u0422\u043e\u043f \u041d\u0430\u0443\u0447\u043d\u0430\u0424\u0430\u043d (HD)",
        "cinemeta_movie_Drama" to "\u0422\u043e\u043f \u0414\u0440\u0430\u043c\u0430 (HD)",
        "cinemeta_movie_Animation" to "\u0422\u043e\u043f \u0410\u043d\u0438\u043c\u0430\u0446\u0438\u044f (HD)",
        "cinemeta_series_top" to "\u0422\u043e\u043f \u041f\u043e\u043f\u0443\u043b\u044f\u0440\u043d\u0438 \u0421\u0435\u0440\u0438\u0430\u043b\u0438 (HD)",
        "cinemeta_series_Drama" to "\u0422\u043e\u043f \u0421\u0435\u0440\u0438\u0430\u043b\u0438: \u0414\u0440\u0430\u043c\u0430 (HD)",
        "cinemeta_series_Comedy" to "\u0422\u043e\u043f \u0421\u0435\u0440\u0438\u0430\u043b\u0438: \u041a\u043e\u043c\u0435\u0434\u0438\u044f (HD)"
    )

    private val defaultPoster = "https://raw.githubusercontent.com/Bushidotv/BGFLIX/master/icon.png"
    private data class DocItem(val type: String, val imdbId: String, val name: String, val year: Int, val rating: String)
    private val curatedDocsList = listOf(
        DocItem("series", "tt5491994", "Planet Earth II", 2016, "9.4"),
        DocItem("series", "tt6769208", "Blue Planet II", 2017, "9.3"),
        DocItem("series", "tt9253866", "Our Planet", 2019, "9.2"),
        DocItem("series", "tt2395695", "Cosmos: A Spacetime Odyssey", 2014, "9.2"),
        DocItem("series", "tt0071075", "The World at War", 1973, "9.2"),
        DocItem("series", "tt9805674", "Planet Earth III", 2023, "9.1"),
        DocItem("series", "tt8420184", "The Last Dance", 2020, "9.0"),
        DocItem("series", "tt10541088", "Clarkson's Farm", 2021, "9.0"),
        DocItem("movie", "tt11989890", "David Attenborough: A Life on Our Planet", 2020, "8.9"),
        DocItem("movie", "tt24082438", "20 Days in Mariupol", 2023, "8.6"),
        DocItem("movie", "tt36150957", "Don't Look Back in Anger", 2026, "8.6"),
        DocItem("movie", "tt1152758", "Dear Zachary: A Letter to a Son About His Father", 2015, "8.5"),
        DocItem("movie", "tt0103767", "Baraka", 1993, "8.5"),
        DocItem("series", "tt10802170", "The Rehearsal", 2022, "8.5"),
        DocItem("movie", "tt9617456", "For Sama", 2019, "8.5"),
        DocItem("movie", "tt1424432", "Senna", 2011, "8.4"),
        DocItem("series", "tt10324164", "Prehistoric Planet", 2022, "8.4"),
        DocItem("movie", "tt0770802", "Samsara", 2012, "8.4"),
        DocItem("movie", "tt3674140", "The Salt of the Earth", 2014, "8.4"),
        DocItem("movie", "tt1313104", "The Cove", 2009, "8.4"),
        DocItem("series", "tt14674086", "Welcome to Wrexham", 2022, "8.3"),
        DocItem("movie", "tt0110057", "Hoop Dreams", 1994, "8.3"),
        DocItem("series", "tt0383126", "MythBusters", 2003, "8.3"),
        DocItem("movie", "tt9098872", "The Rescue", 2021, "8.3"),
        DocItem("movie", "tt1645089", "Inside Job", 2010, "8.2"),
        DocItem("movie", "tt2125608", "Searching for Sugar Man", 2012, "8.2"),
        DocItem("movie", "tt2375605", "The Act of Killing", 2012, "8.2"),
        DocItem("movie", "tt30953759", "No Other Land", 2025, "8.2"),
        DocItem("movie", "tt7905466", "They Shall Not Grow Old", 2019, "8.2"),
        DocItem("movie", "tt0085809", "Koyaanisqatsi", 1983, "8.2"),
        DocItem("movie", "tt0100332", "Paris Is Burning", 1990, "8.2"),
        DocItem("movie", "tt5895028", "13th", 2016, "8.2"),
        DocItem("movie", "tt12888462", "My Octopus Teacher", 2020, "8.1"),
        DocItem("movie", "tt7775622", "Free Solo", 2018, "8.1"),
        DocItem("movie", "tt2545118", "Blackfish", 2013, "8.1"),
        DocItem("movie", "tt8760684", "Apollo 11", 2019, "8.1"),
        DocItem("movie", "tt14152756", "Seaspiracy", 2021, "8.1"),
        DocItem("series", "tt14524712", "Beckham", 2023, "8.1"),
        DocItem("movie", "tt4044364", "Citizenfour", 2014, "8.0"),
        DocItem("movie", "tt1185616", "Waltz with Bashir", 2008, "8.0"),
        DocItem("series", "tt11714334", "Limitless", 2022, "8.0"),
        DocItem("movie", "tt0923752", "The King of Kong: A Fistful of Quarters", 2008, "8.0"),
        DocItem("movie", "tt0109508", "Crumb", 1995, "8.0"),
        DocItem("movie", "tt0310793", "Bowling for Columbine", 2002, "7.9"),
        DocItem("movie", "tt1587707", "Exit Through the Gift Shop", 2010, "7.9"),
        DocItem("movie", "tt45368240", "You Can See Everything", 2026, "7.9"),
        DocItem("movie", "tt0096257", "The Thin Blue Line", 1988, "7.9"),
        DocItem("movie", "tt6333060", "Icarus", 2017, "7.9"),
        DocItem("movie", "tt5804038", "I Am Not Your Negro", 2017, "7.9"),
        DocItem("movie", "tt8430054", "Flee", 2021, "7.9"),
        DocItem("movie", "tt0379557", "Touching the Void", 2004, "7.9"),
        DocItem("movie", "tt2870648", "Amy", 2015, "7.8"),
        DocItem("movie", "tt0427312", "Grizzly Man", 2005, "7.8"),
        DocItem("movie", "tt1286537", "Food, Inc.", 2009, "7.8"),
        DocItem("movie", "tt7455754", "The Game Changers", 2018, "7.8"),
        DocItem("movie", "tt1772925", "Jiro Dreams of Sushi", 2012, "7.8"),
        DocItem("movie", "tt1155592", "Man on Wire", 2008, "7.7"),
        DocItem("movie", "tt1093824", "Encounters at the End of the World", 2007, "7.7"),
        DocItem("movie", "tt14079374", "14 Peaks: Nothing Is Impossible", 2021, "7.7"),
        DocItem("movie", "tt11464826", "The Social Dilemma", 2020, "7.6"),
        DocItem("movie", "tt7689964", "RBG", 2018, "7.6"),
        DocItem("movie", "tt0342172", "Capturing the Friedmans", 2003, "7.6"),
        DocItem("movie", "tt0361596", "Fahrenheit 9/11", 2004, "7.5"),
        DocItem("movie", "tt0098213", "Roger & Me", 1989, "7.5"),
        DocItem("movie", "tt0428803", "March of the Penguins", 2005, "7.5"),
        DocItem("movie", "tt9351980", "American Factory", 2019, "7.4"),
        DocItem("movie", "tt0486358", "Jesus Camp", 2006, "7.4"),
        DocItem("movie", "tt1559549", "Restrepo", 2010, "7.4"),
        DocItem("movie", "tt1664894", "Cave of Forgotten Dreams", 2026, "7.4"),
        DocItem("movie", "tt1966604", "The Imposter", 2012, "7.4"),
        DocItem("series", "tt22807484", "Ancient Apocalypse", 2022, "7.3"),
        DocItem("movie", "tt18555320", "Return to Space", 2022, "7.3"),
        DocItem("movie", "tt4126304", "Cartel Land", 2015, "7.3"),
        DocItem("movie", "tt0390521", "Super Size Me", 2004, "7.2"),
        DocItem("movie", "tt5541848", "What the Health", 2017, "7.2"),
        DocItem("movie", "tt1584016", "Catfish", 2010, "7.1"),
        DocItem("movie", "tt39150120", "The AI Doc: Or How I Became an Apocaloptimist", 2026, "6.8")
    )

    // Cross-category deduplication + automatic daily rotation (resets every 24h UTC)
    private val seenHomeOwners = ConcurrentHashMap<String, String>()
    @Volatile private var lastDedupDay: Long = -1L

    private fun ensureFreshDaySeed(): Long {
        val today = System.currentTimeMillis() / 86_400_000L
        if (lastDedupDay != today) {
            synchronized(seenHomeOwners) {
                if (lastDedupDay != today) {
                    seenHomeOwners.clear()
                    // Pre-reserve all verified documentaries so other rows never steal them from Документални
                    for (doc in curatedDocsList) {
                        seenHomeOwners[doc.imdbId] = "curated_docs"
                    }
                    lastDedupDay = today
                }
            }
        }
        return today
    }

    private fun dailyRandom(categoryKey: String): Random {
        val today = ensureFreshDaySeed()
        return Random(today * 1_000_003L + categoryKey.hashCode().toLong())
    }

    private fun claimHomeItem(imdbId: String, categoryKey: String): Boolean {
        if (imdbId.isBlank()) return false
        ensureFreshDaySeed()
        val owner = seenHomeOwners.putIfAbsent(imdbId, categoryKey)
        return owner == null || owner == categoryKey
    }
    private val rawLogoBase = "https://raw.githubusercontent.com/Bushidotv/BGFLIX/master/logos_hd"
    private val streamingAddonBase = "https://7a82163c306e-stremio-netflix-catalog-addon.baby-beamup.club"

    private val commonHeaders = mapOf(
        "User-Agent" to "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"
    )

    private val liveHeaders = mapOf(
        "User-Agent" to "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36",
        "Referer"    to "$seirsandukUrl/",
        "Origin"     to seirsandukUrl,
        "Accept"     to "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,*/*;q=0.8"
    )

    private val musicChannelKeywords = listOf(
        "balkanika", "bg music", "city tv", "code fashion", "dstv", "fen tv",
        "folklor", "music", "planeta", "rodina", "the voice", "tiankov"
    )

    private val docChannelKeywords = listOf(
        "nat geo", "discovery", "viasat", "history", "animal", "science",
        "travel", "docu", "id xtra", "tlc", "24 kitchen", "food network"
    )

    /**
     * Maps channel names to custom high-definition crystal clear logos.
     */
    private fun getHighResLogo(title: String, defaultImg: String): String {
        val lower = title.lowercase()
        val logoFile = when {
            lower.contains("bnt 1") -> "bnt1.png"
            lower.contains("bnt 2") -> "bnt2.png"
            lower.contains("bnt 3") -> "bnt3.png"
            lower.contains("bnt 4") -> "bnt4.png"
            lower.contains("btv action") -> "btv_action.png"
            lower.contains("btv cinema") -> "btv_cinema.png"
            lower.contains("btv comedy") -> "btv_comedy.png"
            lower.contains("btv story") -> "btv_story.png"
            lower.contains("btv") -> "btvhd.png"
            lower.contains("nova news") -> "nova_news.png"
            lower.contains("nova sport") -> "nova_sport.png"
            lower.contains("kino nova") -> "kino_nova.png"
            lower.contains("nova") -> "nova.png"
            lower.contains("diema sport 3") -> "diema_sport_3.png"
            lower.contains("diema sport 2") -> "diema_sport_2.png"
            lower.contains("diema sport") -> "diema_sport.png"
            lower.contains("diema family") -> "diema_family.png"
            lower.contains("diema") -> "diema.png"
            lower.contains("max sport 1") -> "MAX_SPORT1_HD.png"
            lower.contains("max sport 2") -> "MAX_SPORT2_HD.png"
            lower.contains("max sport 3") -> "MAX_SPORT3_HD.png"
            lower.contains("max sport 4") -> "MAX_SPORT4_HD.png"
            lower.contains("max one") -> "MAX_ONE_HD.png"
            lower.contains("eurosport 1") -> "eurosport1.png"
            lower.contains("eurosport 2") -> "eurosport2.png"
            lower.contains("ring") -> "RING_BG_HD.png"
            lower.contains("star crime") -> "STAR_CRIME_HD.png"
            lower.contains("star life") -> "STAR_LIFE.png"
            lower.contains("star channel") || lower.contains("star") -> "star_channel.png"
            lower.contains("axn black") -> "axn_black.png"
            lower.contains("axn white") -> "axn_white.png"
            lower.contains("axn") -> "axn.png"
            lower.contains("epic drama") -> "EPICDRAMAHD.png"
            lower.contains("nat geo wild") -> "nat_geo_wild.png"
            lower.contains("nat geo") -> "nat_geo.png"
            lower.contains("discovery") -> "discovery.png"
            lower.contains("viasat") -> "viasat_explore.png"
            lower.contains("id xtra") -> "ID_XTRA_HD.png"
            lower.contains("travel channel") -> "travel_channel.png"
            lower.contains("travel tv") -> "TRAVEL_TV.png"
            lower.contains("24 kitchen") || lower.contains("food network") -> "food_network.png"
            lower.contains("tlc") -> "tlc.png"
            lower.contains("code fashion") -> "codefashiontv.png"
            lower.contains("disney") -> "disney_channel.png"
            lower.contains("cartoon") -> "cartoon_network.png"
            lower.contains("nick jr") -> "nick_jr.png"
            lower.contains("nicktoons") -> "nicktoons.png"
            lower.contains("nickelodeon") -> "nickelodeon.png"
            lower.contains("e kids") || lower.contains("ekids") -> "EKIDS.png"
            lower.contains("bloomberg") -> "bloomberg.png"
            lower.contains("euronews") -> "euronews.png"
            lower.contains("bulgaria on air") -> "bulgaria_on_air.png"
            lower.contains("kanal 3") -> "kanal3.png"
            lower.contains("78 tv") || lower.contains("7/8 tv") -> "78tv.png"
            lower.contains("skat") -> "skat.png"
            lower.contains("vtk") -> "vtk.png"
            lower.contains("evrokom") -> "evrokom.png"
            lower.contains("city") -> "citytv.png"
            lower.contains("the voice") -> "THE_VOICE.png"
            lower.contains("planeta") -> "PLANETA_HD.png"
            lower.contains("folklor") || lower.contains("rodina") -> "RODINA_TV.png"
            lower.contains("tiankov") -> "TIANKOV_TV.png"
            lower.contains("dstv") -> "dstv.png"
            else -> null
        }

        return if (logoFile != null) {
            "$rawLogoBase/$logoFile?v=14"
        } else {
            if (defaultImg.isNotEmpty()) fixUrl(defaultImg) else defaultPoster
        }
    }

    // ==========================================
    // 1. MAIN PAGE (LIVE CHANNELS + HD MOVIES + BG AUDIO)
    // ==========================================
    override suspend fun getMainPage(page: Int, request: MainPageRequest): HomePageResponse {
        if (request.data.startsWith("live_")) {
            return getLiveChannelsPage(request)
        } else if (request.data.startsWith("stream_")) {
            return getStreamingPlatformPage(page, request)
        } else if (request.data == "curated_docs") {
            return getCuratedDocumentariesPage(page, request)
        } else if (request.data.startsWith("cinemeta_")) {
            return getCinemetaPage(page, request)
        }

        return newHomePageResponse(HomePageList(request.name, emptyList()), hasNext = false)
    }

    private fun getCuratedDocumentariesPage(page: Int, request: MainPageRequest): HomePageResponse {
        val dailyCurated = curatedDocsList.shuffled(dailyRandom(request.data))
        val pageSize = 25
        val startIndex = if (page <= 1) 0 else (page - 1) * pageSize
        val endIndex = minOf(startIndex + pageSize, dailyCurated.size)

        val items = if (startIndex < dailyCurated.size) {
            dailyCurated.subList(startIndex, endIndex).map { d ->
                val detailUrl = "$mainUrl/meta/${d.type}/${d.imdbId}.json"
                val poster = "https://images.metahub.space/poster/medium/${d.imdbId}/img"
                val displayName = "${d.name} \u2b50${d.rating}"
                if (d.type == "series") {
                    newTvSeriesSearchResponse(displayName, detailUrl, TvType.TvSeries) {
                        this.posterUrl = poster
                        this.year = d.year
                        this.quality = SearchQuality.HD
                    }
                } else {
                    newMovieSearchResponse(displayName, detailUrl, TvType.Movie) {
                        this.posterUrl = poster
                        this.year = d.year
                        this.quality = SearchQuality.HD
                    }
                }
            }
        } else {
            emptyList()
        }

        return newHomePageResponse(
            HomePageList(request.name, items),
            hasNext = endIndex < dailyCurated.size
        )
    }

    private suspend fun getStreamingPlatformPage(page: Int, request: MainPageRequest): HomePageResponse {
        val parts = request.data.removePrefix("stream_").split("_")
        val providerId = parts.getOrElse(0) { "nfx" }
        val type = parts.getOrElse(1) { "movie" }

        val catalogUrl = "$streamingAddonBase/catalog/$type/$providerId.json"
        val items = mutableListOf<SearchResponse>()

        try {
            val response = app.get(catalogUrl, headers = commonHeaders, timeout = 12, cacheTime = 0).text
            val json = JSONObject(response)
            val metas = json.optJSONArray("metas") ?: JSONArray()

            val allValid = mutableListOf<JSONObject>()
            for (i in 0 until metas.length()) {
                val meta = metas.optJSONObject(i) ?: continue
                val imdbId = meta.optString("id", "").ifBlank { meta.optString("imdb_id", "") }.trim()
                val name = meta.optString("name", "").trim()
                val poster = meta.optString("poster", "").trim()
                if (name.isEmpty() || imdbId.isEmpty() || poster.isEmpty()) continue
                allValid.add(meta)
            }

            // Daily deterministic rotation of the platform's ~99 top & new titles
            val rotated = allValid.shuffled(dailyRandom(request.data))

            val pageSize = 25
            val startIndex = if (page <= 1) 0 else (page - 1) * pageSize
            val endIndex = minOf(startIndex + pageSize, rotated.size)

            if (startIndex < rotated.size) {
                for (i in startIndex until endIndex) {
                    val meta = rotated[i]
                    val imdbId = meta.optString("id", "").ifBlank { meta.optString("imdb_id", "") }.trim()
                    if (!claimHomeItem(imdbId, request.data)) continue

                    val name = meta.optString("name", "").trim()
                    val poster = meta.optString("poster", "").trim()
                    val yearStr = (meta.optString("releaseInfo", "").ifBlank { meta.optString("year", "") }).trim()
                    val year = yearStr.take(4).toIntOrNull()
                    val imdbRating = meta.optString("imdbRating", "").trim()

                    val detailUrl = "$mainUrl/meta/$type/$imdbId.json"
                    val displayName = if (imdbRating.isNotBlank() && imdbRating != "None") "$name \u2b50$imdbRating" else name

                    if (type == "series") {
                        items.add(
                            newTvSeriesSearchResponse(displayName, detailUrl, TvType.TvSeries) {
                                this.posterUrl = poster.ifBlank { null }
                                this.year = year
                                this.quality = SearchQuality.HD
                            }
                        )
                    } else {
                        items.add(
                            newMovieSearchResponse(displayName, detailUrl, TvType.Movie) {
                                this.posterUrl = poster.ifBlank { null }
                                this.year = year
                                this.quality = SearchQuality.HD
                            }
                        )
                    }
                }
            }

            return newHomePageResponse(
                HomePageList(request.name, items),
                hasNext = endIndex < rotated.size
            )
        } catch (e: Exception) {
            return newHomePageResponse(
                HomePageList(request.name, emptyList()),
                hasNext = false
            )
        }
    }

    private suspend fun getLiveChannelsPage(request: MainPageRequest): HomePageResponse {
        val channelList = mutableListOf<SearchResponse>()
        val htmlResponse = app.get("$seirsandukUrl/", headers = liveHeaders).text
        val document = Jsoup.parse(htmlResponse)
        val channelElements = document.select("#channels li a")

        channelElements.forEach { element ->
            val title = element.text().trim()
            val href = element.attr("href")
            val img = element.select("img").attr("src")
            val posterUrl = getHighResLogo(title, img)

            if (title.isNotEmpty() && href.isNotEmpty()) {
                val fullUrl = if (href.startsWith("http")) href else "$seirsandukUrl/${href.trimStart('/')}"

                val lowerTitle = title.lowercase()
                val isSport = lowerTitle.contains("sport") || lowerTitle.contains("diema") || lowerTitle.contains("euro") || lowerTitle.contains("ring") || lowerTitle.contains("max")
                val isMovie = lowerTitle.contains("kino") || lowerTitle.contains("cinema") || lowerTitle.contains("star") || lowerTitle.contains("drama") || lowerTitle.contains("axn") || lowerTitle.contains("action")
                val isKids = lowerTitle.contains("kid") || lowerTitle.contains("cartoon") || lowerTitle.contains("disney") || lowerTitle.contains("nick")
                val isMusic = musicChannelKeywords.any { lowerTitle.contains(it) }
                val isDoc = docChannelKeywords.any { lowerTitle.contains(it) }

                val matchesCategory = when (request.data) {
                    "live_sports" -> isSport
                    "live_movies" -> isMovie
                    "live_kids"   -> isKids
                    "live_music"  -> isMusic
                    "live_docs"   -> isDoc
                    else          -> true
                }

                if (matchesCategory) {
                    channelList.add(
                        newLiveSearchResponse(
                            name = title,
                            url  = fullUrl,
                            type = TvType.Live
                        ) {
                            this.posterUrl = posterUrl
                        }
                    )
                }
            }
        }
        return newHomePageResponse(
            HomePageList(request.name, channelList, isHorizontalImages = true),
            hasNext = false
        )
    }

    private suspend fun getCinemetaPage(page: Int, request: MainPageRequest): HomePageResponse {
        val parts = request.data.removePrefix("cinemeta_").split("_", limit = 2)
        val type = parts.getOrElse(0) { "movie" }
        val category = parts.getOrElse(1) { "top" }

        fun buildCatalogUrl(skip: Int): String {
            return if (category == "top") {
                if (skip > 0) "$mainUrl/catalog/$type/top/skip=$skip.json"
                else "$mainUrl/catalog/$type/top.json"
            } else {
                if (skip > 0) "$mainUrl/catalog/$type/top/genre=$category&skip=$skip.json"
                else "$mainUrl/catalog/$type/top/genre=$category.json"
            }
        }

        val urlsToFetch = if (page <= 1) {
            val base = mutableListOf(buildCatalogUrl(0), buildCatalogUrl(50))
            // Blend latest released 2026 & 2025 movies into Top Movies so brand-new releases appear immediately
            if (type == "movie" && category == "top") {
                base.add("$mainUrl/catalog/movie/year/genre=2026.json")
                base.add("$mainUrl/catalog/movie/year/genre=2025.json")
            }
            base
        } else {
            listOf(buildCatalogUrl(page * 50))
        }

        val rawPool = mutableListOf<JSONObject>()
        val seenInPool = HashSet<String>()

        coroutineScope {
            val batches = urlsToFetch.map { url ->
                async {
                    try {
                        val resp = app.get(url, headers = commonHeaders, timeout = 10, cacheTime = 0).text
                        JSONObject(resp).optJSONArray("metas") ?: JSONArray()
                    } catch (_: Exception) {
                        JSONArray()
                    }
                }
            }.awaitAll()

            for (metas in batches) {
                for (i in 0 until metas.length()) {
                    val meta = metas.optJSONObject(i) ?: continue
                    val imdbId = meta.optString("id", "").trim()
                    val name = meta.optString("name", "").trim()
                    val poster = meta.optString("poster", "").trim()
                    val imdbRating = meta.optString("imdbRating", "").trim()

                    if (name.isEmpty() || imdbId.isEmpty() || poster.isEmpty()) continue
                    // Skip unreleased/unrated future placeholders that have no streams and freeze the top row
                    if (imdbRating.isEmpty() || imdbRating == "None" || imdbRating == "0") continue
                    if (seenInPool.add(imdbId)) {
                        rawPool.add(meta)
                    }
                }
            }
        }

        val orderedPool = if (page <= 1) rawPool.shuffled(dailyRandom(request.data)) else rawPool
        val items = mutableListOf<SearchResponse>()

        for (meta in orderedPool) {
            val imdbId = meta.optString("id", "").trim()
            if (!claimHomeItem(imdbId, request.data)) continue

            val name = meta.optString("name", "").trim()
            val poster = meta.optString("poster", "").trim()
            val yearStr = (meta.optString("releaseInfo", "").ifBlank { meta.optString("year", "") }).trim()
            val year = yearStr.take(4).toIntOrNull()
            val imdbRating = meta.optString("imdbRating", "").trim()

            val detailUrl = "$mainUrl/meta/$type/$imdbId.json"
            val displayName = if (imdbRating.isNotBlank()) "$name \u2b50$imdbRating" else name

            if (type == "series") {
                items.add(
                    newTvSeriesSearchResponse(displayName, detailUrl, TvType.TvSeries) {
                        this.posterUrl = poster
                        this.year = year
                        this.quality = SearchQuality.HD
                    }
                )
            } else {
                items.add(
                    newMovieSearchResponse(displayName, detailUrl, TvType.Movie) {
                        this.posterUrl = poster
                        this.year = year
                        this.quality = SearchQuality.HD
                    }
                )
            }

            if (page <= 1 && items.size >= 30) break
        }

        return newHomePageResponse(
            HomePageList(request.name, items),
            hasNext = rawPool.size >= 30
        )
    }

    // ==========================================
    // 2. SEARCH
    // ==========================================
    private suspend fun isPosterReachable(posterUrl: String): Boolean {
        if (posterUrl.isBlank()) return false
        return try {
            val res = app.head(posterUrl, timeout = 3)
            res.code in 200..299
        } catch (_: Exception) {
            true
        }
    }

    override suspend fun search(query: String): List<SearchResponse> = coroutineScope {
        val cleanQuery = query.trim()
        if (cleanQuery.isEmpty()) return@coroutineScope emptyList()
        val encoded = URLEncoder.encode(cleanQuery, "UTF-8")

        // 1. Search Live TV (parallel)
        val liveDeferred = async {
            val liveList = mutableListOf<SearchResponse>()
            try {
                val liveHtml = app.get("$seirsandukUrl/", headers = liveHeaders).text
                val liveDoc = Jsoup.parse(liveHtml)
                liveDoc.select("#channels li a").forEach { el ->
                    val title = el.text().trim()
                    val href = el.attr("href")
                    val img = el.select("img").attr("src")
                    val posterUrl = getHighResLogo(title, img)

                    if (title.isNotEmpty() && title.contains(cleanQuery, ignoreCase = true)) {
                        val fullUrl = if (href.startsWith("http")) href else "$seirsandukUrl/${href.trimStart('/')}"
                        liveList.add(
                            newLiveSearchResponse(
                                name = title,
                                url  = fullUrl,
                                type = TvType.Live
                            ) {
                                this.posterUrl = posterUrl
                            }
                        )
                    }
                }
            } catch (_: Exception) { }
            liveList
        }

        // 2. Search Cinemeta Movies & filter out 404/posterless dead entries
        val movieDeferred = async {
            val rawMovies = mutableListOf<Pair<String, SearchResponse>>()
            try {
                val searchUrl = "$mainUrl/catalog/movie/top/search=$encoded.json"
                val response = app.get(searchUrl, headers = commonHeaders).text
                val json = JSONObject(response)
                val metas = json.optJSONArray("metas") ?: JSONArray()

                for (i in 0 until metas.length()) {
                    val meta = metas.optJSONObject(i) ?: continue
                    val imdbId = meta.optString("id", "").trim()
                    val name = meta.optString("name", "").trim()
                    val poster = meta.optString("poster", "").trim()
                    val yearStr = meta.optString("releaseInfo", "").trim()
                    val year = yearStr.take(4).toIntOrNull()
                    val imdbRating = meta.optString("imdbRating", "").trim()

                    if (name.isEmpty() || imdbId.isEmpty() || poster.isEmpty()) continue

                    val detailUrl = "$mainUrl/meta/movie/$imdbId.json"
                    val displayName = if (imdbRating.isNotBlank()) "$name \u2b50$imdbRating" else name

                    rawMovies.add(
                        poster to newMovieSearchResponse(displayName, detailUrl, TvType.Movie) {
                            this.posterUrl = poster
                            this.year = year
                            this.quality = SearchQuality.HD
                        }
                    )
                }
            } catch (_: Exception) { }

            rawMovies.map { (poster, item) ->
                async { if (isPosterReachable(poster)) item else null }
            }.awaitAll().filterNotNull()
        }

        // 3. Search Cinemeta Series & filter out 404/posterless dead entries
        val seriesDeferred = async {
            val rawSeries = mutableListOf<Pair<String, SearchResponse>>()
            try {
                val searchUrl = "$mainUrl/catalog/series/top/search=$encoded.json"
                val response = app.get(searchUrl, headers = commonHeaders).text
                val json = JSONObject(response)
                val metas = json.optJSONArray("metas") ?: JSONArray()

                for (i in 0 until metas.length()) {
                    val meta = metas.optJSONObject(i) ?: continue
                    val imdbId = meta.optString("id", "").trim()
                    val name = meta.optString("name", "").trim()
                    val poster = meta.optString("poster", "").trim()
                    val yearStr = meta.optString("releaseInfo", "").trim()
                    val year = yearStr.take(4).toIntOrNull()

                    if (name.isEmpty() || imdbId.isEmpty() || poster.isEmpty()) continue

                    val detailUrl = "$mainUrl/meta/series/$imdbId.json"

                    rawSeries.add(
                        poster to newTvSeriesSearchResponse(name, detailUrl, TvType.TvSeries) {
                            this.posterUrl = poster
                            this.year = year
                            this.quality = SearchQuality.HD
                        }
                    )
                }
            } catch (_: Exception) { }

            rawSeries.map { (poster, item) ->
                async { if (isPosterReachable(poster)) item else null }
            }.awaitAll().filterNotNull()
        }

        val results = mutableListOf<SearchResponse>()
        results.addAll(liveDeferred.await())
        results.addAll(movieDeferred.await())
        results.addAll(seriesDeferred.await())
        results
    }

    // ==========================================
    // 3. LOAD (license check enforced here)
    // ==========================================
    override suspend fun load(url: String): LoadResponse {
        // >>> LICENSE CHECK: verify before loading any content details <<<
        LicenseManager.validateOrThrow()

        return if (url.contains("seirsanduk.online")) {
            loadLiveChannel(url)
        } else {
            loadCinemeta(url)
        }
    }

    private suspend fun loadLiveChannel(url: String): LoadResponse {
        val html = app.get(url, headers = liveHeaders).text
        val doc = Jsoup.parse(html)
        val title = doc.select("div.buttonsLeft h1 a").text().trim().ifEmpty {
            doc.title().trim().ifEmpty { "BGFLIX \u0422\u0412" }
        }
        val poster = getHighResLogo(title, "")
        val description = doc.select("#program .nav").text().trim().ifEmpty {
            "BGFLIX \u0441\u0442\u0440\u0438\u0439\u043c\u0438\u043d\u0433 \u043d\u0430 \u0436\u0438\u0432\u043e."
        }

        return newLiveStreamLoadResponse(
            name    = title,
            url     = url,
            dataUrl = url
        ) {
            this.posterUrl = poster
            this.plot      = description
        }
    }

    private suspend fun loadCinemeta(url: String): LoadResponse {
        val metaUrl = if (url.startsWith("http") && url.contains("/meta/")) {
            url
        } else {
            val imdbMatch = Regex("""tt\d+""").find(url)?.value ?: ""
            val type = if (url.contains("series")) "series" else "movie"
            "$mainUrl/meta/$type/$imdbMatch.json"
        }

        val response = app.get(metaUrl, headers = commonHeaders).text
        val json = JSONObject(response)
        val meta = json.getJSONObject("meta")

        val name = meta.optString("name", "Film")
        val poster = meta.optString("poster", "")
        val background = meta.optString("background", "")
        val description = meta.optString("description", "")
        val yearStr = (meta.optString("year", "").ifBlank { meta.optString("releaseInfo", "") }).trim()
        val year = yearStr.take(4).toIntOrNull()
        val runtime = meta.optString("runtime", "")
        val imdbRating = meta.optString("imdbRating", "")
        val imdbId = meta.optString("id", "").ifBlank { Regex("""tt\d+""").find(metaUrl)?.value ?: "" }
        val type = meta.optString("type", "movie")

        val genres = mutableListOf<String>()
        val genresArr = meta.optJSONArray("genres") ?: meta.optJSONArray("genre")
        if (genresArr != null) {
            for (i in 0 until genresArr.length()) {
                genres.add(genresArr.optString(i))
            }
        }

        val cast = mutableListOf<String>()
        val castArr = meta.optJSONArray("cast")
        if (castArr != null) {
            for (i in 0 until minOf(castArr.length(), 10)) {
                cast.add(castArr.optString(i))
            }
        }

        val director = when (val dirObj = meta.opt("director")) {
            is JSONArray -> (0 until dirObj.length()).map { dirObj.optString(it) }.joinToString(", ")
            is String -> dirObj
            else -> ""
        }

        val tmdbId = meta.optInt("moviedb_id", 0)
        val dataPayload = "$imdbId|$tmdbId|$type|$name|${year ?: 0}"

        val plot = buildString {
            if (imdbRating.isNotBlank()) append("\u2b50 IMDb: $imdbRating\n")
            if (runtime.isNotBlank()) append("\u23f1 $runtime\n")
            if (director.isNotBlank()) append("\ud83c\udfac \u0420\u0435\u0436\u0438\u0441\u044c\u043e\u0440: $director\n")
            if (cast.isNotEmpty()) append("\ud83c\udfad \u0410\u043a\u0442\u044c\u043e\u0440\u0438: ${cast.joinToString(", ")}\n")
            append("\n$description")
        }

        return if (type == "series") {
            val episodes = mutableListOf<Episode>()
            val videos = meta.optJSONArray("videos") ?: JSONArray()

            for (i in 0 until videos.length()) {
                val video = videos.optJSONObject(i) ?: continue
                val season = video.optInt("season", 0)
                val episode = video.optInt("episode", 0)
                val epName = video.optString("name", "Episode $episode")
                val thumbnail = video.optString("thumbnail", "")

                if (season <= 0 || episode <= 0) continue

                val epData = "$imdbId|$tmdbId|series|$season|$episode|$name|${year ?: 0}"

                episodes.add(
                    newEpisode(epData) {
                        this.name = epName
                        this.season = season
                        this.episode = episode
                        this.posterUrl = thumbnail.ifBlank { null }
                    }
                )
            }

            episodes.sortWith(compareBy({ it.season }, { it.episode }))

            newTvSeriesLoadResponse(name, url, TvType.TvSeries, episodes) {
                this.posterUrl = poster
                this.backgroundPosterUrl = background
                this.plot = plot
                this.year = year
                this.tags = genres
            }
        } else {
            newMovieLoadResponse(name, url, TvType.Movie, dataPayload) {
                this.posterUrl = poster
                this.backgroundPosterUrl = background
                this.plot = plot
                this.year = year
                this.tags = genres
            }
        }
    }

    // ==========================================
    // 4. LOAD LINKS (SEEK-SAFE HLS STREAMING + AUTO BG SUBTITLES)
    //    License check enforced here as the primary gate
    // ==========================================

    private suspend fun fetchBulgarianSubtitles(
        imdbId: String,
        season: Int? = null,
        episode: Int? = null,
        subtitleCallback: (SubtitleFile) -> Unit
    ) {
        coroutineScope {
            val homesJob = async {
                try {
                    val url = if (season != null && episode != null) {
                        "https://opensubtitles.stremio.homes/bg/ai-translated=true|from=all|auto-adjustment=true/subtitles/series/$imdbId:$season:$episode.json"
                    } else {
                        "https://opensubtitles.stremio.homes/bg/ai-translated=true|from=all|auto-adjustment=true/subtitles/movie/$imdbId.json"
                    }
                    val resp = app.get(url, timeout = 8).text
                    val arr = JSONObject(resp).optJSONArray("subtitles") ?: return@async
                    for (i in 0 until minOf(arr.length(), 10)) {
                        val item = arr.optJSONObject(i) ?: continue
                        val subUrl = item.optString("url", "")
                        val title = item.optString("title", "Sync")
                        val aiTag = if (item.optBoolean("ai_translated", false)) " [AI-Sync]" else ""
                        if (subUrl.isNotBlank()) {
                            subtitleCallback.invoke(
                                SubtitleFile(
                                    lang = "\u0411\u044a\u043b\u0433\u0430\u0440\u0441\u043a\u0438$aiTag ($title)",
                                    url = subUrl
                                )
                            )
                        }
                    }
                } catch (_: Exception) { }
            }

            val osV3Job = async {
                try {
                    val osUrl = if (season != null && episode != null) {
                        "https://opensubtitles-v3.strem.io/subtitles/series/$imdbId:$season:$episode.json"
                    } else {
                        "https://opensubtitles-v3.strem.io/subtitles/movie/$imdbId.json"
                    }
                    val osResp = app.get(osUrl, timeout = 8).text
                    val osArr = JSONObject(osResp).optJSONArray("subtitles") ?: return@async
                    var osCount = 0
                    for (i in 0 until osArr.length()) {
                        val item = osArr.optJSONObject(i) ?: continue
                        val lang = item.optString("lang", "")
                        if (!lang.equals("bul", ignoreCase = true)) continue
                        val subUrl = item.optString("url", "")
                        val relName = item.optString("movieReleaseName", "")
                            .ifBlank { item.optString("subtitleFileName", "Sync") }
                        if (subUrl.isNotBlank()) {
                            subtitleCallback.invoke(
                                SubtitleFile(
                                    lang = "\u0411\u044a\u043b\u0433\u0430\u0440\u0441\u043a\u0438 (OSv3 - $relName)",
                                    url = subUrl
                                )
                            )
                            osCount++
                            if (osCount >= 8) break
                        }
                    }
                } catch (_: Exception) { }
            }

            val bgAddonJob = async {
                try {
                    val subUrl = if (season != null && episode != null) {
                        "https://bulgarian-subs-addon.onrender.com/subtitles/series/$imdbId:$season:$episode.json"
                    } else {
                        "https://bulgarian-subs-addon.onrender.com/subtitles/movie/$imdbId.json"
                    }
                    val subResp = app.get(subUrl, timeout = 10).text
                    val subArr = JSONObject(subResp).optJSONArray("subtitles") ?: return@async
                    for (i in 0 until subArr.length()) {
                        val item = subArr.optJSONObject(i) ?: continue
                        val rawSubUrl = item.optString("url")
                        val subName = item.optString("name", "\u0411\u044a\u043b\u0433\u0430\u0440\u0441\u043a\u0438")
                        val subId = item.optString("id", "")
                        val srcTag = when {
                            subId.contains("sab", ignoreCase = true) -> "Subs.sab"
                            subId.contains("unacs", ignoreCase = true) -> "Subsunacs"
                            subId.contains("land", ignoreCase = true) -> "SubsLand"
                            else -> "BG"
                        }
                        if (rawSubUrl.isNotBlank()) {
                            subtitleCallback.invoke(
                                SubtitleFile(
                                    lang = "\u0411\u044a\u043b\u0433\u0430\u0440\u0441\u043a\u0438 ($srcTag - $subName)",
                                    url = rawSubUrl
                                )
                            )
                        }
                    }
                } catch (_: Exception) { }
            }

            listOf(homesJob, osV3Job, bgAddonJob).awaitAll()
        }
    }

    override suspend fun loadLinks(
        data: String,
        isCasting: Boolean,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        // >>> LICENSE CHECK: verify before playing any stream <<<
        LicenseManager.validateOrThrow()

        var foundAny = false

        if (data.contains("seirsanduk.online")) {
            foundAny = loadLiveLinks(data, callback)
        } else {
            foundAny = loadHDLinks(data, subtitleCallback, callback)
        }

        return foundAny
    }

    private suspend fun loadLiveLinks(data: String, callback: (ExtractorLink) -> Unit): Boolean {
        var foundAny = false
        val streamHeaders = mapOf(
            "User-Agent" to "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36",
            "Referer"    to "$seirsandukUrl/",
            "Origin"     to seirsandukUrl,
            "Accept"     to "*/*"
        )
        val m3u8Patterns = listOf(
            Regex("""file:\s*['"](https?://[^'"]+\.m3u8[^'"]*)['"]\s*"""),
            Regex("""src:\s*['"](https?://[^'"]+\.m3u8[^'"]*)['"]\s*"""),
            Regex("""source:\s*['"](https?://[^'"]+\.m3u8[^'"]*)['"]\s*"""),
            Regex("""['"](https?://[^'"]*\.m3u8(?:\?[^'"]*)?)['"]\s*""")
        )
        fun extractStream(html: String): String? = m3u8Patterns.asSequence()
            .mapNotNull { it.find(html)?.groupValues?.getOrNull(1) }
            .firstOrNull()

        suspend fun emitLiveStream(streamUrl: String, linkName: String): Boolean {
            val resolvedLinks = try {
                M3u8Helper.generateM3u8(
                    source = name,
                    streamUrl = streamUrl,
                    referer = "$seirsandukUrl/",
                    headers = streamHeaders,
                    name = linkName
                )
            } catch (_: Exception) {
                emptyList()
            }

            if (resolvedLinks.isNotEmpty()) {
                resolvedLinks.forEach(callback)
            } else {
                callback.invoke(
                    newExtractorLink(
                        source = name,
                        name = linkName,
                        url = streamUrl,
                        type = ExtractorLinkType.M3U8
                    ) {
                        this.referer = "$seirsandukUrl/"
                        this.headers = streamHeaders
                    }
                )
            }
            return true
        }

        try {
            val defaultHtml = app.get(data, headers = liveHeaders, cacheTime = 0).text
            val defaultStream = extractStream(defaultHtml)
            if (!defaultStream.isNullOrEmpty()) {
                foundAny = emitLiveStream(
                    defaultStream,
                    "$name - \u041e\u0441\u043d\u043e\u0432\u0435\u043d \u041f\u043e\u0442\u043e\u043a"
                ) || foundAny
            }

            val channelId = Uri.parse(data).getQueryParameter("id")
            if (!channelId.isNullOrEmpty()) {
                val playerEndpoints = listOf(12, 13, 14, 15)
                for ((index, player) in playerEndpoints.withIndex()) {
                    try {
                        val playerUrl = "$seirsandukUrl/?player=$player&id=$channelId&pass="
                        val playerHtml = app.get(playerUrl, headers = liveHeaders, cacheTime = 0).text
                        val playerStream = extractStream(playerHtml)
                        if (!playerStream.isNullOrEmpty() && playerStream != defaultStream) {
                            foundAny = emitLiveStream(
                                playerStream,
                                "$name - \u0420\u0435\u0437\u0435\u0440\u0432\u0435\u043d \u041f\u043e\u0442\u043e\u043a ${index + 1}"
                            ) || foundAny
                        }
                    } catch (_: Exception) { }
                }
            }
        } catch (e: Exception) { }

        return foundAny
    }
    private suspend fun emitHlsVariants(
        serverLabel: String,
        masterUrl: String,
        refererUrl: String,
        streamHeaders: Map<String, String>,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        return try {
            val playlistText = app.get(masterUrl, headers = streamHeaders, timeout = 8).text
            if (!playlistText.contains("#EXTM3U")) {
                callback.invoke(
                    newExtractorLink(
                        source = name,
                        name = "$name - $serverLabel (1080p EN)",
                        url = masterUrl,
                        type = ExtractorLinkType.M3U8
                    ) {
                        this.referer = refererUrl
                        this.headers = streamHeaders
                        this.quality = Qualities.P1080.value
                    }
                )
                return true
            }

            // Separate audio tracks (e.g. Light server with ENGLISH 5.1 DEFAULT=YES):
            // pass master playlist directly so ExoPlayer keeps English audio track and offers quality selection
            if (playlistText.contains("TYPE=AUDIO", ignoreCase = true)) {
                val has4k = playlistText.contains("3840x2160") || playlistText.contains("2160p")
                val has1080 = playlistText.contains("1920x1080") || playlistText.contains("1080p")
                val topQ = when {
                    has4k -> Qualities.P2160.value
                    has1080 -> Qualities.P1080.value
                    else -> Qualities.P720.value
                }
                val qTag = when {
                    has4k -> "4K / 1080p"
                    has1080 -> "1080p Full HD"
                    else -> "720p HD"
                }
                callback.invoke(
                    newExtractorLink(
                        source = name,
                        name = "$name - $serverLabel ($qTag EN)",
                        url = masterUrl,
                        type = ExtractorLinkType.M3U8
                    ) {
                        this.referer = refererUrl
                        this.headers = streamHeaders
                        this.quality = topQ
                    }
                )
                return true
            }

            // Single-bitrate VOD playlist (e.g. Polaris /1080p.m3u8)
            if (!playlistText.contains("#EXT-X-STREAM-INF")) {
                val is1080 = masterUrl.contains("1080")
                callback.invoke(
                    newExtractorLink(
                        source = name,
                        name = "$name - $serverLabel (${if (is1080) "1080p Full HD" else "HD"} EN)",
                        url = masterUrl,
                        type = ExtractorLinkType.M3U8
                    ) {
                        this.referer = refererUrl
                        this.headers = streamHeaders
                        this.quality = if (is1080) Qualities.P1080.value else Qualities.P720.value
                    }
                )
                return true
            }

            // Muxed multi-variant master playlist (e.g. Sirius, Nebula): split every resolution into CloudStream selector!
            val lines = playlistText.lines()
            val masterUri = URI(masterUrl)
            var emitted = false
            for (idx in lines.indices) {
                val line = lines[idx].trim()
                if (!line.startsWith("#EXT-X-STREAM-INF")) continue
                val nextLine = lines.drop(idx + 1).firstOrNull { it.trim().isNotEmpty() && !it.trim().startsWith("#") }?.trim() ?: continue
                val variantUrl = masterUri.resolve(nextLine).toString()

                val resMatch = Regex("""RESOLUTION=\d+x(\d+)""").find(line)?.groupValues?.get(1)?.toIntOrNull()
                val height = resMatch ?: when {
                    line.contains("2160") || nextLine.contains("2160") -> 2160
                    line.contains("1080") || nextLine.contains("1080") -> 1080
                    line.contains("720") || nextLine.contains("720") -> 720
                    line.contains("480") || nextLine.contains("480") -> 480
                    else -> 720
                }
                val (qVal, qStr) = when {
                    height >= 2000 -> Qualities.P2160.value to "4K 2160p"
                    height >= 1000 -> Qualities.P1080.value to "1080p Full HD"
                    height >= 700 -> Qualities.P720.value to "720p HD"
                    height >= 450 -> Qualities.P480.value to "480p"
                    else -> Qualities.P360.value to "360p"
                }

                if (height >= 1000) {
                    callback.invoke(
                        newExtractorLink(
                            source = name,
                            name = "$name - $serverLabel ($qStr EN)",
                            url = variantUrl,
                            type = ExtractorLinkType.M3U8
                        ) {
                            this.referer = refererUrl
                            this.headers = streamHeaders
                            this.quality = qVal
                        }
                    )
                    emitted = true
                }
            }
            if (!emitted) {
                callback.invoke(
                    newExtractorLink(
                        source = name,
                        name = "$name - $serverLabel (720p HD EN)",
                        url = masterUrl,
                        type = ExtractorLinkType.M3U8
                    ) {
                        this.referer = refererUrl
                        this.headers = streamHeaders
                        this.quality = Qualities.P720.value
                    }
                )
                emitted = true
            }
            emitted
        } catch (_: Exception) {
            callback.invoke(
                newExtractorLink(
                    source = name,
                    name = "$name - $serverLabel (1080p EN)",
                    url = masterUrl,
                    type = ExtractorLinkType.M3U8
                ) {
                    this.referer = refererUrl
                    this.headers = streamHeaders
                    this.quality = Qualities.P1080.value
                }
            )
            true
        }
    }

    private suspend fun loadCinejoyLinks(
        title: String,
        type: String,
        year: Int?,
        imdbId: String,
        tmdbId: Int,
        season: Int?,
        episode: Int?,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        val cinejoyBase = "https://cinejoy.pk"
        val cinejoyApi = "https://api.wing.st"
        val encDecApi = "https://enc-dec.app/api"
        val ua = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Safari/537.36"
        val cjHeaders = mapOf(
            "Accept" to "*/*",
            "Origin" to cinejoyBase,
            "Referer" to "$cinejoyBase/",
            "User-Agent" to ua
        )
        val streamHeaders = mapOf(
            "User-Agent" to ua,
            "Referer" to "$cinejoyBase/",
            "Origin" to cinejoyBase
        )

        val apiType = if (type == "series") "series" else "movie"
        val servers = try {
            val srvJson = JSONObject(app.get("$cinejoyApi/servers", headers = cjHeaders, timeout = 6).text)
            val arr = srvJson.optJSONArray("servers") ?: JSONArray()
            val list = mutableListOf<String>()
            for (i in 0 until arr.length()) {
                val obj = arr.optJSONObject(i) ?: continue
                val sname = obj.optString("name", "")
                if (sname.isNotBlank() && obj.optString("status", "ok") == "ok") {
                    list.add(sname)
                }
            }
            list.ifEmpty { listOf("Sirius", "Light", "Polaris", "Nebula") }
        } catch (_: Exception) {
            listOf("Sirius", "Light", "Polaris", "Nebula")
        }

        // Order Sirius & Light & Polaris first for fastest 1080p/4K English playback
        val preferredOrder = listOf("Sirius", "Polaris", "Light", "Nebula")
        val orderedServers = preferredOrder.filter { it in servers } + servers.filter { it !in preferredOrder }
        val encTitle = URLEncoder.encode(title, "UTF-8")

        val results = coroutineScope {
            orderedServers.map { srv ->
                async {
                    try {
                        val targetUrl = buildString {
                            append("$cinejoyApi/?title=$encTitle&type=$apiType")
                            if (year != null && year > 0) append("&year=$year")
                            append("&imdb=$imdbId")
                            if (tmdbId > 0) append("&tmdb=$tmdbId")
                            append("&server=$srv")
                            if (apiType == "series" && season != null && episode != null) {
                                append("&season=$season&episode=$episode")
                            }
                        }

                        val encResText = app.get(
                            "$encDecApi/enc-cinejoy?url=${URLEncoder.encode(targetUrl, "UTF-8")}",
                            timeout = 8
                        ).text
                        val encJson = JSONObject(encResText)
                        if (encJson.optInt("status", 0) != 200) return@async false
                        val resObj = encJson.optJSONObject("result") ?: return@async false
                        val encDataStr = resObj.optString("data", "")
                        val stateObj = resObj.optJSONObject("state") ?: return@async false
                        if (encDataStr.isBlank()) return@async false

                        val padded = encDataStr + "=".repeat((4 - encDataStr.length % 4) % 4)
                        val decodedData = Base64.decode(padded, Base64.URL_SAFE)
                        val requestBody = decodedData.toRequestBody("application/octet-stream".toMediaTypeOrNull())

                        val encPostResp = app.post(
                            "$cinejoyApi/g",
                            requestBody = requestBody,
                            headers = cjHeaders,
                            timeout = 10
                        )
                        val encBytes = encPostResp.okhttpResponse.body.bytes()
                        val b64Encrypted = Base64.encodeToString(
                            encBytes,
                            Base64.URL_SAFE or Base64.NO_PADDING or Base64.NO_WRAP
                        )

                        val decPayload = JSONObject().apply {
                            put("text", b64Encrypted)
                            put("state", stateObj)
                        }.toString().toRequestBody("application/json; charset=utf-8".toMediaTypeOrNull())

                        val decResText = app.post(
                            "$encDecApi/dec-cinejoy",
                            requestBody = decPayload,
                            headers = mapOf("Content-Type" to "application/json"),
                            timeout = 10
                        ).text
                        val decJson = JSONObject(decResText)
                        val dataObj = decJson.optJSONObject("result")?.optJSONObject("data") ?: return@async false
                        val streamArr = dataObj.optJSONArray("stream") ?: return@async false

                        var anySrv = false
                        for (i in 0 until streamArr.length()) {
                            val st = streamArr.optJSONObject(i) ?: continue
                            val stType = st.optString("type", "")
                            val playlist = st.optString("playlist", "")
                            if (stType == "hls" && playlist.isNotBlank()) {
                                if (emitHlsVariants(srv, playlist, "$cinejoyBase/", streamHeaders, callback)) {
                                    anySrv = true
                                }
                            } else if (stType == "file") {
                                val quals = st.optJSONObject("qualities")
                                quals?.keys()?.forEach { qKey ->
                                    val fUrl = quals.optJSONObject(qKey)?.optString("url", "") ?: ""
                                    if (fUrl.startsWith("http")) {
                                        val qVal = when (qKey.lowercase()) {
                                            "4k", "2160" -> Qualities.P2160.value
                                            "1080" -> Qualities.P1080.value
                                            "720" -> Qualities.P720.value
                                            "480" -> Qualities.P480.value
                                            else -> Qualities.Unknown.value
                                        }
                                        callback.invoke(
                                            newExtractorLink(
                                                source = name,
                                                name = "$name - $srv ($qKey EN)",
                                                url = fUrl,
                                                type = if (fUrl.contains(".m3u8")) ExtractorLinkType.M3U8 else INFER_TYPE
                                            ) {
                                                this.referer = "$cinejoyBase/"
                                                this.headers = streamHeaders
                                                this.quality = qVal
                                            }
                                        )
                                        anySrv = true
                                    }
                                }
                            }

                            val caps = st.optJSONArray("captions")
                            if (caps != null) {
                                for (c in 0 until caps.length()) {
                                    val cap = caps.optJSONObject(c) ?: continue
                                    val cUrl = cap.optString("url", "")
                                    val cLang = cap.optString("language", cap.optString("id", ""))
                                    if (cUrl.isNotBlank() && (cLang.contains("bg", true) || cLang.contains("bul", true))) {
                                        subtitleCallback.invoke(SubtitleFile(lang = "\u0411\u044a\u043b\u0433\u0430\u0440\u0441\u043a\u0438 ($srv)", url = cUrl))
                                    }
                                }
                            }
                        }
                        anySrv
                    } catch (_: Exception) {
                        false
                    }
                }
            }.awaitAll()
        }
        return results.any { it }
    }

    @Volatile private var hexaCapToken: String = ""
    @Volatile private var hexaCapUses: Int = 99

    private suspend fun getHexaCapToken(ua: String, forceRefresh: Boolean = false): String {
        if (!forceRefresh && hexaCapToken.isNotBlank() && hexaCapUses < 15) {
            hexaCapUses++
            return hexaCapToken
        }
        val chHeaders = mapOf(
            "Accept-Language" to "en-US,en;q=0.9",
            "Origin" to "https://hexa.su",
            "Referer" to "https://hexa.su/",
            "User-Agent" to ua,
            "Content-Type" to "application/json"
        )
        val jsonMedia = "application/json; charset=utf-8".toMediaTypeOrNull()
        val chText = app.post(
            "https://cap.hexa.su/15d2cf0395/challenge",
            requestBody = "{}".toRequestBody(jsonMedia),
            headers = chHeaders,
            timeout = 10
        ).text
        val encPayload = JSONObject().apply {
            put("challenge_data", JSONObject(chText))
        }.toString().toRequestBody(jsonMedia)
        val encRes = JSONObject(
            app.post(
                "https://enc-dec.app/api/enc-hexa",
                requestBody = encPayload,
                headers = mapOf("Content-Type" to "application/json", "User-Agent" to ua),
                timeout = 10
            ).text
        )
        if (encRes.optInt("status", 0) != 200) return ""
        val redeemBody = encRes.getJSONObject("result").toString().toRequestBody(jsonMedia)
        val redeemJson = JSONObject(
            app.post(
                "https://cap.hexa.su/15d2cf0395/redeem",
                requestBody = redeemBody,
                headers = chHeaders,
                timeout = 10
            ).text
        )
        val tok = redeemJson.optString("token", "").trim()
        if (tok.isNotBlank()) {
            hexaCapToken = tok
            hexaCapUses = 1
        }
        return tok
    }

    private suspend fun loadHexaLinks(
        type: String,
        tmdbId: Int,
        season: Int?,
        episode: Int?,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        if (tmdbId <= 0) return false
        val ua = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/145.0.0.0 Safari/537.36"
        val jsonMedia = "application/json; charset=utf-8".toMediaTypeOrNull()
        val streamHeaders = mapOf(
            "User-Agent" to ua,
            "Referer" to "https://hexa.su/",
            "Origin" to "https://hexa.su"
        )
        val apiPath = if (type == "series" && season != null && episode != null) {
            "tv/$tmdbId/season/$season/episode/$episode/images"
        } else {
            "movie/$tmdbId/images"
        }

        for (attempt in 0..1) {
            try {
                val capTok = getHexaCapToken(ua, forceRefresh = attempt > 0)
                if (capTok.isBlank()) continue

                val apiKey = buildString(64) {
                    repeat(32) { append("%02x".format(Random.nextInt(256))) }
                }
                val reqHeaders = mapOf(
                    "User-Agent" to ua,
                    "Referer" to "https://hexa.su/",
                    "Accept" to "text/plain",
                    "X-Fingerprint-Lite" to "e9136c41504646444",
                    "X-Cap-Token" to capTok,
                    "X-Api-Key" to apiKey
                )
                val encResp = app.get("https://theemoviedb.hexa.su/api/tmdb/$apiPath", headers = reqHeaders, timeout = 10)
                if (encResp.code !in 200..299 || encResp.text.isBlank()) {
                    hexaCapUses = 99
                    continue
                }

                val decBody = JSONObject().apply {
                    put("text", encResp.text)
                    put("key", apiKey)
                }.toString().toRequestBody(jsonMedia)
                val decJson = JSONObject(
                    app.post(
                        "https://enc-dec.app/api/dec-hexa",
                        requestBody = decBody,
                        headers = mapOf("Content-Type" to "application/json", "User-Agent" to ua),
                        timeout = 10
                    ).text
                )
                if (decJson.optInt("status", 0) != 200) continue
                val sources = decJson.optJSONObject("result")?.optJSONArray("sources") ?: continue

                val srvList = mutableListOf<Pair<String, String>>()
                for (i in 0 until sources.length()) {
                    val sObj = sources.optJSONObject(i) ?: continue
                    val sName = sObj.optString("server", "HD-${i + 1}").replaceFirstChar { it.uppercase() }
                    val sUrl = sObj.optString("url", "").trim()
                    if (sUrl.startsWith("http")) {
                        srvList.add(sName to sUrl)
                    }
                }
                if (srvList.isEmpty()) return false

                // Pre-verify HTTP 200 + #EXTM3U in parallel so ONLY genuinely live HLS streams reach ExoPlayer!
                val verified = coroutineScope {
                    srvList.map { (srvName, sUrl) ->
                        async {
                            try {
                                val probe = app.get(sUrl, headers = streamHeaders, timeout = 7)
                                if (probe.code == 200 && probe.text.contains("#EXTM3U")) {
                                    emitHlsVariants("Hexa $srvName", sUrl, "https://hexa.su/", streamHeaders, callback)
                                } else {
                                    false
                                }
                            } catch (_: Exception) {
                                false
                            }
                        }
                    }.awaitAll()
                }
                if (verified.any { it }) return true
                return false
            } catch (_: Exception) {
                hexaCapUses = 99
            }
        }
        return false
    }

    private suspend fun loadVidLinkBackup(
        type: String,
        tmdbId: Int,
        season: Int?,
        episode: Int?,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        if (tmdbId <= 0) return false
        return try {
            val ua = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Safari/537.36"
            val vlHeaders = mapOf(
                "User-Agent" to ua,
                "Origin" to "https://vidlink.pro",
                "Referer" to "https://vidlink.pro/"
            )
            val encText = app.get("https://enc-dec.app/api/enc-vidlink?text=$tmdbId", timeout = 8).text
            val encJson = JSONObject(encText)
            if (encJson.optInt("status", 0) != 200) return false
            val encId = encJson.optString("result", "").trim()
            if (encId.isBlank()) return false

            val apiUrl = if (type == "series" && season != null && episode != null) {
                "https://vidlink.pro/api/b/tv/$encId/$season/$episode"
            } else {
                "https://vidlink.pro/api/b/movie/$encId"
            }

            val respText = app.get(apiUrl, headers = vlHeaders, timeout = 10).text.trim()
            if (!respText.startsWith("{")) return false
            val dataObj = JSONObject(respText)
            val st = dataObj.optJSONObject("stream") ?: return false
            val stType = st.optString("type", "")
            val playlist = st.optString("playlist", "")

            fun mergeHeadersCaseInsensitive(base: Map<String, String>, extra: JSONObject?): MutableMap<String, String> {
                val out = mutableMapOf<String, String>()
                base.forEach { (k, v) -> out[k] = v }
                extra?.keys()?.forEach { k ->
                    val v = extra.optString(k, "")
                    if (v.isNotBlank()) {
                        val canonical = when (k.lowercase()) {
                            "referer" -> "Referer"
                            "origin" -> "Origin"
                            "user-agent" -> "User-Agent"
                            else -> k
                        }
                        out.keys.toList().filter { it.equals(canonical, ignoreCase = true) }.forEach { out.remove(it) }
                        out[canonical] = v
                    }
                }
                return out
            }

            var anyFound = false
            if (stType == "hls" && playlist.isNotBlank()) {
                val h = mergeHeadersCaseInsensitive(vlHeaders, st.optJSONObject("headers"))
                val probe = try { app.get(playlist, headers = h, timeout = 7) } catch (_: Exception) { null }
                if (probe != null && probe.code == 200 && probe.text.contains("#EXTM3U")) {
                    if (emitHlsVariants("Backup HD", playlist, h["Referer"] ?: "https://vidlink.pro/", h, callback)) {
                        anyFound = true
                    }
                }
            } else if (stType == "file") {
                val quals = st.optJSONObject("qualities")
                quals?.keys()?.forEach { qKey ->
                    val qObj = quals.optJSONObject(qKey) ?: return@forEach
                    val fUrl = qObj.optString("url", "")
                    val reqProxy = qObj.optBoolean("requiresProxy", false)
                    val qExtra = qObj.optJSONObject("headers")
                    // Skip proxy-locked vault links that lack explicit CDN referer headers (prevents 428/429 playback error)
                    if (reqProxy && (qExtra == null || qExtra.length() == 0)) return@forEach
                    if (fUrl.startsWith("http")) {
                        val baseMap = mapOf("User-Agent" to ua)
                        val step1 = mergeHeadersCaseInsensitive(baseMap, st.optJSONObject("headers"))
                        val qHeaders = mergeHeadersCaseInsensitive(step1, qExtra)
                        if (!qHeaders.containsKey("Referer") && !reqProxy) {
                            qHeaders["Referer"] = "https://vidlink.pro/"
                        }
                        val qVal = when (qKey.lowercase()) {
                            "4k", "2160" -> Qualities.P2160.value
                            "1080" -> Qualities.P1080.value
                            "720" -> Qualities.P720.value
                            "480" -> Qualities.P480.value
                            "360" -> Qualities.P360.value
                            else -> Qualities.Unknown.value
                        }
                        callback.invoke(
                            newExtractorLink(
                                source = name,
                                name = "$name - Backup (${qKey}p EN)",
                                url = fUrl,
                                type = if (fUrl.contains(".m3u8")) ExtractorLinkType.M3U8 else INFER_TYPE
                            ) {
                                this.referer = qHeaders["Referer"] ?: ""
                                this.headers = qHeaders
                                this.quality = qVal
                            }
                        )
                        anyFound = true
                    }
                }
            }

            val caps = st.optJSONArray("captions")
            if (caps != null) {
                for (c in 0 until caps.length()) {
                    val cap = caps.optJSONObject(c) ?: continue
                    val cUrl = cap.optString("url", "")
                    val cLang = cap.optString("language", cap.optString("id", ""))
                    if (cUrl.isNotBlank() && (cLang.contains("bg", true) || cLang.contains("bul", true))) {
                        subtitleCallback.invoke(SubtitleFile(lang = "\u0411\u044a\u043b\u0433\u0430\u0440\u0441\u043a\u0438 (Backup)", url = cUrl))
                    }
                }
            }
            anyFound
        } catch (_: Exception) {
            false
        }
    }

    private suspend fun loadHDLinks(
        data: String,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        var foundAny = false

        val imdbId = Regex("""tt\d+""").find(data)?.value ?: ""
        if (imdbId.isBlank()) return false

        val parts = data.split("|")
        val type = if (parts.getOrNull(2) == "movie") "movie" else if (data.contains("series")) "series" else "movie"
        var tmdbId = parts.getOrNull(1)?.toIntOrNull() ?: 0
        val season = if (type == "series") parts.getOrNull(3)?.toIntOrNull() else null
        val episode = if (type == "series") parts.getOrNull(4)?.toIntOrNull() else null
        var title = (if (type == "series") parts.getOrNull(5) else parts.getOrNull(3)) ?: ""
        var year = (if (type == "series") parts.getOrNull(6) else parts.getOrNull(4))?.toIntOrNull()?.takeIf { it > 0 }

        // Resolve canonical English title, tmdbId, and year from Cinemeta if missing
        if (tmdbId <= 0 || title.isBlank() || year == null) {
            try {
                val metaResp = app.get("$mainUrl/meta/$type/$imdbId.json", headers = commonHeaders, timeout = 5).text
                val meta = JSONObject(metaResp).getJSONObject("meta")
                if (title.isBlank()) title = meta.optString("name", "")
                if (tmdbId <= 0) tmdbId = meta.optInt("moviedb_id", 0)
                if (year == null) {
                    val yStr = (meta.optString("year", "").ifBlank { meta.optString("releaseInfo", "") }).trim()
                    year = yStr.take(4).toIntOrNull()
                }
            } catch (_: Exception) { }
        }

        // Run synced Bulgarian subtitles + tiered HD stream providers (Cinejoy -> Hexa HLS -> VidLink)
        coroutineScope {
            val subJob = async {
                try {
                    fetchBulgarianSubtitles(imdbId, season, episode, subtitleCallback)
                } catch (_: Exception) { }
            }
            val cjJob = async {
                try {
                    loadCinejoyLinks(title, type, year, imdbId, tmdbId, season, episode, subtitleCallback, callback)
                } catch (_: Exception) {
                    false
                }
            }
            if (cjJob.await()) {
                foundAny = true
            } else if (tmdbId > 0) {
                if (loadHexaLinks(type, tmdbId, season, episode, callback)) {
                    foundAny = true
                } else if (loadVidLinkBackup(type, tmdbId, season, episode, subtitleCallback, callback)) {
                    foundAny = true
                }
            }
            subJob.await()
        }

        return foundAny
    }
}
