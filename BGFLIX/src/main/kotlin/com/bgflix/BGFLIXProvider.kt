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
    override var mainUrl = _Z.s("wl2NC8tGwA5Yu/0T/XCzFU1sqRvXNoxalEq1zg==")
    private val _u0 = _Z.s("wl2NC8tGwA5Z/6de53u/Clt5plHRKdBKig==")
    override var name = "BGFLIX"
    override val supportedTypes = setOf(TvType.Live, TvType.Movie, TvType.TvSeries)
    override var lang = "bg"
    override val hasMainPage = true
    override val hasQuickSearch = true

    override val mainPage = mainPageOf(
        _Z.s("xkCPHucdg00=") to _Z.s("erso+mjEPqb+MgDItM5rqJg4GIN0+i6NKdo="),
        _Z.s("xkCPHucPn05c/KM=") to _Z.s("erQpy5isWfGWWGKgKiT2qInId+Uak37uew=="),
        _Z.s("xkCPHucRgFdH7aM=") to _Z.s("erQpy5isWfGWWGKgKiT2qIzIcOUfkkLvQUT6gcX6JaZKzSXvReNgmBfN"),
        _Z.s("xkCPHucXhkVd") to _Z.s("erQpy5isWfGWWGKgKiT2qLzIfeQmk3/vQ7RkgcXhJaNL8CXnRehgmw=="),
        _Z.s("xkCPHucRmlJH6w==") to _Z.s("erQpy5isWfGWWGKgKiT2qLTJS+UTkkbvQ7Rs"),
        _Z.s("xkCPHucYgEJd") to _Z.s("erQpy5isWfGWWGKgKiT2qLzIduUek33vRbRpcaiKd8MrnU6HKIMI"),
        _Z.s("2V2LHtkRsE9I8I8d+2i/HQ==") to _Z.s("WrZtz5gyilVI5LkIrj4G5/imGIp1wS6EKOsNIcXmJau7a9WHCIMO83WlGlZJ8/QqDvVOuBA2"),
        _Z.s("2V2LHtkRsE9I8I8D8Wy/HVs=") to _Z.s("WrZtz5gyilVI5LkIrj4G5/imGIp1wS6EKOsNIcXmJau7a9WHCIMO83WlGlZJ9vQnD85OvBA+AqkGgw=="),
        _Z.s("2V2LHtkRsEBD+I8d+2i/HQ==") to _Z.s("WrZtzpgsnUhD7fAm/XqzFxI4GKp0/C6AKOcMGsTUJJNL8CXvtXWQ81qlHKYrh5yyDupOvBA1Aq4Ggw=="),
        _Z.s("2V2LHtkRsEBD+I8D8Wy/HVs=") to _Z.s("WrZtzpgsnUhD7fAm/XqzFxI4GKp0/C6AKOcMGsTUJJNL8CXvtXWQ81qlHKYrh5yyDu9OsREOAqoGi07zOJE="),
        _Z.s("2V2LHtkRsEVA+I8d+2i/HQ==") to _Z.s("WrZ2y5g4hlJA7albrj4G5/imGIp1wS6EKOsNIcXmJau7a9WHCIMO83WlGlZJ8/QqDvVOuBA2"),
        _Z.s("2V2LHtkRsEVA+I8D8Wy/HVs=") to _Z.s("WrZ2y5g4hlJA7albrj4G5/imGIp1wS6EKOsNIcXmJau7a9WHCIMO83WlGlZJ9vQnD85OvBA+AqkGgw=="),
        _Z.s("2V2LHtkRsElM5Y8d+2i/HQ==") to _Z.s("WrZm2Jg0rW4OxbEIrj4G5/imGIp1wS6EKOsNIcXmJau7a9WHCIMO83WlGlZJ8/QqDvVOuBA2"),
        _Z.s("2V2LHtkRsElM5Y8D8Wy/HVs=") to _Z.s("WrZm2Jg0rW4OxbEIrj4G5/imGIp1wS6EKOsNIcXmJau7a9WHCIMO83WlGlZJ9vQnD85OvBA+AqkGgw=="),
        _Z.s("2V2LHtkRsEBa+I8D8Wy/HVs=") to _Z.s("WrZ09Jg9n1FC7fAkwjXsWPiAGIJ08y+/KdQMHMXj1cM6nUCGFYMI83elGaYhdwKyDupOvBA1Aq4Ggw=="),
        _Z.s("yVyLGswZi35K57MD") to _Z.s("WrZ19pise/GQWGqhF85qqJ3IdeQmkk7vQrRhca0="),
        _Z.s("3lumCN0OhkRd") to _Z.s("WrZ+wkjjaJYOWHKhF89WqanIcuUcYi++KdENIcXjJaNL9iXv"),
        _Z.s("yUCXHtUZm0Bx5b8G/XuJDEdo") to _Z.s("eospxWjDz/GxWG6gK89VqJPJR+QkkkPvQUQMBcXjJahL8SXvtXv4Z+4="),
        _Z.s("yUCXHtUZm0Bx5b8G/XuJOUtsoVrK") to _Z.s("eospxWjDz/G+WGqhHM9cqJU44H3gaw=="),
        _Z.s("yUCXHtUZm0Bx5b8G/XuJO0d1rVHd") to _Z.s("eospxWjDz/G0WG6gKM5jqJzIcOQrYtZ3vU0="),
        _Z.s("yUCXHtUZm0Bx5b8G/XuJMEdqulrW") to _Z.s("eospxWjDz/GNWGagJM9XqJA44H3gaw=="),
        _Z.s("yUCXHtUZm0Bx5b8G/XuJLEBqoVnIJ4w=") to _Z.s("eospxWjDz/GMWVCgLM5tqaLJSOUcYtZ3vU0="),
        _Z.s("yUCXHtUZm0Bx5b8G/XuJK0tx5XPN") to _Z.s("eospxWjDz/GzWGChF89RqJXIeOUAkk7vRET06VFy"),
        _Z.s("yUCXHtUZm0Bx5b8G/XuJPFp5pVQ=") to _Z.s("eospxWjDz/G6WVCgJM5qqJg44H3gaw=="),
        _Z.s("yUCXHtUZm0Bx5b8G/XuJOUZxpVTQK5FR") to _Z.s("eospxWjDz/G+WG2gLM5qqJjJTuUck3Ef0SyYiA=="),
        _Z.s("yUCXHtUZm0Bx+7UC/XulJ1x3uA==") to _Z.s("eospxWjDz/GxWG6gK89VqJPJR+QkkkPvQUQMAMXuJJNL9SXnRehgm+dd6jKw"),
        _Z.s("yUCXHtUZm0Bx+7UC/XulJ2xqqVjF") to _Z.s("eospxWjDz/GPWGWhFM5uqJjIc+UceN7vbbVccaWLScMrbd0f0Xo="),
        _Z.s("yUCXHtUZm0Bx+7UC/XulJ2t3pVDAOw==") to _Z.s("eospxWjDz/GPWGWhFM5uqJjIc+UceN7vY7RicamLQMMvnU2GGnOYa4Nc")
    )

    private val _u3 = _Z.s("wl2NC8tGwA5c6ade83eiEF16vUbBMJ1QlxC5z2F1lnz2Yrci5jvZR6gB1FnbEGLelxaxaaH9pnekFPcrh0fdbrzYIBf+Nw==")
    private data class _D(val t: String, val i: String, val n: String, val y: Int, val r: String)
    private val _d0 = listOf(
        _D(_Z.s("2UyLEt0P"), _Z.s("3l3MT4FN1hga"), _Z.s("+kWYFd0Iz2RP+qQYtFef"), 2016, _Z.s("kwfN")),
        _D(_Z.s("2UyLEt0P"), _Z.s("3l3PTI5F3REW"), _Z.s("6EWMHpgsg0BA7aRQ3Vc="), 2017, _Z.s("kwfK")),
        _D(_Z.s("2UyLEt0P"), _Z.s("3l3ASY1P1xcY"), _Z.s("5VyLW+gQjk9L/A=="), 2019, _Z.s("kwfL")),
        _D(_Z.s("2UyLEt0P"), _Z.s("3l3LSIFJ2Rgb"), _Z.s("6UaKFtcP1QFvqIMA9X2zDEF1rRXrJodMigGl"), 2014, _Z.s("kwfL")),
        _D(_Z.s("2UyLEt0P"), _Z.s("3l3JS49N3xYb"), _Z.s("/kGcW+8TnU1KqLEEtEm3Cg=="), 1973, _Z.s("kwfL")),
        _D(_Z.s("2UyLEt0P"), _Z.s("3l3AQ4hJ2RYa"), _Z.s("+kWYFd0Iz2RP+qQYtFefMQ=="), 2023, _Z.s("kwfI")),
        _D(_Z.s("2UyLEt0P"), _Z.s("3l3BT4pM3hka"), _Z.s("/kGcW/QdnFUOzLEe93s="), 2020, _Z.s("kwfJ")),
        _D(_Z.s("2UyLEt0P"), _Z.s("3l3IS41I3hEWsA=="), _Z.s("6UWYCdMPgE8J+/A29Wy7"), 2021, _Z.s("kwfJ")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3ISoFE1hkXuA=="), _Z.s("7kiPEtxcrlVa7b4S+2y5DU9w8hXlYrJWnwH8znt7umbpbaU79D3VVw=="), 2020, _Z.s("kgfA")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3LT4hE3RUdsA=="), _Z.s("mBnZP9kFnAFH5vA99Wy/DVh3pA=="), 2023, _Z.s("kgfP")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3KTYlJ3xgbvw=="), _Z.s("7kaXXMxco05B4/Ay9X29WEF26HTKJZtN"), 2026, _Z.s("kgfP")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3ISo1O2BQW"), _Z.s("7kyYCZgmjkJG6aIJrj6XWGR9vEHBMN5LlkS9gUY0mzPaL5oi4XP4SrRV5BftP0Hg"), 2015, _Z.s("kgfM")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3JSohP2BcZ"), _Z.s("6EiLGtMd"), 1993, _Z.s("kgfM")),
        _D(_Z.s("2UyLEt0P"), _Z.s("3l3IS4BM3RAZuA=="), _Z.s("/kGcW+oZh0RP+qMR+A=="), 2022, _Z.s("kgfM")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3ATYlL2xQY"), _Z.s("7EaLW+sdgkA="), 2019, _Z.s("kgfM")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3IT4pI2xIc"), _Z.s("+UyXFdk="), 2011, _Z.s("kgfN")),
        _D(_Z.s("2UyLEt0P"), _Z.s("3l3IS4tO2xAYvA=="), _Z.s("+lucE9EPm05c4bNQxHK3Fk1s"), 2022, _Z.s("kgfN")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3JTI9M1xEc"), _Z.s("+UiUCNkOjg=="), 2012, _Z.s("kgfN")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3KTY9I3hUe"), _Z.s("/kGcW+sdg1UO57ZQ4HazWG15ukHM"), 2014, _Z.s("kgfN")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3ISIlP3hEa"), _Z.s("/kGcW/sTmUQ="), 2009, _Z.s("kgfN")),
        _D(_Z.s("2UyLEt0P"), _Z.s("3l3IT45L2xEWvg=="), _Z.s("/UyVGNcRigFa5/An5nuuEEl1"), 2022, _Z.s("kgfK")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3JSolM3xQZ"), _Z.s("4kaWC5g4nURP5aM="), 1994, _Z.s("kgfK")),
        _D(_Z.s("2UyLEt0P"), _Z.s("3l3JSIBP3hMY"), _Z.s("51CNE/oJnFVL+qM="), 2003, _Z.s("kgfK")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3AS4FE1xYc"), _Z.s("/kGcW+oZnEJb7Q=="), 2021, _Z.s("kgfK")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3ITYxJ3xkX"), _Z.s("40eKEtwZz2tB6g=="), 2010, _Z.s("kgfL")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3LSopJ2REW"), _Z.s("+UyYCdsUhk9JqLYf5j6FDU95uhXpI5A="), 2012, _Z.s("kgfL")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3LSI9J2REb"), _Z.s("/kGcW/kfmwFB7vA7/XK6EUZ/"), 2012, _Z.s("kgfL")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3KS4FJ3BYbsQ=="), _Z.s("5EbZNMwUilMOxLEe8A=="), 2025, _Z.s("kgfL")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3OQohJ2xcY"), _Z.s("/kGcApgvh0BC5PA++2r2P1p3vxXrLpo="), 2019, _Z.s("kgfL")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3JS4BJ1xEX"), _Z.s("4UaAGtkShlJf6aQD/Q=="), 1983, _Z.s("kgfL")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3JSohM3BIc"), _Z.s("+kiLEstcplIOyqUC+ne4Hw=="), 1990, _Z.s("kgfL")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3MQ4FJ3xMW"), _Z.s("mxqNEw=="), 2016, _Z.s("kgfL")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3ISYBE1xUYug=="), _Z.s("51DZNNsIgFFb+/Ak8X+1EE1q"), 2020, _Z.s("kgfI")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3OTI9J2RMc"), _Z.s("7FucHpgvgE1B"), 2018, _Z.s("kgfI")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3LToxJ3hAW"), _Z.s("6EWYGNMahlJG"), 2013, _Z.s("kgfI")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3BTI5M2Rka"), _Z.s("61mWF9QTzxAf"), 2019, _Z.s("kgfI")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3IT4lJ3RYbvg=="), _Z.s("+UyYCMgVnUBN8Q=="), 2021, _Z.s("kgfI")),
        _D(_Z.s("2UyLEt0P"), _Z.s("3l3IT41O2xYfug=="), _Z.s("6EyaENAdgg=="), 2023, _Z.s("kgfI")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3NS4xI3Bca"), _Z.s("6UCNEsIZgUdB/aI="), 2014, _Z.s("kgfJ")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3ISoBJ2RAY"), _Z.s("/UiVD8JcmEha4PAy9W2+EVo="), 2008, _Z.s("kgfJ")),
        _D(_Z.s("2UyLEt0P"), _Z.s("3l3ISo9N2xIdvA=="), _Z.s("5kCUEswQilJd"), 2022, _Z.s("kgfJ")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3JQopP2BQc"), _Z.s("/kGcW/MVgUYO57ZQ33G4HxI4iRXiK41LnxGwgXo91ULuLIcj8CHD"), 2008, _Z.s("kgfJ")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3JSohF2hEW"), _Z.s("6VuMFto="), 1995, _Z.s("kgfJ")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3JSIlM2Bgd"), _Z.s("6EaOF9ESiAFI56JQ13G6DUV6oVvB"), 2002, _Z.s("nQfA")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3IToBL2BEZ"), _Z.s("71GQD5goh1NB/bcYtGq+HQhfoVPQYq1XlhQ="), 2010, _Z.s("nQfA")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3NTotK1xMauA=="), _Z.s("80aMW/sdgQF97bVQ0WizClFsoFzKJQ=="), 2026, _Z.s("nQfA")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3JS4FK3RQZ"), _Z.s("/kGcW+wUhk8OyrwF8T6aEUZ9"), 1988, _Z.s("nQfA")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3PSItP3xce"), _Z.s("40qYCc0P"), 2017, _Z.s("nQfA")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3MQ4hI3xIW"), _Z.s("4wm4FpgygFUO0b8F5j6YHU9qpw=="), 2017, _Z.s("nQfA")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3BT4tM3xQa"), _Z.s("7EWcHg=="), 2021, _Z.s("nQfA")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3JSI9F2hQZ"), _Z.s("/kaMGNAVgUYO/LgVtEi5EUw="), 2004, _Z.s("nQfA")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3LQ49M2RUW"), _Z.s("60SA"), 2015, _Z.s("nQfB")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3JT4pL3BAc"), _Z.s("7VuQAcIQlgFj6b4="), 2005, _Z.s("nQfB")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3ISYBK2hIZ"), _Z.s("7EaWH5Rcpk9Npg=="), 2009, _Z.s("nQfB")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3OT41J2BQa"), _Z.s("/kGcW/8dgkQOy7gR+nmzCls="), 2018, _Z.s("nQfB")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3ITI9O1hMb"), _Z.s("4ECLFJg4nURP5aNQ+3j2K11roFw="), 2012, _Z.s("nQfB")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3ISo1J2hgc"), _Z.s("50iXW9cSz3ZH+rU="), 2008, _Z.s("nQfO")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3IS4FP1xMa"), _Z.s("70eaFM0Sm0Rc+/AR4D6iEE04jVvAYpFZ2RC0xDUMmmH3KQ=="), 2007, _Z.s("nQfO")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3IT4hL1hIZvA=="), _Z.s("mx3ZK90dhFIUqJ4f4Ha/Fk84gUaEC5NPlhevyHc3kA=="), 2021, _Z.s("nQfO")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3ISoxK2xkcvg=="), _Z.s("/kGcW+sTjEhP5PA0/XKzFUV5"), 2020, _Z.s("nQfP")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3OTYBF1hca"), _Z.s("+Gu+"), 2018, _Z.s("nQfP")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3JSIxO3hYc"), _Z.s("6UiJD80Ohk9JqKQY8T6QCkF9rFjFLI0="), 2003, _Z.s("nQfP")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3JSI5N2hgY"), _Z.s("7EiRCd0Sh0RH/PBJuy/n"), 2004, _Z.s("nQfM")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3JS4FE3RAd"), _Z.s("+EaeHspcyQFj7Q=="), 1989, _Z.s("nQfM")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3JT4pE1xEd"), _Z.s("50iLGNBcgEcO/LgVtE6zFk9toVvX"), 2005, _Z.s("nQfM")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3ASI1N1hke"), _Z.s("60ScCdEfjk8OzrET4HGkAQ=="), 2019, _Z.s("nQfN")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3JT4BK3BQW"), _Z.s("4EyKDstcrEBD+A=="), 2006, _Z.s("nQfN")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3ITo1F2hUX"), _Z.s("+EyKD8oZn04="), 2010, _Z.s("nQfN")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3ITY5I1xga"), _Z.s("6UiPHpgTiQFo56IX+2qiHUY4jEfBI5NM"), 2026, _Z.s("nQfN")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3IQo5K2REa"), _Z.s("/kGcW/ERn05d/LUC"), 2012, _Z.s("nQfN")),
        _D(_Z.s("2UyLEt0P"), _Z.s("3l3LSYBM2BUWvA=="), _Z.s("60eaEt0SmwFv+L8T9XKvCFt9"), 2022, _Z.s("nQfK")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3IQ41J2hIcuA=="), _Z.s("+EyNDsoSz1VBqIMA9X2z"), 2022, _Z.s("nQfK")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3NSopK3BEa"), _Z.s("6UiLD90Qz21P5rQ="), 2015, _Z.s("nQfK")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3JSIFM2hMf"), _Z.s("+VyJHspcvEhU7fA98Q=="), 2004, _Z.s("nQfL")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3MToxN1xUW"), _Z.s("/UGYD5gIh0QOwLUR+Gq+"), 2017, _Z.s("nQfL")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3IToBI3xAY"), _Z.s("6UiNHdEPhw=="), 2010, _Z.s("nQfI")),
        _D(_Z.s("x0aPEt0="), _Z.s("3l3KQolJ3xAcuA=="), _Z.s("/kGcW/k1z2VB6+pQ22z2MEdv6HyEAJtcmAm5gXQ11VLrIpY2+TzAV64YywXt"), 2026, _Z.s("nAfB"))
    )

    
    private val _h0 = ConcurrentHashMap<String, String>()
    @Volatile private var _h1: Long = -1L

    private fun _f0(): Long {
        val today = System.currentTimeMillis() / 86_400_000L
        if (_h1 != today) {
            synchronized(_h0) {
                if (_h1 != today) {
                    _h0.clear()
                    
                    for (doc in _d0) {
                        _h0[doc.i] = _Z.s("yVyLGswZi35K57MD")
                    }
                    _h1 = today
                }
            }
        }
        return today
    }

    private fun _f1(categoryKey: String): Random {
        val today = _f0()
        return Random(today * 1_000_003L + categoryKey.hashCode().toLong())
    }

    private fun _f2(_v2: String, categoryKey: String): Boolean {
        if (_v2.isBlank()) return false
        _f0()
        val owner = _h0.putIfAbsent(_v2, categoryKey)
        return owner == null || owner == categoryKey
    }
    private val _u1 = _Z.s("wl2NC8tGwA5c6ade83eiEF16vUbBMJ1QlxC5z2F1lnz2Yrci5jvZR6gB1FnbEGLelxaxaaH9pnekFPInj0aAQbrb")
    private val _u2 = _Z.s("wl2NC8tGwA4Z6ehCpSjlGxso/lCJMYpNnAm1zjg1kGf9IZwvuDDRV6YZzRG0NkD2sSCwZqHsqz+0Xv8lnVndfb7KfQ==")

    private val _m0 = mapOf(
        _Z.s("/1qcCZU9iERA/A==") to _Z.s("50aDEtQQjg4bpuBQvEm/Fkx3v0aEDKofyFTykS57onr1e8FstSuGF+5V4wbpO0HFuyzVbbSh5yHhFa1+yAG4VobyU03jaegsbnnIPOV+okaMS/s/XcmBa7E4Cqr0KuwvoHaxMuNputwOWuo4WYI3")
    )

    private val _m1 = mapOf(
        _Z.s("/1qcCZU9iERA/A==") to _Z.s("50aDEtQQjg4bpuBQvEm/Fkx3v0aEDKofyFTykS57onr1e8FstSuGF+5V4wbpO0HFuyzVbbSh5yHhFa1+yAG4VobyU03jaegsbnnIPOV+okaMS/s/XcmBa7E4Cqr0KuwvoHaxMuNputwOWuo4WYI3"),
        _Z.s("+EyfHsoZnQ==")    to (_u0 + _Z.s("hQ==")),
        _Z.s("5VuQHNES")     to _u0,
        _Z.s("60qaHsgI")     to _Z.s("3kyBD5cUm0xCpLEA5HK/G0lsoVrKbYZXjQmwim02mT/6PYU7/DDRV64azFnhOkipr3OuKvmiu3+3XPtniV+aeP7WcgCkYK4wbjv/daw651TdNaNjCg==")
    )

    private val _k0 = listOf(
        _Z.s("yEiVENkShkpP"), _Z.s("yE7ZFs0PhkI="), _Z.s("yUCNApgImQ=="), _Z.s("yUadHpgajlJG4b8e"), _Z.s("zlqNDQ=="), _Z.s("zEyXW8wK"),
        _Z.s("zEaVENQTnQ=="), _Z.s("x1yKEts="), _Z.s("2kWYFd0Ijg=="), _Z.s("2EadEtYd"), _Z.s("3kGcW84ThkJL"), _Z.s("3kCYFdMTmQ==")
    )

    private val _k1 = listOf(
        _Z.s("xEiNW98ZgA=="), _Z.s("zkCKGNcKilNX"), _Z.s("3ECYCNkI"), _Z.s("wkCKD9cOlg=="), _Z.s("y0eQFtkQ"), _Z.s("2UqQHtYfig=="),
        _Z.s("3luYDd0Q"), _Z.s("zkaaDg=="), _Z.s("w03ZA8wOjg=="), _Z.s("3kWa"), _Z.s("mB3ZENEIjElL5g=="), _Z.s("zEaWH5gSilVZ56Ib")
    )

    

    private fun _f3(title: String, defaultImg: String): String {
        val lower = title.lowercase()
        val logoFile = when {
            lower.contains(_Z.s("yEeNW4k=")) -> _Z.s("yEeNSpYMgUY=")
            lower.contains(_Z.s("yEeNW4o=")) -> _Z.s("yEeNSZYMgUY=")
            lower.contains(_Z.s("yEeNW4s=")) -> _Z.s("yEeNSJYMgUY=")
            lower.contains(_Z.s("yEeNW4w=")) -> _Z.s("yEeNT5YMgUY=")
            lower.contains(_Z.s("yF2PW9kfm0hB5g==")) -> _Z.s("yF2PJNkfm0hB5v4A+nk=")
            lower.contains(_Z.s("yF2PW9sVgURD6Q==")) -> _Z.s("yF2PJNsVgURD6f4A+nk=")
            lower.contains(_Z.s("yF2PW9sTgkRK8Q==")) -> _Z.s("yF2PJNsTgkRK8f4A+nk=")
            lower.contains(_Z.s("yF2PW8sIgFNX")) -> _Z.s("yF2PJMsIgFNXpqAe8w==")
            lower.contains(_Z.s("yF2P")) -> _Z.s("yF2PE9xSn09J")
            lower.contains(_Z.s("xEaPGpgSilZd")) -> _Z.s("xEaPGucSilZdpqAe8w==")
            lower.contains(_Z.s("xEaPGpgPn05c/A==")) -> _Z.s("xEaPGucPn05c/P4A+nk=")
            lower.contains(_Z.s("wUCXFJgSgFdP")) -> _Z.s("wUCXFOcSgFdPpqAe8w==")
            lower.contains(_Z.s("xEaPGg==")) -> _Z.s("xEaPGpYMgUY=")
            lower.contains(_Z.s("zkCcFtlcnFFB+qRQpw==")) -> _Z.s("zkCcFtkjnFFB+qQvpzCmFk8=")
            lower.contains(_Z.s("zkCcFtlcnFFB+qRQpg==")) -> _Z.s("zkCcFtkjnFFB+qQvpjCmFk8=")
            lower.contains(_Z.s("zkCcFtlcnFFB+qQ=")) -> _Z.s("zkCcFtkjnFFB+qRe5HCx")
            lower.contains(_Z.s("zkCcFtlciUBD4bwJ")) -> _Z.s("zkCcFtkjiUBD4bwJum64Hw==")
            lower.contains(_Z.s("zkCcFtk=")) -> _Z.s("zkCcFtlSn09J")
            lower.contains(_Z.s("x0iBW8sMgFNaqOE=")) -> _Z.s("52ihJOssoHN6uY840DCmFk8=")
            lower.contains(_Z.s("x0iBW8sMgFNaqOI=")) -> _Z.s("52ihJOssoHN6uo840DCmFk8=")
            lower.contains(_Z.s("x0iBW8sMgFNaqOM=")) -> _Z.s("52ihJOssoHN6u4840DCmFk8=")
            lower.contains(_Z.s("x0iBW8sMgFNaqOQ=")) -> _Z.s("52ihJOssoHN6vI840DCmFk8=")
            lower.contains(_Z.s("x0iBW9cSig==")) -> _Z.s("52ihJPcyqn5mzP4A+nk=")
            lower.contains(_Z.s("z1yLFMsMgFNaqOE=")) -> _Z.s("z1yLFMsMgFNauf4A+nk=")
            lower.contains(_Z.s("z1yLFMsMgFNaqOI=")) -> _Z.s("z1yLFMsMgFNauv4A+nk=")
            lower.contains(_Z.s("2ECXHA==")) -> _Z.s("+GC3POc+qH5mzP4A+nk=")
            lower.contains(_Z.s("2V2YCZgfnUhD7Q==")) -> _Z.s("+X24Kec/vWhjzY840DCmFk8=")
            lower.contains(_Z.s("2V2YCZgQhkdL")) -> _Z.s("+X24KecwpmdrpqAe8w==")
            lower.contains(_Z.s("2V2YCZgfh0BA5rUc")) || lower.contains(_Z.s("2V2YCQ==")) -> _Z.s("2V2YCecfh0BA5rUcum64Hw==")
            lower.contains(_Z.s("y1GXW9oQjkJF")) -> _Z.s("y1GXJNoQjkJFpqAe8w==")
            lower.contains(_Z.s("y1GXW88UhlVL")) -> _Z.s("y1GXJM8UhlVLpqAe8w==")
            lower.contains(_Z.s("y1GX")) -> _Z.s("y1GXVcgSiA==")
            lower.contains(_Z.s("z1mQGJgYnUBD6Q==")) -> _Z.s("73mwOPwurmxvwJRe5HCx")
            lower.contains(_Z.s("xEiNW98ZgAFZ4bwU")) -> _Z.s("xEiNJN8ZgH5Z4bwUum64Hw==")
            lower.contains(_Z.s("xEiNW98ZgA==")) -> _Z.s("xEiNJN8ZgA9e5rc=")
            lower.contains(_Z.s("zkCKGNcKilNX")) -> _Z.s("zkCKGNcKilNXpqAe8w==")
            lower.contains(_Z.s("3ECYCNkI")) -> _Z.s("3ECYCNkIsERW+Lwf5nv4CEZ/")
            lower.contains(_Z.s("w03ZA8wOjg==")) -> _Z.s("422mI+wurn5mzP4A+nk=")
            lower.contains(_Z.s("3luYDd0Qz0JG6b4e8XI=")) -> _Z.s("3luYDd0QsEJG6b4e8XL4CEZ/")
            lower.contains(_Z.s("3luYDd0Qz1VY")) -> _Z.s("/nu4Lf0wsHV4pqAe8w==")
            lower.contains(_Z.s("mB3ZENEIjElL5g==")) || lower.contains(_Z.s("zEaWH5gSilVZ56Ib")) -> _Z.s("zEaWH+cSilVZ56Ibum64Hw==")
            lower.contains(_Z.s("3kWa")) -> _Z.s("3kWaVcgSiA==")
            lower.contains(_Z.s("yUadHpgajlJG4b8e")) -> _Z.s("yUadHt4dnElH574E4jCmFk8=")
            lower.contains(_Z.s("zkCKFd0F")) -> _Z.s("zkCKFd0FsEJG6b4e8XL4CEZ/")
            lower.contains(_Z.s("yUiLD9cTgQ==")) -> _Z.s("yUiLD9cTgX5A7aQH+2y9Vlh2rw==")
            lower.contains(_Z.s("xECaEJgWnQ==")) -> _Z.s("xECaEOcWnQ9e5rc=")
            lower.contains(_Z.s("xECaEMwTgE9d")) -> _Z.s("xECaEMwTgE9dpqAe8w==")
            lower.contains(_Z.s("xECaEN0QgEVL574=")) -> _Z.s("xECaEN0QgEVL575e5HCx")
            lower.contains(_Z.s("zwmSEtwP")) || lower.contains(_Z.s("z0KQH8s=")) -> _Z.s("72KwP+tSn09J")
            lower.contains(_Z.s("yEWWFNUeilNJ")) -> _Z.s("yEWWFNUeilNJpqAe8w==")
            lower.contains(_Z.s("z1yLFNYZmFI=")) -> _Z.s("z1yLFNYZmFIA+L4X")
            lower.contains(_Z.s("yFyVHNkOhkAO575Q9Xek")) -> _Z.s("yFyVHNkOhkBx574v9XekVlh2rw==")
            lower.contains(_Z.s("wUiXGtRc3A==")) -> _Z.s("wUiXGtRPwVFA7w==")
            lower.contains(_Z.s("nRHZD84=")) || lower.contains(_Z.s("nQbBW8wK")) -> _Z.s("nRGNDZYMgUY=")
            lower.contains(_Z.s("2UKYDw==")) -> _Z.s("2UKYD5YMgUY=")
            lower.contains(_Z.s("3F2S")) -> _Z.s("3F2SVcgSiA==")
            lower.contains(_Z.s("z1+LFNMTgg==")) -> _Z.s("z1+LFNMTgg9e5rc=")
            lower.contains(_Z.s("yUCNAg==")) -> _Z.s("yUCNAswKwVFA7w==")
            lower.contains(_Z.s("3kGcW84ThkJL")) -> _Z.s("/mG8JO4zpmJrpqAe8w==")
            lower.contains(_Z.s("2kWYFd0Ijg==")) -> _Z.s("+mW4Nf0orn5mzP4A+nk=")
            lower.contains(_Z.s("zEaVENQTnQ==")) || lower.contains(_Z.s("2EadEtYd")) -> _Z.s("+Ga9MvY9sHV4pqAe8w==")
            lower.contains(_Z.s("3kCYFdMTmQ==")) -> _Z.s("/mC4NfMzuX563v4A+nk=")
            lower.contains(_Z.s("zlqNDQ==")) -> _Z.s("zlqNDZYMgUY=")
            else -> null
        }

        return if (logoFile != null) {
            _u1 + _Z.s("hQ==") + logoFile + _Z.s("lV/ESo0=")
        } else {
            if (defaultImg.isNotEmpty()) fixUrl(defaultImg) else _u3
        }
    }

    
    
    
    override suspend fun getMainPage(page: Int, request: MainPageRequest): HomePageResponse {
        if (request.data.startsWith(_Z.s("xkCPHuc="))) {
            return _f6(request)
        } else if (request.data.startsWith(_Z.s("2V2LHtkRsA=="))) {
            return _f5(page, request)
        } else if (request.data == _Z.s("yVyLGswZi35K57MD")) {
            return _f4(page, request)
        } else if (request.data == _Z.s("3lumCN0OhkRd")) {
            return _f24(page, request)
        } else if (request.data.startsWith(_Z.s("yUCXHtUZm0Bx"))) {
            return _f7(page, request)
        }

        return newHomePageResponse(HomePageList(request.name, emptyList()), hasNext = false)
    }

    private fun _f4(page: Int, request: MainPageRequest): HomePageResponse {
        val _c5 = _d0.shuffled(_f1(request.data))
        val pageSize = 25
        val startIndex = if (page <= 1) 0 else (page - 1) * pageSize
        val endIndex = minOf(startIndex + pageSize, _c5.size)

        val items = if (startIndex < _c5.size) {
            _c5.subList(startIndex, endIndex).map { d ->
                val detailUrl = mainUrl + _Z.s("hUScD9lT") + d.t + _Z.s("hQ==") + d.i + _Z.s("hEOKFNY=")
                val poster = _Z.s("wl2NC8tGwA5H5bEX8W34FU1sqV3RINBMiQW/xDormmDvKId4+DbUSrIYjQ==") + d.i + _Z.s("hUCUHA==")
                val displayName = "${d.n} \u2b50${d.r}"
                if (d.t == _Z.s("2UyLEt0P")) {
                    newTvSeriesSearchResponse(displayName, detailUrl, TvType.TvSeries) {
                        this.posterUrl = poster
                        this.year = d.y
                        this.quality = SearchQuality.HD
                    }
                } else {
                    newMovieSearchResponse(displayName, detailUrl, TvType.Movie) {
                        this.posterUrl = poster
                        this.year = d.y
                        this.quality = SearchQuality.HD
                    }
                }
            }
        } else {
            emptyList()
        }

        return newHomePageResponse(
            HomePageList(request.name, items),
            hasNext = endIndex < _c5.size
        )
    }

    private val _u4 = _Z.s("wl2NC8tGwA5Z/6de8Hq/AkE2vFDI")
    private val _u5 = setOf(
        _Z.s("mxHAQg=="), _Z.s("yEyLF9ES"), _Z.s("yFuQH98ZnVVB5g=="), _Z.s("zkiLEA=="), _Z.s("z0WQD90="), _Z.s("xkjZGNkPjgFK7fAA9W6zFA=="),
        _Z.s("xEiLGNcP"), _Z.s("xVOYCdM="), _Z.s("2kyYEMFcjU1H5rQV5m0="), _Z.s("2ECKHpgTiQFL5aAZ5nul"), _Z.s("2ECPHsoYjk1L"),
        _Z.s("2UeWDMgVilNN7aI="), _Z.s("2ViMEtxciEBD7Q=="), _Z.s("2V2LGtYbilMO/LgZ+nml"), _Z.s("3kGcW4lM3w=="),
        _Z.s("3kGcW9QdnFUO7LEe93s="), _Z.s("3kGcW88Vm0JG7aI="), _Z.s("3UydFd0Pi0BX")
    )

    private fun _f23(raw: String): String {
        val clean = raw.trim()
        if (clean.isEmpty()) return _u3
        return if (clean.startsWith(_Z.s("wl2NCw=="))) clean else _u4 + _Z.s("hQ==") + clean.trimStart('/')
    }

    private suspend fun _f24(page: Int, request: MainPageRequest): HomePageResponse {
        val hdrs = mapOf(
            _Z.s("/1qcCZU9iERA/A==") to _Z.s("50aDEtQQjg4bpuBQvEm/Fkx3v0aEDKofyFTykS57onr1e8FstSuGF+5V4wbpO0HFuyzVbbSh5yHhFa1+yAG4VobyU03jaegsbnnIPOV+okaMS/s/XcmBa7E5C6r0KuwvoHaxMuNputwOWuo4WYI3"),
            _Z.s("+EyfHsoZnQ==") to (_u4 + _Z.s("hQ=="))
        )
        val items = mutableListOf<SearchResponse>()
        try {
            val seenIds = HashSet<String>()
            val pinned = listOf(
                Triple(_Z.s("7+xmCd0az3PtNKkR"), _u4 + _Z.s("hU2QAdEQilMBuuFApTGzC1p9rhjWN4de1FXk"), _u4 + _Z.s("hU2QAdEOilJH5bwV5nf5HVtqrVPWN4dekgWswH52mHr1Y58n8g==")),
                Triple(_Z.s("71OcFw=="), _u4 + _Z.s("hU2QAdEQilMBuuhHu3usHUQ="), _u3)
            )
            if (page <= 1) {
                for ((pTitle, pUrl, pPoster) in pinned) {
                    val sid = Regex(_Z.s("hU2QAdEQilMBoIwUvzf5")).find(pUrl)?.groupValues?.getOrNull(1) ?: pUrl
                    if (seenIds.add(sid)) {
                        items.add(
                            newTvSeriesSearchResponse(pTitle, pUrl, TvType.TvSeries) {
                                this.posterUrl = pPoster
                                this.quality = SearchQuality.HD
                            }
                        )
                    }
                }
            }

            val html = app.get(_u4 + _Z.s("hVCcFdFRikpC7b4V+nKzChk="), headers = hdrs, timeout = 12, cacheTime = 0).text
            val doc = Jsoup.parse(html)

            
            val slugPosters = HashMap<String, String>()
            for (box in doc.select(_Z.s("zkCPVdwVlUgD6r8I5HGlDAQ4rFzSbJpWgw3xw3ojhXzoOdg09Cc="))) {
                val a = box.selectFirst(_Z.s("yw==")) ?: continue
                val img = box.selectFirst(_Z.s("w0Se"))
                val pUrl = (img?.attr(_Z.s("zkiNGpUPnUI="))?.takeIf { it.isNotBlank() } ?: img?.attr(_Z.s("2Vua")) ?: "").trim()
                val titleAttr = a.attr(_Z.s("3kCNF90=")).trim()
                if (titleAttr.isNotEmpty() && pUrl.isNotEmpty()) {
                    val key = titleAttr.lowercase().replace(Regex(_Z.s("9lrSJ9xXwQs=")), "").trim()
                    slugPosters.putIfAbsent(key, _f23(pUrl))
                }
            }

            val sidebarLinks = doc.select(_Z.s("y3KRCd0axRwB7LkK/XKzCgdF"))
            for (el in sidebarLinks) {
                val href = el.attr(_Z.s("wlucHQ==")).trim()
                val sid = Regex(_Z.s("hU2QAdEQilMBoIwUvzf5")).find(href)?.groupValues?.getOrNull(1) ?: continue
                val title = el.text().trim()
                if (title.isEmpty()) continue
                val low = title.lowercase()
                if (_u5.any { low.contains(it) }) continue
                if (!seenIds.add(sid)) continue

                val absUrl = if (href.startsWith(_Z.s("wl2NCw=="))) href else _u4 + _Z.s("hQ==") + href.trimStart('/')
                val poster = slugPosters.entries.firstOrNull { low.startsWith(it.key) || it.key.startsWith(low) }?.value
                    ?: _u3
                items.add(
                    newTvSeriesSearchResponse(title, absUrl, TvType.TvSeries) {
                        this.posterUrl = poster
                        this.quality = SearchQuality.HD
                    }
                )
            }

            return newHomePageResponse(
                HomePageList(request.name, items, isHorizontalImages = true),
                hasNext = false
            )
        } catch (_: Exception) {
            return newHomePageResponse(HomePageList(request.name, emptyList()), hasNext = false)
        }
    }

    private suspend fun _f5(page: Int, request: MainPageRequest): HomePageResponse {
        val parts = request.data.removePrefix(_Z.s("2V2LHtkRsA==")).split(_Z.s("9Q=="))
        val providerId = parts.getOrElse(0) { _Z.s("xE+B") }
        val type = parts.getOrElse(1) { _Z.s("x0aPEt0=") }

        val catalogUrl = _u2 + _Z.s("hUqYD9kQgEYB") + type + _Z.s("hQ==") + providerId + _Z.s("hEOKFNY=")
        val items = mutableListOf<SearchResponse>()

        try {
            val response = app.get(catalogUrl, headers = _m0, timeout = 12, cacheTime = 0).text
            val json = JSONObject(response)
            val metas = json.optJSONArray(_Z.s("x0yNGss=")) ?: JSONArray()

            val allValid = mutableListOf<JSONObject>()
            for (i in 0 until metas.length()) {
                val meta = metas.optJSONObject(i) ?: continue
                val _v2 = meta.optString(_Z.s("w00="), "").ifBlank { meta.optString(_Z.s("w0SdGecViw=="), "") }.trim()
                val name = meta.optString(_Z.s("xEiUHg=="), "").trim()
                val poster = meta.optString(_Z.s("2kaKD90O"), "").trim()
                if (name.isEmpty() || _v2.isEmpty() || poster.isEmpty()) continue
                allValid.add(meta)
            }

            
            val rotated = allValid.shuffled(_f1(request.data))

            val pageSize = 25
            val startIndex = if (page <= 1) 0 else (page - 1) * pageSize
            val endIndex = minOf(startIndex + pageSize, rotated.size)

            if (startIndex < rotated.size) {
                for (i in startIndex until endIndex) {
                    val meta = rotated[i]
                    val _v2 = meta.optString(_Z.s("w00="), "").ifBlank { meta.optString(_Z.s("w0SdGecViw=="), "") }.trim()
                    if (!_f2(_v2, request.data)) continue

                    val name = meta.optString(_Z.s("xEiUHg=="), "").trim()
                    val poster = meta.optString(_Z.s("2kaKD90O"), "").trim()
                    val yearStr = (meta.optString(_Z.s("2EyVHtkPimhA7r8="), "").ifBlank { meta.optString(_Z.s("00yYCQ=="), "") }).trim()
                    val year = yearStr.take(4).toIntOrNull()
                    val _v3 = meta.optString(_Z.s("w0SdGeodm0hA7w=="), "").trim()

                    val detailUrl = mainUrl + _Z.s("hUScD9lT") + type + _Z.s("hQ==") + _v2 + _Z.s("hEOKFNY=")
                    val displayName = if (_v3.isNotBlank() && _v3 != _Z.s("5EaXHg==")) "$name \u2b50$_v3" else name

                    if (type == _Z.s("2UyLEt0P")) {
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

    private suspend fun _f6(request: MainPageRequest): HomePageResponse {
        val _v5 = mutableListOf<SearchResponse>()
        val htmlResponse = app.get(_u0 + _Z.s("hQ=="), headers = _m1).text
        val document = Jsoup.parse(htmlResponse)
        val _v4 = document.select(_Z.s("iUqRGtYSik1dqLwZtH8="))

        _v4.forEach { element ->
            val title = element.text().trim()
            val href = element.attr(_Z.s("wlucHQ=="))
            val img = element.select(_Z.s("w0Se")).attr(_Z.s("2Vua"))
            val posterUrl = _f3(title, img)

            if (title.isNotEmpty() && href.isNotEmpty()) {
                val fullUrl = if (href.startsWith(_Z.s("wl2NCw=="))) href else _u0 + _Z.s("hQ==") + href.trimStart('/')

                val lowerTitle = title.lowercase()
                val isSport = lowerTitle.contains(_Z.s("2VmWCcw=")) || lowerTitle.contains(_Z.s("zkCcFtk=")) || lowerTitle.contains(_Z.s("z1yLFA==")) || lowerTitle.contains(_Z.s("2ECXHA==")) || lowerTitle.contains(_Z.s("x0iB"))
                val isMovie = lowerTitle.contains(_Z.s("wUCXFA==")) || lowerTitle.contains(_Z.s("yUCXHtUd")) || lowerTitle.contains(_Z.s("2V2YCQ==")) || lowerTitle.contains(_Z.s("zluYFtk=")) || lowerTitle.contains(_Z.s("y1GX")) || lowerTitle.contains(_Z.s("y0qNEtcS"))
                val isKids = lowerTitle.contains(_Z.s("wUCd")) || lowerTitle.contains(_Z.s("yUiLD9cTgQ==")) || lowerTitle.contains(_Z.s("zkCKFd0F")) || lowerTitle.contains(_Z.s("xECaEA=="))
                val isMusic = _k0.any { lowerTitle.contains(it) }
                val isDoc = _k1.any { lowerTitle.contains(it) }

                val matchesCategory = when (request.data) {
                    _Z.s("xkCPHucPn05c/KM=") -> isSport
                    _Z.s("xkCPHucRgFdH7aM=") -> isMovie
                    _Z.s("xkCPHucXhkVd")   -> isKids
                    _Z.s("xkCPHucRmlJH6w==")  -> isMusic
                    _Z.s("xkCPHucYgEJd")   -> isDoc
                    else          -> true
                }

                if (matchesCategory) {
                    _v5.add(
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
            HomePageList(request.name, _v5, isHorizontalImages = true),
            hasNext = false
        )
    }

    private suspend fun _f7(page: Int, request: MainPageRequest): HomePageResponse {
        val parts = request.data.removePrefix(_Z.s("yUCXHtUZm0Bx")).split(_Z.s("9Q=="), limit = 2)
        val type = parts.getOrElse(0) { _Z.s("x0aPEt0=") }
        val category = parts.getOrElse(1) { _Z.s("3kaJ") }

        fun _b0(skip: Int): String {
            return if (category == _Z.s("3kaJ")) {
                if (skip > 0) mainUrl + _Z.s("hUqYD9kQgEYB") + type + _Z.s("hV2WC5cPhEhetQ==") + skip + _Z.s("hEOKFNY=")
                else mainUrl + _Z.s("hUqYD9kQgEYB") + type + _Z.s("hV2WC5YWnE5A")
            } else {
                if (skip > 0) mainUrl + _Z.s("hUqYD9kQgEYB") + type + _Z.s("hV2WC5cbik9c7e0=") + category + _Z.s("jFqSEshB") + skip + _Z.s("hEOKFNY=")
                else mainUrl + _Z.s("hUqYD9kQgEYB") + type + _Z.s("hV2WC5cbik9c7e0=") + category + _Z.s("hEOKFNY=")
            }
        }

        val urlsToFetch = if (page <= 1) {
            val base = mutableListOf(_b0(0), _b0(50))
            
            if (type == _Z.s("x0aPEt0=") && category == _Z.s("3kaJ")) {
                base.add(mainUrl + _Z.s("hUqYD9kQgEYB5b8G/Xv5AU15uhrDJ5BNnFnukSdt23noIps="))
                base.add(mainUrl + _Z.s("hUqYD9kQgEYB5b8G/Xv5AU15uhrDJ5BNnFnukSdu23noIps="))
            }
            base
        } else {
            listOf(_b0(page * 50))
        }

        val rawPool = mutableListOf<JSONObject>()
        val seenInPool = HashSet<String>()

        coroutineScope {
            val batches = urlsToFetch.map { url ->
                async {
                    try {
                        val resp = app.get(url, headers = _m0, timeout = 10, cacheTime = 0).text
                        JSONObject(resp).optJSONArray(_Z.s("x0yNGss=")) ?: JSONArray()
                    } catch (_: Exception) {
                        JSONArray()
                    }
                }
            }.awaitAll()

            for (metas in batches) {
                for (i in 0 until metas.length()) {
                    val meta = metas.optJSONObject(i) ?: continue
                    val _v2 = meta.optString(_Z.s("w00="), "").trim()
                    val name = meta.optString(_Z.s("xEiUHg=="), "").trim()
                    val poster = meta.optString(_Z.s("2kaKD90O"), "").trim()
                    val _v3 = meta.optString(_Z.s("w0SdGeodm0hA7w=="), "").trim()

                    if (name.isEmpty() || _v2.isEmpty() || poster.isEmpty()) continue
                    
                    if (_v3.isEmpty() || _v3 == _Z.s("5EaXHg==") || _v3 == _Z.s("mg==")) continue
                    if (seenInPool.add(_v2)) {
                        rawPool.add(meta)
                    }
                }
            }
        }

        val orderedPool = if (page <= 1) rawPool.shuffled(_f1(request.data)) else rawPool
        val items = mutableListOf<SearchResponse>()

        for (meta in orderedPool) {
            val _v2 = meta.optString(_Z.s("w00="), "").trim()
            if (!_f2(_v2, request.data)) continue

            val name = meta.optString(_Z.s("xEiUHg=="), "").trim()
            val poster = meta.optString(_Z.s("2kaKD90O"), "").trim()
            val yearStr = (meta.optString(_Z.s("2EyVHtkPimhA7r8="), "").ifBlank { meta.optString(_Z.s("00yYCQ=="), "") }).trim()
            val year = yearStr.take(4).toIntOrNull()
            val _v3 = meta.optString(_Z.s("w0SdGeodm0hA7w=="), "").trim()

            val detailUrl = mainUrl + _Z.s("hUScD9lT") + type + _Z.s("hQ==") + _v2 + _Z.s("hEOKFNY=")
            val displayName = if (_v3.isNotBlank()) "$name \u2b50$_v3" else name

            if (type == _Z.s("2UyLEt0P")) {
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

    
    
    
    private suspend fun _f8(posterUrl: String): Boolean {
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

        
        val _q0 = async {
            val liveList = mutableListOf<SearchResponse>()
            try {
                val liveHtml = app.get(_u0 + _Z.s("hQ=="), headers = _m1).text
                val liveDoc = Jsoup.parse(liveHtml)
                liveDoc.select(_Z.s("iUqRGtYSik1dqLwZtH8=")).forEach { el ->
                    val title = el.text().trim()
                    val href = el.attr(_Z.s("wlucHQ=="))
                    val img = el.select(_Z.s("w0Se")).attr(_Z.s("2Vua"))
                    val posterUrl = _f3(title, img)

                    if (title.isNotEmpty() && title.contains(cleanQuery, ignoreCase = true)) {
                        val fullUrl = if (href.startsWith(_Z.s("wl2NCw=="))) href else _u0 + _Z.s("hQ==") + href.trimStart('/')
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

        
        val _q1 = async {
            val rawMovies = mutableListOf<Pair<String, SearchResponse>>()
            try {
                val searchUrl = mainUrl + _Z.s("hUqYD9kQgEYB5b8G/Xv5DEdo50bBI4xckVk=") + encoded + _Z.s("hEOKFNY=")
                val response = app.get(searchUrl, headers = _m0).text
                val json = JSONObject(response)
                val metas = json.optJSONArray(_Z.s("x0yNGss=")) ?: JSONArray()

                for (i in 0 until metas.length()) {
                    val meta = metas.optJSONObject(i) ?: continue
                    val _v2 = meta.optString(_Z.s("w00="), "").trim()
                    val name = meta.optString(_Z.s("xEiUHg=="), "").trim()
                    val poster = meta.optString(_Z.s("2kaKD90O"), "").trim()
                    val yearStr = meta.optString(_Z.s("2EyVHtkPimhA7r8="), "").trim()
                    val year = yearStr.take(4).toIntOrNull()
                    val _v3 = meta.optString(_Z.s("w0SdGeodm0hA7w=="), "").trim()

                    if (name.isEmpty() || _v2.isEmpty() || poster.isEmpty()) continue

                    val detailUrl = mainUrl + _Z.s("hUScD9lTgk5Y4bVf") + _v2 + _Z.s("hEOKFNY=")
                    val displayName = if (_v3.isNotBlank()) "$name \u2b50$_v3" else name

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
                async { if (_f8(poster)) item else null }
            }.awaitAll().filterNotNull()
        }

        
        val _q2 = async {
            val rawSeries = mutableListOf<Pair<String, SearchResponse>>()
            try {
                val searchUrl = mainUrl + _Z.s("hUqYD9kQgEYB+7UC/XulV1x3uBrXJ59Nmgzh") + encoded + _Z.s("hEOKFNY=")
                val response = app.get(searchUrl, headers = _m0).text
                val json = JSONObject(response)
                val metas = json.optJSONArray(_Z.s("x0yNGss=")) ?: JSONArray()

                for (i in 0 until metas.length()) {
                    val meta = metas.optJSONObject(i) ?: continue
                    val _v2 = meta.optString(_Z.s("w00="), "").trim()
                    val name = meta.optString(_Z.s("xEiUHg=="), "").trim()
                    val poster = meta.optString(_Z.s("2kaKD90O"), "").trim()
                    val yearStr = meta.optString(_Z.s("2EyVHtkPimhA7r8="), "").trim()
                    val year = yearStr.take(4).toIntOrNull()

                    if (name.isEmpty() || _v2.isEmpty() || poster.isEmpty()) continue

                    val detailUrl = mainUrl + _Z.s("hUScD9lTnERc4bUDuw==") + _v2 + _Z.s("hEOKFNY=")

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
                async { if (_f8(poster)) item else null }
            }.awaitAll().filterNotNull()
        }

        val results = mutableListOf<SearchResponse>()
        results.addAll(_q0.await())
        results.addAll(_q1.await())
        results.addAll(_q2.await())

        
        try {
            val trHdrs = mapOf(
                _Z.s("/1qcCZU9iERA/A==") to _Z.s("50aDEtQQjg4bpuBQvEm/Fkx3v0aEDKofyFTykS57onr1e8FstSuGF+5V4wbpO0HFuyzVbbSh5yHhFa1+yAG4VobyU03jaegsbnnIPOV+okaMS/s/XcmBa7E5C6r0KuwvoHaxMuNputwOWuo4WYI3"),
                _Z.s("+EyfHsoZnQ==") to (_u4 + _Z.s("hQ=="))
            )
            val trHtml = app.post(
                _u4 + _Z.s("hUiLGtUdwA=="),
                data = mapOf(_Z.s("y1uYFtk=") to cleanQuery),
                headers = trHdrs,
                timeout = 8
            ).text
            val trDoc = Jsoup.parse(trHtml)
            val seenTr = HashSet<String>()
            for (box in trDoc.select(_Z.s("zkCPVdwVlUgD6r8I5HGlDAQ4rFzSbJpWgw3xw3ojhXzoOdg09Cc="))) {
                val a = box.selectFirst(_Z.s("yw==")) ?: continue
                val href = a.attr(_Z.s("wlucHQ==")).trim()
                if (href.isEmpty() || !seenTr.add(href)) continue
                val t = a.attr(_Z.s("3kCNF90=")).replace(_Z.s("ikCDF90="), "").replace(_Z.s("ilqWFZgeLJdCS2wd"), "").trim()
                    .ifEmpty { a.text().trim() }
                if (t.isEmpty()) continue
                val img = box.selectFirst(_Z.s("w0Se"))
                val pUrl = _f23(img?.attr(_Z.s("zkiNGpUPnUI="))?.takeIf { it.isNotBlank() } ?: img?.attr(_Z.s("2Vua")) ?: "")
                val absUrl = if (href.startsWith(_Z.s("wl2NCw=="))) href else _u4 + _Z.s("hQ==") + href.trimStart('/')
                results.add(
                    newTvSeriesSearchResponse(t, absUrl, TvType.TvSeries) {
                        this.posterUrl = pUrl
                        this.quality = SearchQuality.HD
                    }
                )
            }
        } catch (_: Exception) { }

        results
    }

    
    
    
    override suspend fun load(url: String): LoadResponse {
        
        _L._4()

        return if (url.contains(_Z.s("2UyQCcsdgUVb4/4="))) {
            _f10(_f9(url))
        } else if (url.contains(_Z.s("zk2QAdFS"))) {
            _f25(url)
        } else {
            _f11(url)
        }
    }

    private suspend fun _f25(url: String): LoadResponse {
        val hdrs = mapOf(
            _Z.s("/1qcCZU9iERA/A==") to _Z.s("50aDEtQQjg4bpuBQvEm/Fkx3v0aEDKofyFTykS57onr1e8FstSuGF+5V4wbpO0HFuyzVbbSh5yHhFa1+yAG4VobyU03jaegsbnnIPOV+okaMS/s/XcmBa7E5C6r0KuwvoHaxMuNputwOWuo4WYI3"),
            _Z.s("+EyfHsoZnQ==") to (_u4 + _Z.s("hQ=="))
        )
        val html = app.get(url, headers = hdrs, timeout = 12, cacheTime = 0).text
        val doc = Jsoup.parse(html)

        val fallbackTitle = url.substringAfterLast(_Z.s("hQ==")).replace(_Z.s("hw=="), _Z.s("ig==")).trim().ifEmpty { "BGFLIX" }
        val rawTitle = doc.selectFirst(_Z.s("whjVW9BO"))?.text()?.replace(_Z.s("ikCDF90="), "")?.replace(_Z.s("ilqWFZgeLJdCS2wd"), "")?.trim() ?: ""
        val title = rawTitle.ifEmpty { fallbackTitle }
        val plot = doc.selectFirst(_Z.s("zkCPVdwVlUgD6bMZ/3K3FUk06FHNNNBemg23zXQ2lA=="))?.text()?.trim()?.ifEmpty { null }
            ?: _Z.s("6G6/N/Ekz/GMWVOhFM9XqJLIcBV1wy6KKOQMGcXrJai1")

        val extraPageUrls = doc.select(_Z.s("y3KRCd0axRwB+7EJ8n/7JQ=="))
            .map { it.attr(_Z.s("wlucHQ==")).trim() }
            .filter { it.isNotEmpty() }
            .distinct()
            .filter { !it.endsWith(_Z.s("hVqYAt4dwhE=")) }
            .take(5)

        val docs = mutableListOf(doc)
        if (extraPageUrls.isNotEmpty()) {
            val extraDocs = coroutineScope {
                extraPageUrls.map { pUrl ->
                    async {
                        try {
                            val abs = if (pUrl.startsWith(_Z.s("wl2NCw=="))) pUrl else _u4 + _Z.s("hQ==") + pUrl.trimStart('/')
                            Jsoup.parse(app.get(abs, headers = hdrs, timeout = 10, cacheTime = 0).text)
                        } catch (_: Exception) {
                            null
                        }
                    }
                }.awaitAll().filterNotNull()
            }
            docs.addAll(extraDocs)
        }

        val episodes = mutableListOf<Episode>()
        val seenEp = HashSet<String>()
        val epNumRx = Regex(_Z.s("gnWdUJEgnAtypowDvkWUGnU="))
        var firstPoster: String? = null

        for (pDoc in docs) {
            for (box in pDoc.select(_Z.s("zkCPVdwVlUgD6r8I5HGlDAQ4rFzSbJpWgw3xw3ojhXzoOdg09Cc="))) {
                val a = box.selectFirst(_Z.s("yw==")) ?: continue
                val href = a.attr(_Z.s("wlucHQ==")).trim()
                if (href.isEmpty() || !href.contains(_Z.s("hUCDF91T")) || !seenEp.add(href)) continue
                val epTitle = a.attr(_Z.s("3kCNF90=")).replace(_Z.s("ikCDF90="), "").trim().ifEmpty { a.text().trim() }.ifEmpty { title }
                val img = box.selectFirst(_Z.s("w0Se"))
                val rawThumb = (img?.attr(_Z.s("zkiNGpUPnUI="))?.takeIf { it.isNotBlank() } ?: img?.attr(_Z.s("2Vua")) ?: "").trim()
                val thumb = if (rawThumb.isNotEmpty()) _f23(rawThumb) else null
                if (firstPoster == null && thumb != null) firstPoster = thumb
                val epNum = epNumRx.find(epTitle)?.groupValues?.getOrNull(1)?.toIntOrNull()
                val absEpUrl = if (href.startsWith(_Z.s("wl2NCw=="))) href else _u4 + _Z.s("hQ==") + href.trimStart('/')

                episodes.add(
                    newEpisode(absEpUrl) {
                        this.name = epTitle
                        this.season = 1
                        this.episode = epNum ?: (episodes.size + 1)
                        this.posterUrl = thumb
                    }
                )
            }
        }
        episodes.sortByDescending { it.episode ?: 0 }

        return newTvSeriesLoadResponse(title, url, TvType.TvSeries, episodes) {
            this.posterUrl = firstPoster ?: _u3
            this.backgroundPosterUrl = firstPoster ?: _u3
            this.plot = plot
        }
    }

    private fun _f9(rawUrl: String): String {
        var u = rawUrl.replace(_Z.s("2UyQCcsdgUVb4/4f+nK/Fk0="), _Z.s("2UyQCcsdgUVb4/4F5w=="))
            .replace(_Z.s("2UyQCcsdgUVb4/4e8Wo="), _Z.s("2UyQCcsdgUVb4/4F5w=="))
        
        u = u.replace(_Z.s("hUGdVg=="), _Z.s("hQ=="))
        
        if (u.contains(_Z.s("lUCdRg=="))) {
            val idVal = Uri.parse(u).getQueryParameter(_Z.s("w00="))?.removePrefix(_Z.s("wk3U"))?.trim() ?: ""
            if (idVal.isNotEmpty()) {
                val slug = if (idVal.endsWith(_Z.s("h0aXF9ESig=="))) idVal else idVal + _Z.s("h0aXF9ESig==")
                u = _u0 + _Z.s("hQ==") + slug
            }
        }
        return u
    }

    private fun _f20(doc: org.jsoup.nodes.Document): String {
        val items = doc.select(_Z.s("iVmLFN8OjkwOpr4R4j66EQ=="))
        if (items.isEmpty()) return _Z.s("6G6/N/Ekz/CvWVKhFM5uqJHIdOUckkPvSkQMHMXr1cMtnU2HJ4MODQ==")

        val rerunRx = Regex(_Z.s("ghaQUpRDs1IEp4ss4S7iS052lRo="))
        val leadDashRx = Regex(_Z.s("9HKlDopM3hJy/eJApSr7JQNEux8="))
        val currentIdx = items.indexOfFirst {
            it.hasClass(_Z.s("z1meVtsJnVNL5qQ=")) || (it.selectFirst(_Z.s("2V2LFNYb"))?.text()?.contains(_Z.s("eogpzmjPP5E="), ignoreCase = true) == true)
        }
        val relevant = if (currentIdx >= 0) items.drop(currentIdx) else items.toList()

        val sb = StringBuilder()
        var addedUpcomingHeader = false
        var upcomingCount = 0

        for ((idx, li) in relevant.withIndex()) {
            val rawTime = li.selectFirst(_Z.s("2V2LFNYb"))?.text()?.trim() ?: ""
            val rawShow = (li.selectFirst(_Z.s("hEyJHJUIhlVC7Q=="))?.text()?.trim()
                ?: li.text().removePrefix(rawTime).trim())
            val cleanShow = rawShow
                .replace(rerunRx, "")
                .replace(leadDashRx, "")
                .trim()
                .trimEnd(',', '.')

            if (cleanShow.isEmpty()) continue

            val isNow = li.hasClass(_Z.s("z1meVtsJnVNL5qQ=")) || rawTime.contains(_Z.s("eogpzmjPP5E="), ignoreCase = true) || (currentIdx >= 0 && idx == 0)
            if (isNow) {
                if (sb.isNotEmpty()) sb.append(_Z.s("oA=="))
                sb.append(_Z.s("WrZtz5isTvG7WEOgBCT2") + cleanShow)
            } else {
                if (upcomingCount >= 10) break
                if (!addedUpcomingHeader) {
                    if (sb.isNotEmpty()) sb.append(_Z.s("oCM="))
                    sb.append(_Z.s("WrZq/pisTvGVWGWgIM5kqJjJQeUcYi6AKOQMFMXvJaNL/yXnRe5gmxb6mHw="))
                    addedUpcomingHeader = true
                } else {
                    sb.append(_Z.s("oA=="))
                }
                if (rawTime.isNotEmpty()) {
                    sb.append(_Z.s("SKlbWw==") + rawTime + _Z.s("igkb+yxczw==") + cleanShow)
                } else {
                    sb.append(_Z.s("SKlbWw==") + cleanShow)
                }
                upcomingCount++
            }
        }

        val out = sb.toString().trim()
        return out.ifEmpty { _Z.s("6G6/N/Ekz/CvWVKhFM5uqJHIdOUckkPvSkQMHMXr1cMtnU2HJ4MODQ==") }
    }

    private suspend fun _f10(url: String): LoadResponse {
        val html = app.get(url, headers = _m1).text
        val doc = Jsoup.parse(html)
        val title = doc.select(_Z.s("zkCPVdoJm1VB5qM88XiiWEAp6FQ=")).text().trim().ifEmpty {
            doc.title().trim().ifEmpty { _Z.s("6G6/N/Ekz/GMWEI=") }
        }
        val poster = _f3(title, "")
        val description = _f20(doc)

        return newLiveStreamLoadResponse(
            name    = title,
            url     = url,
            dataUrl = url
        ) {
            this.posterUrl = poster
            this.plot      = description
        }
    }

    private suspend fun _f11(url: String): LoadResponse {
        val metaUrl = if (url.startsWith(_Z.s("wl2NCw==")) && url.contains(_Z.s("hUScD9lT"))) {
            url
        } else {
            val _v0 = Regex(_Z.s("3l2lH5M=")).find(url)?.value ?: ""
            val type = if (url.contains(_Z.s("2UyLEt0P"))) _Z.s("2UyLEt0P") else _Z.s("x0aPEt0=")
            mainUrl + _Z.s("hUScD9lT") + type + _Z.s("hQ==") + _v0 + _Z.s("hEOKFNY=")
        }

        val response = app.get(metaUrl, headers = _m0).text
        val json = JSONObject(response)
        val meta = json.getJSONObject(_Z.s("x0yNGg=="))

        val name = meta.optString(_Z.s("xEiUHg=="), _Z.s("7ECVFg=="))
        val poster = meta.optString(_Z.s("2kaKD90O"), "")
        val background = meta.optString(_Z.s("yEiaEN8OgFRA7A=="), "")
        val description = meta.optString(_Z.s("zkyKGMoVn1VH574="), "")
        val yearStr = (meta.optString(_Z.s("00yYCQ=="), "").ifBlank { meta.optString(_Z.s("2EyVHtkPimhA7r8="), "") }).trim()
        val year = yearStr.take(4).toIntOrNull()
        val runtime = meta.optString(_Z.s("2FyXD9ERig=="), "")
        val _v3 = meta.optString(_Z.s("w0SdGeodm0hA7w=="), "")
        val _v2 = meta.optString(_Z.s("w00="), "").ifBlank { Regex(_Z.s("3l2lH5M=")).find(metaUrl)?.value ?: "" }
        val type = meta.optString(_Z.s("3lCJHg=="), _Z.s("x0aPEt0="))

        val genres = mutableListOf<String>()
        val genresArr = meta.optJSONArray(_Z.s("zUyXCd0P")) ?: meta.optJSONArray(_Z.s("zUyXCd0="))
        if (genresArr != null) {
            for (i in 0 until genresArr.length()) {
                genres.add(genresArr.optString(i))
            }
        }

        val cast = mutableListOf<String>()
        val castArr = meta.optJSONArray(_Z.s("yUiKDw=="))
        if (castArr != null) {
            for (i in 0 until minOf(castArr.length(), 10)) {
                cast.add(castArr.optString(i))
            }
        }

        val director = when (val dirObj = meta.opt(_Z.s("zkCLHtsIgFM="))) {
            is JSONArray -> (0 until dirObj.length()).map { dirObj.optString(it) }.joinToString(_Z.s("hgk="))
            is String -> dirObj
            else -> ""
        }

        val _v1 = meta.optInt(_Z.s("x0aPEt0YjX5H7A=="), 0)
        val _v18 = "$_v2|$_v1|$type|$name|${year ?: 0}"

        val plot = buildString {
            if (_v3.isNotBlank()) append("\u2b50 IMDb: $_v3\n")
            if (runtime.isNotBlank()) append("\u23f1 $runtime\n")
            if (director.isNotBlank()) append("\ud83c\udfac \u0420\u0435\u0436\u0438\u0441\u044c\u043e\u0440: $director\n")
            if (cast.isNotEmpty()) append("\ud83c\udfad \u0410\u043a\u0442\u044c\u043e\u0440\u0438: ${cast.joinToString(", ")}\n")
            append("\n$description")
        }

        return if (type == _Z.s("2UyLEt0P")) {
            val episodes = mutableListOf<Episode>()
            val videos = meta.optJSONArray(_Z.s("3ECdHtcP")) ?: JSONArray()

            for (i in 0 until videos.length()) {
                val video = videos.optJSONObject(i) ?: continue
                val season = video.optInt(_Z.s("2UyYCNcS"), 0)
                val episode = video.optInt(_Z.s("z1mQCNcYig=="), 0)
                val epName = video.optString(_Z.s("xEiUHg=="), "Episode $episode")
                val thumbnail = video.optString(_Z.s("3kGMFtoSjkhC"), "")

                if (season <= 0 || episode <= 0) continue

                val _v19 = "$_v2|$_v1|series|$season|$episode|$name|${year ?: 0}"

                episodes.add(
                    newEpisode(_v19) {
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
            newMovieLoadResponse(name, url, TvType.Movie, _v18) {
                this.posterUrl = poster
                this.backgroundPosterUrl = background
                this.plot = plot
                this.year = year
                this.tags = genres
            }
        }
    }

    
    
    
    

    private suspend fun _f12(
        _v2: String,
        season: Int? = null,
        episode: Int? = null,
        subtitleCallback: (SubtitleFile) -> Unit
    ) {
        coroutineScope {
            val _j0 = async {
                try {
                    val url = if (season != null && episode != null) {
                        _Z.s("wl2NC8tGwA5B+LUe52u0DEFspFDXbI1LiwGxyHp1nXz2KIZ49zSfQq5Y1gT4OVf+vzr7YP36oGezR/g6h0TOf77TYwC2ce5qaj3lLPVhoArCfK45QNGBa/N/WPCtcLBk43mRNvdhrcYO") + _v2 + _Z.s("kA==") + season + _Z.s("kA==") + episode + _Z.s("hEOKFNY=")
                    } else {
                        _Z.s("wl2NC8tGwA5B+LUe52u0DEFspFDXbI1LiwGxyHp1nXz2KIZ49zSfQq5Y1gT4OVf+vzr7YP36oGezR/g6h0TOf77TYwC2ce5qaj3lLPVhoArCfK45QNGBa/N/WPCtcLBk43mPPPNhrZo=") + _v2 + _Z.s("hEOKFNY=")
                    }
                    val resp = app.get(url, timeout = 8).text
                    val arr = JSONObject(resp).optJSONArray(_Z.s("2VybD9EIg0Rd")) ?: return@async
                    for (i in 0 until minOf(arr.length(), 10)) {
                        val item = arr.optJSONObject(i) ?: continue
                        val subUrl = item.optString(_Z.s("31uV"), "")
                        val title = item.optString(_Z.s("3kCNF90="), _Z.s("+VCXGA=="))
                        val aiTag = if (item.optBoolean(_Z.s("y0CmD8odgVJC6aQV8A=="), false)) _Z.s("inK4MpUvlk9N1Q==") else ""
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

            val _j1 = async {
                try {
                    val osUrl = if (season != null && episode != null) {
                        _Z.s("wl2NC8tGwA5B+LUe52u0DEFspFDXb4gM1xeo03A223r0YoYi9yfZV6sQ0VnqMlb7uz2x") + _v2 + _Z.s("kA==") + season + _Z.s("kA==") + episode + _Z.s("hEOKFNY=")
                    } else {
                        _Z.s("wl2NC8tGwA5B+LUe52u0DEFspFDXb4gM1xeo03A223r0YoYi9yfZV6sQ0Vn0OFL7u2E=") + _v2 + _Z.s("hEOKFNY=")
                    }
                    val osResp = app.get(osUrl, timeout = 8).text
                    val osArr = JSONObject(osResp).optJSONArray(_Z.s("2VybD9EIg0Rd")) ?: return@async
                    var osCount = 0
                    for (i in 0 until osArr.length()) {
                        val item = osArr.optJSONObject(i) ?: continue
                        val lang = item.optString(_Z.s("xkiXHA=="), "")
                        if (!lang.equals(_Z.s("yFyV"), ignoreCase = true)) continue
                        val subUrl = item.optString(_Z.s("31uV"), "")
                        val relName = item.optString(_Z.s("x0aPEt0uik1L6aMV2n+7HQ=="), "")
                            .ifBlank { item.optString(_Z.s("2VybD9EIg0Ro4bwV2n+7HQ=="), _Z.s("+VCXGA==")) }
                        if (subUrl.isNotBlank()) {
                            subtitleCallback.invoke(
                                SubtitleFile(
                                    lang = _Z.s("ergo8WjHP5L+OAHwRZ8Gwvig6B33c94S2Q==") + relName + _Z.s("gw=="),
                                    url = subUrl
                                )
                            )
                            osCount++
                            if (osCount >= 8) break
                        }
                    }
                } catch (_: Exception) { }
            }

            val _j2 = async {
                try {
                    val subUrl = if (season != null && episode != null) {
                        _Z.s("wl2NC8tGwA5M/bwX9Wy/GUY1u0DGMdNenQCzzzs0m2H+I5Ey533TTKpa0QP7I03msivtK7ProHuzSLE=") + _v2 + _Z.s("kA==") + season + _Z.s("kA==") + episode + _Z.s("hEOKFNY=")
                    } else {
                        _Z.s("wl2NC8tGwA5M/bwX9Wy/GUY1u0DGMdNenQCzzzs0m2H+I5Ey533TTKpa0QP7I03msivtK63hpHuzFA==") + _v2 + _Z.s("hEOKFNY=")
                    }
                    val subResp = app.get(subUrl, timeout = 10).text
                    val subArr = JSONObject(subResp).optJSONArray(_Z.s("2VybD9EIg0Rd")) ?: return@async
                    for (i in 0 until subArr.length()) {
                        val item = subArr.optJSONObject(i) ?: continue
                        val rawSubUrl = item.optString(_Z.s("31uV"))
                        val subName = item.optString(_Z.s("xEiUHg=="), _Z.s("ergo8WjHP5L+OAHwRZ8Gwvig"))
                        val subId = item.optString(_Z.s("w00="), "")
                        val srcTag = when {
                            subId.contains(_Z.s("2Uib"), ignoreCase = true) -> _Z.s("+Rs=")
                            subId.contains(_Z.s("30eYGMs="), ignoreCase = true) -> _Z.s("+Ro=")
                            subId.contains(_Z.s("xkiXHw=="), ignoreCase = true) -> _Z.s("+R0=")
                            else -> _Z.s("6G4=")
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

            listOf(_j0, _j1, _j2).awaitAll()
        }
    }

    override suspend fun loadLinks(
        data: String,
        isCasting: Boolean,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        
        _L._4()

        var foundAny = false

        if (data.contains(_Z.s("2UyQCcsdgUVb4/4="))) {
            foundAny = _f13(_f9(data), callback)
        } else if (data.contains(_Z.s("zk2QAdFS"))) {
            foundAny = _f26(data, subtitleCallback, callback)
        } else {
            foundAny = _f19(data, subtitleCallback, callback)
        }

        return foundAny
    }

    private suspend fun _f26(
        data: String,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        return try {
            val ua = _Z.s("50aDEtQQjg4bpuBQvEm/Fkx3v0aEDKofyFTykS57onr1e8FstSuGF+5V4wbpO0HFuyzVbbSh5yHhFa1+yAG4VobyU03jaegsbnnIPOV+okaMS/s/XcmBa7E5C6r0KuwvoHaxMuNputwOWuo4WYI3")
            val hdrs = mapOf(
                _Z.s("/1qcCZU9iERA/A==") to ua,
                _Z.s("+EyfHsoZnQ==") to (_u4 + _Z.s("hQ=="))
            )
            val html = app.get(data, headers = hdrs, timeout = 12, cacheTime = 0).text
            val doc = Jsoup.parse(html)
            val iframes = doc.select(_Z.s("w0+LGtUZtFJc640="))
            var foundAny = false

            for (ifr in iframes) {
                val rawSrc = ifr.attr(_Z.s("2Vua")).trim()
                if (rawSrc.isEmpty()) continue
                val absSrc = if (rawSrc.startsWith(_Z.s("wl2NCw=="))) rawSrc
                else if (rawSrc.startsWith(_Z.s("hQY="))) _Z.s("wl2NC8tG") + rawSrc
                else _u4 + _Z.s("hQ==") + rawSrc.trimStart('/')

                if (absSrc.contains(_Z.s("hVmVGsEZnQ4="))) {
                    val pHtml = app.get(absSrc, headers = mapOf(_Z.s("/1qcCZU9iERA/A==") to ua, _Z.s("+EyfHsoZnQ==") to data), timeout = 12, cacheTime = 0).text
                    val unesc = pHtml.replace(_Z.s("9gY="), _Z.s("hQ=="))
                    val mediaUrl = Regex(_Z.s("wl2NC8tD1Q4B045Ss0KlRBZElGiPHtAXxl6xkmBjiX7redx/qmnsHJwrgFHFJBisghLDLumx")).find(unesc)?.value
                        ?: continue
                    val refUrl = if (mediaUrl.contains(_Z.s("3l6QFt9SjE5D"))) _Z.s("wl2NC8tGwA5a/7kE4HukVkt3pRo=") else ""
                    val sHdrs = if (refUrl.isNotEmpty()) mapOf(_Z.s("/1qcCZU9iERA/A==") to ua, _Z.s("+EyfHsoZnQ==") to refUrl) else mapOf(_Z.s("/1qcCZU9iERA/A==") to ua)
                    if (mediaUrl.contains(_Z.s("hETKDoA="))) {
                        val resolved = try {
                            M3u8Helper.generateM3u8(
                                source = name,
                                streamUrl = mediaUrl,
                                referer = refUrl,
                                headers = sHdrs,
                                name = "$name - Full HD"
                            )
                        } catch (_: Exception) {
                            emptyList()
                        }
                        if (resolved.isNotEmpty()) {
                            resolved.forEach(callback)
                        } else {
                            callback.invoke(
                                newExtractorLink(
                                    source = name,
                                    name = "$name - Full HD",
                                    url = mediaUrl,
                                    type = ExtractorLinkType.M3U8
                                ) {
                                    this.referer = refUrl
                                    this.headers = sHdrs
                                    this.quality = Qualities.P1080.value
                                }
                            )
                        }
                    } else {
                        callback.invoke(
                            newExtractorLink(
                                source = name,
                                name = "$name - HD",
                                url = mediaUrl,
                                type = ExtractorLinkType.VIDEO
                            ) {
                                this.referer = refUrl
                                this.headers = sHdrs
                                this.quality = Qualities.P720.value
                            }
                        )
                    }
                    foundAny = true
                } else {
                    if (absSrc.contains(_Z.s("00aMD80eig9N570=")) || absSrc.contains(_Z.s("00aMD81SjUQ=")) || absSrc.contains(_Z.s("zkiQF8ERgFVH574="))) {
                        val ok = try {
                            loadExtractor(absSrc, data, subtitleCallback, callback)
                        } catch (_: Exception) {
                            false
                        }
                        if (ok) foundAny = true
                    }
                }
            }
            foundAny
        } catch (_: Exception) {
            false
        }
    }

    private suspend fun _f13(data: String, callback: (ExtractorLink) -> Unit): Boolean {
        var foundAny = false
        val _v21 = mapOf(
            _Z.s("/1qcCZU9iERA/A==") to _Z.s("50aDEtQQjg4bpuBQvEm/Fkx3v0aEDKofyFTykS57onr1e8FstSuGF+5V4wbpO0HFuyzVbbSh5yHhFa1+yAG4VobyU03jaegsbnnIPOV+okaMS/s/XcmBa7E5C6r0KuwvoHaxMuNputwOWuo4WYI3"),
            _Z.s("+EyfHsoZnQ==")    to (_u0 + _Z.s("hQ==")),
            _Z.s("5VuQHNES")     to _u0,
            _Z.s("60qaHsgI")     to _Z.s("gAbT")
        )
        val _v20 = listOf(
            Regex(_Z.s("zECVHoIgnAt1r/ItvHaiDFhr9w+LbaVh3kaBikl1mCDuda4JsnHtCe4uhVTEC1e4")),
            Regex(_Z.s("2VuaQeQPxXoJqo1Y/GqiCFsn8hqLGaAY2zn3/Ts2xmajFqtwtw6aCpxSgCvFJA4=")),
            Regex(_Z.s("2UaMCdsZ1X1dootXtkP+EFxsuEabeNEQojr7g0hwqT32foBvzg2XAZpfiy2+dXnOrWQ=")),
            Regex(_Z.s("8Q7bJpAUm1Ve++9KuzGNJg86lR/4bJMMjFz0ni8HykjFatcKv3qPCpxSgCvFJA4="))
        )
        fun _e1(html: String): String? = _v20.asSequence()
            .mapNotNull { it.find(html)?.groupValues?.getOrNull(1) }
            .firstOrNull()

        suspend fun _e0(streamUrl: String, linkName: String): Boolean {
            val resolvedLinks = try {
                M3u8Helper.generateM3u8(
                    source = name,
                    streamUrl = streamUrl,
                    referer = _u0 + _Z.s("hQ=="),
                    headers = _v21,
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
                        this.referer = _u0 + _Z.s("hQ==")
                        this.headers = _v21
                        this.quality = Qualities.P720.value
                    }
                )
            }
            return true
        }

        val _a6 = listOf(
            _Z.s("yF2PVtkfm0hB5g==") to _Z.s("yH2vOtsIhk5A15g0"),
            _Z.s("yF2PVtsVgURD6Q==") to _Z.s("yH2vONESikxP15g0"),
            _Z.s("yF2PVtAY") to _Z.s("yH2vJPA4"),
            _Z.s("yEeNVok=") to _Z.s("6GetSuc0qw=="),
            _Z.s("yEeNVos=") to _Z.s("6GetSOc0qw=="),
            _Z.s("yEeNVow=") to _Z.s("6GetT+c0qw=="),
            _Z.s("xEaPGpUImQ==") to _Z.s("5EaPGuc0qw=="),
            _Z.s("xEaPGpUSilZd") to _Z.s("5EaPGvYZmFI="),
            _Z.s("wUCXFJUSgFdP") to _Z.s("4UCXFPYTmUA="),
            _Z.s("zkCcFtlRnFFB+qRdpw==") to _Z.s("7kCcFtkvn05c/OMv3Fo="),
            _Z.s("zkCcFtlRiUBD4bwJ") to _Z.s("7kCcFtk6jkxH5Kk="),
            _Z.s("hU2QHtUdwg==") to _Z.s("7kCcFtk="),
            _Z.s("z1yLFMsMgFNapeI=") to _Z.s("71yLFMsMgFNauo840A=="),
            _Z.s("z1yLFMsMgFNapeE=") to _Z.s("71yLFMsMgFNa15g0"),
            _Z.s("2ECXHJUeiA==") to _Z.s("+ECXHPo7sGlq"),
            _Z.s("zkCKGNcKilNXpbMY9XC4HUQ=") to _Z.s("7kCKGNcKilNX15g0"),
            _Z.s("xEiNVt8ZgAxZ4bwU") to _Z.s("5EiNPN0TuEhC7I840A=="),
            _Z.s("xEiNVt8ZgA==") to _Z.s("5EiNPN0TsGlq"),
            _Z.s("3ECYCNkIwkRe4bNd8Gy3FUk=") to _Z.s("71mQGPwOjkxP"),
            _Z.s("3ECYCNkIwkRW+Lwf5ns=") to _Z.s("/ECYCNkIqlle5L8C8WyJMGw="),
            _Z.s("w03UA8wOjg==") to _Z.s("422mM/w="),
            _Z.s("2V2YCZUfh0BA5rUc") to _Z.s("+V2YCfsUjk9A7bwv3Fo="),
            _Z.s("2V2YCZUfnUhD7Q==") to _Z.s("+V2YCfsOhkxL15g0"),
            _Z.s("2V2YCZUQhkdL") to _Z.s("+V2YCfQViURxwJQ="),
            _Z.s("2kWYFd0IjgxI57wb") to _Z.s("+kWYFd0IjmdB5Ls="),
            _Z.s("2kWYFd0IjgxG7A==") to _Z.s("+kWYFd0Ijn5mzA=="),
            _Z.s("zEaVENQTnQxa/g==") to _Z.s("7EaVENQTnXV4"),
            _Z.s("2EadEtYdwlVY") to _Z.s("+EadEtYdu3c="),
            _Z.s("3kCYFdMTmQxa/g==") to _Z.s("/kCYFdMTmWdB5Ls="),
            _Z.s("3kGcVs4ThkJL") to _Z.s("/kGcLdcVjEQ="),
            _Z.s("yUCNApUImQ==") to _Z.s("6UCNAuwq"),
            _Z.s("z1yLFNYZmFID6qUc83+kEUk=") to _Z.s("71yLFNYZmFJszw=="),
            _Z.s("z1+LFNMTgg==") to _Z.s("71+LFNMTgn5mzA=="),
            _Z.s("yEWWFNUeilNJpaQG") to _Z.s("6EWWFNUeilNJ3IY="),
            _Z.s("zlqNDQ==") to _Z.s("7nqtLQ==")
        )
        val _a7 = _Z.s("wl2NC8tGwA5d4LkW4C7lVkFruBvGJQ==")
        val _a8 = _Z.s("wl2NC8tGwA5N7L5Cune4DkFupxvGJdF8lgC5x3QonXr0I6pioGOADK4bxhPheUmhq3Y=")

        suspend fun _f22(): Pair<String, Map<String, String>>? {
            val lowerUrl = data.lowercase()
            val mUrl = if (lowerUrl.contains(_Z.s("yUadHpUajlJG4b8e"))) {
                _a8
            } else {
                val id = _a6.firstOrNull { lowerUrl.contains(it.first) }?.second ?: return null
                _a7 + _Z.s("hQ==") + id + _Z.s("hUCXH90EwUwd/eg=")
            }
            val hdrs = mapOf(_Z.s("/1qcCZU9iERA/A==") to _Z.s("50aDEtQQjg4bpuBQvEm/Fkx3v0aEDKofyFTykS57onr1e8FstSuGF+5V4wbpO0HFuyzVbbSh5yHhFa1+yAG4VobyU03jaegsbnnIPOV+okaMS/s/XcmBa7E5C6r0KuwvoHaxMuNputwOWuo4WYI3"))
            val pl = app.get(mUrl, headers = hdrs, timeout = 5, cacheTime = 0).text
            if (!pl.contains(_Z.s("iWyhL/VPug=="))) return null
            if (pl.contains(_Z.s("/nCpPoU9umVnxw=="), ignoreCase = true)) {
                return mUrl to hdrs
            }
            var picked = mUrl
            var bestH = 0
            if (pl.contains(_Z.s("iWyhL5UkwnJ62pUx2TOfNm4="))) {
                val lines = pl.lines()
                val baseUri = URI(mUrl)
                for (idx in lines.indices) {
                    val line = lines[idx].trim()
                    if (!line.startsWith(_Z.s("iWyhL5UkwnJ62pUx2TOfNm4="))) continue
                    val nextLine = lines.drop(idx + 1)
                        .firstOrNull { it.trim().isNotEmpty() && !it.trim().startsWith(_Z.s("iQ==")) }
                        ?.trim() ?: continue
                    val h = Regex(_Z.s("+GyqNPQpu2hhxu0s8DWuUHR84xw=")).find(line)?.groupValues?.get(1)?.toIntOrNull() ?: 0
                    if (h >= bestH) {
                        bestH = h
                        picked = baseUri.resolve(nextLine).toString()
                    }
                }
            }
            return picked to hdrs
        }

        val _a1 = listOf(
            _Z.s("zkCcFtlRnFFB+qRdpw==") to _Z.s("zkCcFtkPn05c/OM="),
            _Z.s("zkCcFtlRnFFB+qRdpg==") to _Z.s("zkCcFtkPn05c/OI="),
            _Z.s("zkCcFtlRnFFB+qQ=") to _Z.s("zkCcFtkPn05c/A=="),
            _Z.s("zkCcFtlRiUBD4bwJ") to _Z.s("zkCcFtka"),
            _Z.s("hU2QHtUdwg==") to _Z.s("zkCcFtk="),
            _Z.s("yEeNVok=") to _Z.s("yEeN"),
            _Z.s("yEeNVos=") to _Z.s("yEeNE9w="),
            _Z.s("yEeNVow=") to _Z.s("yEeNTw=="),
            _Z.s("xEaPGpUImQ==") to _Z.s("xEaPGg=="),
            _Z.s("xEaPGpUPn05c/A==") to _Z.s("xEaPGssMgFNa"),
            _Z.s("x0iBVssMgFNapeE=") to _Z.s("x0iBCMgTnVUf"),
            _Z.s("x0iBVssMgFNapeI=") to _Z.s("x0iBCMgTnVUc"),
            _Z.s("x0iBVssMgFNapeM=") to _Z.s("x0iBCMgTnVUd"),
            _Z.s("x0iBVssMgFNapeQ=") to _Z.s("x0iBCMgTnVUa"),
            _Z.s("wUCXFJUSgFdP") to _Z.s("wUCXFA=="),
            _Z.s("z1yLFMsMgFNapeI=") to _Z.s("z1yLFMsMgFNaug=="),
            _Z.s("2kWYFd0IjgxG7A==") to _Z.s("2kWYFd0IjklK"),
            _Z.s("mB3UENEIjElL5g==") to _Z.s("mB2SEswfh0RA"),
            _Z.s("2V2YCZUQhkdL") to _Z.s("zEaBF9Eaig==")
        )
        val _a2 = _Z.s("wl2NC8tGwA5Z/6de83KzHElxvEOKLpdJnA==")
        val _a3 = _Z.s("wl2NC8tGwA5N7L5e83KzHElxvEOKLpdJnA==")

        suspend fun _f21(): Triple<String, String, Map<String, String>>? {
            val lowerUrl = data.lowercase()
            val altId = _a1.firstOrNull { lowerUrl.contains(it.first) }?.second ?: return null
            val altUa = _Z.s("50aDEtQQjg4bpuBQvEm/Fkx3v0aEDKofyFTykS57onr1e8FstSuGF+5V4wbpO0HFuyzVbbSh5yHhFa1+yAG4VobyU03jaegsbnnIPOV+okaMS/s/XcmBa7E5C6r0KuwvoHaxMuNputwOWuo4WYI3")
            val _a4 = mapOf(
                _Z.s("/1qcCZU9iERA/A==") to altUa,
                _Z.s("+EyfHsoZnQ==") to (_a2 + _Z.s("hQ==")),
                _Z.s("60qaHsgI") to _Z.s("3kyBD5cUm0xCpLEA5HK/G0lsoVrKbYZXjQmwim02mT/6PYU7/DDRV64azFnhOkipr3OuKvmi+D38AO912AfL")
            )
            val _a5 = mapOf(
                _Z.s("/1qcCZU9iERA/A==") to altUa,
                _Z.s("+EyfHsoZnQ==") to (_a3 + _Z.s("hQ==")),
                _Z.s("5VuQHNES") to _a3,
                _Z.s("60qaHsgI") to _Z.s("gAbT")
            )
            val embedHtml = app.get(
                _a3 + _Z.s("hUyUGd0YwVFG+O8d7SM=") + altId,
                headers = _a4,
                timeout = 7,
                cacheTime = 0
            ).text
            val b64 = Regex(_Z.s("zkiNGpUPjFNH+KQs5zTrJFsykxeDH9Zkp0b7/D5yrjG8EA==")).find(embedHtml)?.groupValues?.getOrNull(1)
                ?: return null
            val rawJs = String(Base64.decode(b64, Base64.DEFAULT), Charsets.UTF_8)
            val masterUrl = Regex(_Z.s("wl2NC8tD1Q4B045Ss0KlRBZElGiPHtBSyhHk+kt50k/occsLyQ6a")).find(rawJs)?.value
                ?: return null
            val masterText = app.get(masterUrl, headers = _a5, timeout = 6, cacheTime = 0).text
            if (!masterText.contains(_Z.s("iWyhL/VPug=="))) return null

            var pickedUrl = masterUrl
            var bestHeight = 0
            if (masterText.contains(_Z.s("iWyhL5UkwnJ62pUx2TOfNm4="))) {
                val lines = masterText.lines()
                val baseUri = URI(masterUrl)
                for (idx in lines.indices) {
                    val line = lines[idx].trim()
                    if (!line.startsWith(_Z.s("iWyhL5UkwnJ62pUx2TOfNm4="))) continue
                    val nextLine = lines.drop(idx + 1)
                        .firstOrNull { it.trim().isNotEmpty() && !it.trim().startsWith(_Z.s("iQ==")) }
                        ?.trim() ?: continue
                    val h = Regex(_Z.s("+GyqNPQpu2hhxu0s8DWuUHR84xw=")).find(line)?.groupValues?.get(1)?.toIntOrNull() ?: 0
                    if (h >= bestHeight) {
                        bestHeight = h
                        pickedUrl = baseUri.resolve(nextLine).toString()
                    }
                }
            }
            return Triple(pickedUrl, _a3 + _Z.s("hQ=="), _a5)
        }

        try {
            val triple = coroutineScope {
                val _j7 = async {
                    try { _f22() } catch (_: Exception) { null }
                }
                val _j5 = async {
                    try { _f21() } catch (_: Exception) { null }
                }
                val _j6 = async {
                    try { app.get(data, headers = _m1, cacheTime = 0).text } catch (_: Exception) { "" }
                }
                Triple(_j7.await(), _j5.await(), _j6.await())
            }
            val ispRes = triple.first
            val altRes = triple.second
            val mainHtml = triple.third

            if (ispRes != null) {
                val (ispUrl, ispHdrs) = ispRes
                callback.invoke(
                    newExtractorLink(
                        source = name,
                        name = "$name - Full HD (1080p)",
                        url = ispUrl,
                        type = ExtractorLinkType.M3U8
                    ) {
                        this.referer = ""
                        this.headers = ispHdrs
                        this.quality = Qualities.P1080.value
                    }
                )
                foundAny = true
            }

            if (altRes != null) {
                val (altUrl, altRef, altHdrs) = altRes
                val label1080 = if (ispRes != null) "$name - Full HD 2 (1080p)" else "$name - Full HD (1080p)"
                callback.invoke(
                    newExtractorLink(
                        source = name,
                        name = label1080,
                        url = altUrl,
                        type = ExtractorLinkType.M3U8
                    ) {
                        this.referer = altRef
                        this.headers = altHdrs
                        this.quality = Qualities.P1080.value
                    }
                )
                foundAny = true
            }

            val defaultStream = if (mainHtml.isNotEmpty()) _e1(mainHtml) else null
            if (!defaultStream.isNullOrEmpty()) {
                foundAny = _e0(
                    defaultStream,
                    "$name - \u041e\u0441\u043d\u043e\u0432\u0435\u043d \u041f\u043e\u0442\u043e\u043a (720p)"
                ) || foundAny
            }

            val channelId = Uri.parse(data).getQueryParameter(_Z.s("w00="))
            if (!channelId.isNullOrEmpty()) {
                val _v6 = listOf(12, 13, 14, 15)
                for ((index, player) in _v6.withIndex()) {
                    try {
                        val playerUrl = _u0 + _Z.s("hRaJF9kFilMT") + player + _Z.s("jECdRg==") + channelId + _Z.s("jFmYCMtB")
                        val playerHtml = app.get(playerUrl, headers = _m1, cacheTime = 0).text
                        val playerStream = _e1(playerHtml)
                        if (!playerStream.isNullOrEmpty() && playerStream != defaultStream) {
                            foundAny = _e0(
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
    private suspend fun _f14(
        serverLabel: String,
        masterUrl: String,
        refererUrl: String,
        _v21: Map<String, String>,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        return try {
            val playlistText = app.get(masterUrl, headers = _v21, timeout = 8).text
            if (!playlistText.contains(_Z.s("iWyhL/VPug=="))) {
                callback.invoke(
                    newExtractorLink(
                        source = name,
                        name = "$name - $serverLabel (1080p EN)",
                        url = masterUrl,
                        type = ExtractorLinkType.M3U8
                    ) {
                        this.referer = refererUrl
                        this.headers = _v21
                        this.quality = Qualities.P1080.value
                    }
                )
                return true
            }

            
            
            if (playlistText.contains(_Z.s("/nCpPoU9umVnxw=="), ignoreCase = true)) {
                val has4k = playlistText.contains(_Z.s("mRHNS8BO3hce")) || playlistText.contains(_Z.s("mBjPS8g="))
                val has1080 = playlistText.contains(_Z.s("mxDLS8BN3xke")) || playlistText.contains(_Z.s("mxnBS8g="))
                val topQ = when {
                    has4k -> Qualities.P2160.value
                    has1080 -> Qualities.P1080.value
                    else -> Qualities.P720.value
                }
                val qTag = when {
                    has4k -> _Z.s("nmLZVJhN3xke+A==")
                    has1080 -> _Z.s("mxnBS8hcqVRC5PA40A==")
                    else -> _Z.s("nRvJC5g0qw==")
                }
                callback.invoke(
                    newExtractorLink(
                        source = name,
                        name = "$name - $serverLabel ($qTag EN)",
                        url = masterUrl,
                        type = ExtractorLinkType.M3U8
                    ) {
                        this.referer = refererUrl
                        this.headers = _v21
                        this.quality = topQ
                    }
                )
                return true
            }

            
            if (!playlistText.contains(_Z.s("iWyhL5UkwnJ62pUx2TOfNm4="))) {
                val is1080 = masterUrl.contains(_Z.s("mxnBSw=="))
                callback.invoke(
                    newExtractorLink(
                        source = name,
                        name = "$name - $serverLabel (${if (is1080) "1080p Full HD" else "HD"} EN)",
                        url = masterUrl,
                        type = ExtractorLinkType.M3U8
                    ) {
                        this.referer = refererUrl
                        this.headers = _v21
                        this.quality = if (is1080) Qualities.P1080.value else Qualities.P720.value
                    }
                )
                return true
            }

            
            val lines = playlistText.lines()
            val masterUri = URI(masterUrl)
            var emitted = false
            for (idx in lines.indices) {
                val line = lines[idx].trim()
                if (!line.startsWith(_Z.s("iWyhL5UkwnJ62pUx2TOfNm4="))) continue
                val nextLine = lines.drop(idx + 1).firstOrNull { it.trim().isNotEmpty() && !it.trim().startsWith(_Z.s("iQ==")) }?.trim() ?: continue
                val variantUrl = masterUri.resolve(nextLine).toString()

                val resMatch = Regex(_Z.s("+GyqNPQpu2hhxu0s8DWuUHR84xw=")).find(line)?.groupValues?.get(1)?.toIntOrNull()
                val height = resMatch ?: when {
                    line.contains(_Z.s("mBjPSw==")) || nextLine.contains(_Z.s("mBjPSw==")) -> 2160
                    line.contains(_Z.s("mxnBSw==")) || nextLine.contains(_Z.s("mxnBSw==")) -> 1080
                    line.contains(_Z.s("nRvJ")) || nextLine.contains(_Z.s("nRvJ")) -> 720
                    line.contains(_Z.s("nhHJ")) || nextLine.contains(_Z.s("nhHJ")) -> 480
                    else -> 720
                }
                val (qVal, qStr) = when {
                    height >= 2000 -> Qualities.P2160.value to _Z.s("nmLZSYlK31E=")
                    height >= 1000 -> Qualities.P1080.value to _Z.s("mxnBS8hcqVRC5PA40A==")
                    height >= 700 -> Qualities.P720.value to _Z.s("nRvJC5g0qw==")
                    height >= 450 -> Qualities.P480.value to _Z.s("nhHJCw==")
                    else -> Qualities.P360.value to _Z.s("mR/JCw==")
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
                            this.headers = _v21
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
                        this.headers = _v21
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
                    this.headers = _v21
                    this.quality = Qualities.P1080.value
                }
            )
            true
        }
    }

    private fun _n0(s: String): String = when {
        s.equals(_Z.s("+UCLEs0P"), true) -> _Z.s("+V2LHtkRzxA=")
        s.equals(_Z.s("+kaVGsoVnA=="), true) -> _Z.s("+V2LHtkRzxM=")
        s.equals(_Z.s("5kCeE8w="), true) -> _Z.s("+V2LHtkRzxI=")
        s.equals(_Z.s("5EybDtQd"), true) -> _Z.s("+V2LHtkRzxU=")
        else -> _Z.s("+V2LHtkRz2lq")
    }

    private suspend fun _f15(
        title: String,
        type: String,
        year: Int?,
        _v2: String,
        _v1: Int,
        season: Int?,
        episode: Int?,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        val _c0 = _Z.s("wl2NC8tGwA5N4b4V/nGvVlhz")
        val _c1 = _Z.s("wl2NC8tGwA5P+Lle43e4HwZrvA==")
        val _c2 = _Z.s("wl2NC8tGwA5L5rNd8Hu1VklouBrFMpc=")
        val ua = _Z.s("50aDEtQQjg4bpuBQvEm/Fkx3v0aEDKofyFTykS57onr1e8FstSuGF+5V4wbpO0HFuyzVbbSh5yHhFa1+yAG4VobyU03jaegsbnnIPOV+okaMS/s/XcmBa7E5Dar0KuwvoHaxMuNputwOWuo4WYI3")
        val _c3 = mapOf(
            _Z.s("60qaHsgI") to _Z.s("gAbT"),
            _Z.s("5VuQHNES") to _c0,
            _Z.s("+EyfHsoZnQ==") to (_c0 + _Z.s("hQ==")),
            _Z.s("/1qcCZU9iERA/A==") to ua
        )
        val _v21 = mapOf(
            _Z.s("/1qcCZU9iERA/A==") to ua,
            _Z.s("+EyfHsoZnQ==") to (_c0 + _Z.s("hQ==")),
            _Z.s("5VuQHNES") to _c0
        )

        val apiType = if (type == _Z.s("2UyLEt0P")) _Z.s("2UyLEt0P") else _Z.s("x0aPEt0=")
        val servers = try {
            val srvJson = JSONObject(app.get(_c1 + _Z.s("hVqcCc4ZnVI="), headers = _c3, timeout = 6).text)
            val arr = srvJson.optJSONArray(_Z.s("2UyLDd0OnA==")) ?: JSONArray()
            val list = mutableListOf<String>()
            for (i in 0 until arr.length()) {
                val obj = arr.optJSONObject(i) ?: continue
                val sname = obj.optString(_Z.s("xEiUHg=="), "")
                if (sname.isNotBlank() && obj.optString(_Z.s("2V2YD80P"), _Z.s("xUI=")) == _Z.s("xUI=")) {
                    list.add(sname)
                }
            }
            list.ifEmpty { listOf(_Z.s("+UCLEs0P"), _Z.s("5kCeE8w="), _Z.s("+kaVGsoVnA=="), _Z.s("5EybDtQd")) }
        } catch (_: Exception) {
            listOf(_Z.s("+UCLEs0P"), _Z.s("5kCeE8w="), _Z.s("+kaVGsoVnA=="), _Z.s("5EybDtQd"))
        }

        
        val preferredOrder = listOf(_Z.s("+UCLEs0P"), _Z.s("+kaVGsoVnA=="), _Z.s("5kCeE8w="), _Z.s("5EybDtQd"))
        val orderedServers = preferredOrder.filter { it in servers } + servers.filter { it !in preferredOrder }
        val encTitle = URLEncoder.encode(title, "UTF-8")

        val results = coroutineScope {
            orderedServers.map { srv ->
                async {
                    try {
                        val targetUrl = buildString {
                            append(_c1 + _Z.s("hRaNEswQihw=") + encTitle + _Z.s("jF2AC91B") + apiType)
                            if (year != null && year > 0) append(_Z.s("jFCcGspB") + year)
                            append(_Z.s("jECUH9pB") + _v2)
                            if (_v1 > 0) append(_Z.s("jF2UH9pB") + _v1)
                            append(_Z.s("jFqcCc4ZnRw=") + srv)
                            if (apiType == _Z.s("2UyLEt0P") && season != null && episode != null) {
                                append(_Z.s("jFqcGssTgRw=") + season + _Z.s("jEyJEssTi0QT") + episode)
                            }
                        }

                        val _r0 = app.get(
                            _c2 + _Z.s("hUyXGJUfhk9L4r8Jq2ukFBU=") + URLEncoder.encode(targetUrl, "UTF-8"),
                            timeout = 8
                        ).text
                        val encJson = JSONObject(_r0)
                        if (encJson.optInt(_Z.s("2V2YD80P"), 0) != 200) return@async false
                        val resObj = encJson.optJSONObject(_Z.s("2EyKDtQI")) ?: return@async false
                        val _r5 = resObj.optString(_Z.s("zkiNGg=="), "")
                        val stateObj = resObj.optJSONObject(_Z.s("2V2YD90=")) ?: return@async false
                        if (_r5.isBlank()) return@async false

                        val padded = _r5 + _Z.s("lw==").repeat((4 - _r5.length % 4) % 4)
                        val decodedData = Base64.decode(padded, Base64.URL_SAFE)
                        val requestBody = decodedData.toRequestBody(_Z.s("y1mJF9EfjlVH575f+32iHVw1u0HWJ59S").toMediaTypeOrNull())

                        val _r3 = app.post(
                            _c1 + _Z.s("hU4="),
                            requestBody = requestBody,
                            headers = _c3,
                            timeout = 10
                        )
                        val encBytes = _r3.okhttpResponse.body.bytes()
                        val _r4 = Base64.encodeToString(
                            encBytes,
                            Base64.URL_SAFE or Base64.NO_PADDING or Base64.NO_WRAP
                        )

                        val _r2 = JSONObject().apply {
                            put(_Z.s("3kyBDw=="), _r4)
                            put(_Z.s("2V2YD90="), stateObj)
                        }.toString().toRequestBody(_Z.s("y1mJF9EfjlVH575f/m25FhM4q13FMI1ajVmp1XN2zQ==").toMediaTypeOrNull())

                        val _r1 = app.post(
                            _c2 + _Z.s("hU2cGJUfhk9L4r8J"),
                            requestBody = _r2,
                            headers = mapOf(_Z.s("6UaXD90Smwx68aAV") to _Z.s("y1mJF9EfjlVH575f/m25Fg==")),
                            timeout = 10
                        ).text
                        val _v11 = JSONObject(_r1)
                        val dataObj = _v11.optJSONObject(_Z.s("2EyKDtQI"))?.optJSONObject(_Z.s("zkiNGg==")) ?: return@async false
                        val streamArr = dataObj.optJSONArray(_Z.s("2V2LHtkR")) ?: return@async false

                        var anySrv = false
                        for (i in 0 until streamArr.length()) {
                            val st = streamArr.optJSONObject(i) ?: continue
                            val stType = st.optString(_Z.s("3lCJHg=="), "")
                            val playlist = st.optString(_Z.s("2kWYAtQVnFU="), "")
                            if (stType == _Z.s("wkWK") && playlist.isNotBlank()) {
                                if (_f14(_n0(srv), playlist, _c0 + _Z.s("hQ=="), _v21, callback)) {
                                    anySrv = true
                                }
                            } else if (stType == _Z.s("zECVHg==")) {
                                val quals = st.optJSONObject(_Z.s("21yYF9EIhkRd"))
                                quals?.keys()?.forEach { qKey ->
                                    val fUrl = quals.optJSONObject(qKey)?.optString(_Z.s("31uV"), "") ?: ""
                                    if (fUrl.startsWith(_Z.s("wl2NCw=="))) {
                                        val qVal = when (qKey.lowercase()) {
                                            _Z.s("nkI="), _Z.s("mBjPSw==") -> Qualities.P2160.value
                                            _Z.s("mxnBSw==") -> Qualities.P1080.value
                                            _Z.s("nRvJ") -> Qualities.P720.value
                                            _Z.s("nhHJ") -> Qualities.P480.value
                                            else -> Qualities.Unknown.value
                                        }
                                        callback.invoke(
                                            newExtractorLink(
                                                source = name,
                                                name = "$name - " + _n0(srv) + " ($qKey EN)",
                                                url = fUrl,
                                                type = if (fUrl.contains(_Z.s("hETKDoA="))) ExtractorLinkType.M3U8 else INFER_TYPE
                                            ) {
                                                this.referer = _c0 + _Z.s("hQ==")
                                                this.headers = _v21
                                                this.quality = qVal
                                            }
                                        )
                                        anySrv = true
                                    }
                                }
                            }

                            val caps = st.optJSONArray(_Z.s("yUiJD9ETgVI="))
                            if (caps != null) {
                                for (c in 0 until caps.length()) {
                                    val cap = caps.optJSONObject(c) ?: continue
                                    val cUrl = cap.optString(_Z.s("31uV"), "")
                                    val cLang = cap.optString(_Z.s("xkiXHM0diEQ="), cap.optString(_Z.s("w00="), ""))
                                    if (cUrl.isNotBlank() && (cLang.contains("bg", true) || cLang.contains(_Z.s("yFyV"), true))) {
                                        subtitleCallback.invoke(SubtitleFile(lang = _Z.s("ergo8WjHP5L+OAHwRZ8Gwvig6B0=") + _n0(srv) + _Z.s("gw=="), url = cUrl))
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

    @Volatile private var _t0: String = ""
    @Volatile private var _t1: Int = 99

    private suspend fun _f16(ua: String, forceRefresh: Boolean = false): String {
        if (!forceRefresh && _t0.isNotBlank() && _t1 < 15) {
            _t1++
            return _t0
        }
        val _v13 = mapOf(
            _Z.s("60qaHsgIwm1P5rcF9Xmz") to _Z.s("z0fULutQik8V+e1Auic="),
            _Z.s("5VuQHNES") to _Z.s("wl2NC8tGwA5G7agRum2j"),
            _Z.s("+EyfHsoZnQ==") to _Z.s("wl2NC8tGwA5G7agRum2jVw=="),
            _Z.s("/1qcCZU9iERA/A==") to ua,
            _Z.s("6UaXD90Smwx68aAV") to _Z.s("y1mJF9EfjlVH575f/m25Fg==")
        )
        val jsonMedia = _Z.s("y1mJF9EfjlVH575f/m25FhM4q13FMI1ajVmp1XN2zQ==").toMediaTypeOrNull()
        val _v14 = app.post(
            _Z.s("wl2NC8tGwA5N6aBe/HuuGQZrvRqVd5oNmgLskixu2nDzLJk78D3XRg=="),
            requestBody = _Z.s("0VQ=").toRequestBody(jsonMedia),
            headers = _v13,
            timeout = 10
        ).text
        val _v15 = JSONObject().apply {
            put(_Z.s("yUGYF9QZgUZL17QR4H8="), JSONObject(_v14))
        }.toString().toRequestBody(jsonMedia)
        val encRes = JSONObject(
            app.post(
                _Z.s("wl2NC8tGwA5L5rNd8Hu1VklouBrFMpcQnAq/jH0+jXI="),
                requestBody = _v15,
                headers = mapOf(_Z.s("6UaXD90Smwx68aAV") to _Z.s("y1mJF9EfjlVH575f/m25Fg=="), _Z.s("/1qcCZU9iERA/A==") to ua),
                timeout = 10
            ).text
        )
        if (encRes.optInt(_Z.s("2V2YD80P"), 0) != 200) return ""
        val _v16 = encRes.getJSONObject(_Z.s("2EyKDtQI")).toString().toRequestBody(jsonMedia)
        val _v17 = JSONObject(
            app.post(
                _Z.s("wl2NC8tGwA5N6aBe/HuuGQZrvRqVd5oNmgLskixu2mH+KZAy+A=="),
                requestBody = _v16,
                headers = _v13,
                timeout = 10
            ).text
        )
        val tok = _v17.optString(_Z.s("3kaSHtY="), "").trim()
        if (tok.isNotBlank()) {
            _t0 = tok
            _t1 = 1
        }
        return tok
    }

    private suspend fun _f17(
        type: String,
        _v1: Int,
        season: Int?,
        episode: Int?,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        if (_v1 <= 0) return false
        val ua = _Z.s("50aDEtQQjg4bpuBQvEm/Fkx3v0aEDKofyFTykS57onr1e8FstSuGF+5V4wbpO0HFuyzVbbSh5yHhFa1+yAG4VobyU03jaegsbnnIPOV+okaMS/s/XcmBa7E+D6r0KuwvoHaxMuNputwOWuo4WYI3")
        val jsonMedia = _Z.s("y1mJF9EfjlVH575f/m25FhM4q13FMI1ajVmp1XN2zQ==").toMediaTypeOrNull()
        val _v21 = mapOf(
            _Z.s("/1qcCZU9iERA/A==") to ua,
            _Z.s("+EyfHsoZnQ==") to _Z.s("wl2NC8tGwA5G7agRum2jVw=="),
            _Z.s("5VuQHNES") to _Z.s("wl2NC8tGwA5G7agRum2j")
        )
        val _v7 = if (type == _Z.s("2UyLEt0P") && season != null && episode != null) {
            _Z.s("3l/W") + _v1 + _Z.s("hVqcGssTgQ4=") + season + _Z.s("hUyJEssTi0QB") + episode + _Z.s("hUCUGt8ZnA==")
        } else {
            _Z.s("x0aPEt1T") + _v1 + _Z.s("hUCUGt8ZnA==")
        }

        for (attempt in 0..1) {
            try {
                val _v8 = _f16(ua, forceRefresh = attempt > 0)
                if (_v8.isBlank()) continue

                val apiKey = buildString(64) {
                    repeat(32) { append(_Z.s("jxnLAw==").format(Random.nextInt(256))) }
                }
                val _v22 = mapOf(
                    _Z.s("/1qcCZU9iERA/A==") to ua,
                    _Z.s("+EyfHsoZnQ==") to _Z.s("wl2NC8tGwA5G7agRum2jVw=="),
                    _Z.s("60qaHsgI") to _Z.s("3kyBD5cMg0BH5g=="),
                    _Z.s("8gS/EtYbilNe+rke4DOaEVx9") to _Z.s("zxDISI4f2xAbuORGoCjiTBw="),
                    _Z.s("8gS6GshRu05F7b4=") to _v8,
                    _Z.s("8gS4C9FRpERX") to apiKey
                )
                val _v9 = app.get(_Z.s("wl2NC8tGwA5a4LUV+XGgEU18qhvMJ4Ze1xepjnQrnDzvIJE1ug==") + _v7, headers = _v22, timeout = 10)
                if (_v9.code !in 200..299 || _v9.text.isBlank()) {
                    _t1 = 99
                    continue
                }

                val _v10 = JSONObject().apply {
                    put(_Z.s("3kyBDw=="), _v9.text)
                    put(_Z.s("wUyA"), apiKey)
                }.toString().toRequestBody(jsonMedia)
                val _v11 = JSONObject(
                    app.post(
                        _Z.s("wl2NC8tGwA5L5rNd8Hu1VklouBrFMpcQnQG/jH0+jXI="),
                        requestBody = _v10,
                        headers = mapOf(_Z.s("6UaXD90Smwx68aAV") to _Z.s("y1mJF9EfjlVH575f/m25Fg=="), _Z.s("/1qcCZU9iERA/A==") to ua),
                        timeout = 10
                    ).text
                )
                if (_v11.optInt(_Z.s("2V2YD80P"), 0) != 200) continue
                val sources = _v11.optJSONObject(_Z.s("2EyKDtQI"))?.optJSONArray(_Z.s("2UaMCdsZnA==")) ?: continue

                val _v12 = mutableListOf<Pair<String, String>>()
                for (i in 0 until sources.length()) {
                    val sObj = sources.optJSONObject(i) ?: continue
                    val sName = sObj.optString(_Z.s("2UyLDd0O"), "HD-${i + 1}").replaceFirstChar { it.uppercase() }
                    val sUrl = sObj.optString(_Z.s("31uV"), "").trim()
                    if (sUrl.startsWith(_Z.s("wl2NCw=="))) {
                        _v12.add(sName to sUrl)
                    }
                }
                if (_v12.isEmpty()) return false

                
                val verified = coroutineScope {
                    _v12.mapIndexed { idx, (_, sUrl) ->
                        async {
                            try {
                                val probe = app.get(sUrl, headers = _v21, timeout = 7)
                                if (probe.code == 200 && probe.text.contains(_Z.s("iWyhL/VPug=="))) {
                                    _f14(_Z.s("+V2LHtkRz2k=") + (idx + 1), sUrl, _Z.s("wl2NC8tGwA5G7agRum2jVw=="), _v21, callback)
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
                _t1 = 99
            }
        }
        return false
    }

    private suspend fun _f18(
        type: String,
        _v1: Int,
        season: Int?,
        episode: Int?,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        if (_v1 <= 0) return false
        return try {
            val ua = _Z.s("50aDEtQQjg4bpuBQvEm/Fkx3v0aEDKofyFTykS57onr1e8FstSuGF+5V4wbpO0HFuyzVbbSh5yHhFa1+yAG4VobyU03jaegsbnnIPOV+okaMS/s/XcmBa7E5Dar0KuwvoHaxMuNputwOWuo4WYI3")
            val _c4 = mapOf(
                _Z.s("/1qcCZU9iERA/A==") to ua,
                _Z.s("5VuQHNES") to _Z.s("wl2NC8tGwA5Y4bQc/XC9Vlhqpw=="),
                _Z.s("+EyfHsoZnQ==") to _Z.s("wl2NC8tGwA5Y4bQc/XC9Vlhqpxo=")
            )
            val encText = app.get(_Z.s("wl2NC8tGwA5L5rNd8Hu1VklouBrFMpcQnAq/jGMykX/yI55o4TbIV/o=") + _v1, timeout = 8).text
            val encJson = JSONObject(encText)
            if (encJson.optInt(_Z.s("2V2YD80P"), 0) != 200) return false
            val encId = encJson.optString(_Z.s("2EyKDtQI"), "").trim()
            if (encId.isBlank()) return false

            val apiUrl = if (type == _Z.s("2UyLEt0P") && season != null && episode != null) {
                _Z.s("wl2NC8tGwA5Y4bQc/XC9VlhqpxrFMpcQm0uo1zo=") + encId + _Z.s("hQ==") + season + _Z.s("hQ==") + episode
            } else {
                _Z.s("wl2NC8tGwA5Y4bQc/XC9VlhqpxrFMpcQm0uxzmMykDw=") + encId
            }

            val respText = app.get(apiUrl, headers = _c4, timeout = 10).text.trim()
            if (!respText.startsWith(_Z.s("0Q=="))) return false
            val dataObj = JSONObject(respText)
            val st = dataObj.optJSONObject(_Z.s("2V2LHtkR")) ?: return false
            val stType = st.optString(_Z.s("3lCJHg=="), "")
            val playlist = st.optString(_Z.s("2kWYAtQVnFU="), "")

            fun _e2(base: Map<String, String>, extra: JSONObject?): MutableMap<String, String> {
                val out = mutableMapOf<String, String>()
                base.forEach { (k, v) -> out[k] = v }
                extra?.keys()?.forEach { k ->
                    val v = extra.optString(k, "")
                    if (v.isNotBlank()) {
                        val canonical = when (k.lowercase()) {
                            _Z.s("2EyfHsoZnQ==") -> _Z.s("+EyfHsoZnQ==")
                            _Z.s("xVuQHNES") -> _Z.s("5VuQHNES")
                            _Z.s("31qcCZUdiERA/A==") -> _Z.s("/1qcCZU9iERA/A==")
                            else -> k
                        }
                        out.keys.toList().filter { it.equals(canonical, ignoreCase = true) }.forEach { out.remove(it) }
                        out[canonical] = v
                    }
                }
                return out
            }

            var anyFound = false
            if (stType == _Z.s("wkWK") && playlist.isNotBlank()) {
                val h = _e2(_c4, st.optJSONObject(_Z.s("wkyYH90OnA==")))
                val probe = try { app.get(playlist, headers = h, timeout = 7) } catch (_: Exception) { null }
                if (probe != null && probe.code == 200 && probe.text.contains(_Z.s("iWyhL/VPug=="))) {
                    if (_f14(_Z.s("+V2LHtkRz2M="), playlist, h[_Z.s("+EyfHsoZnQ==")] ?: _Z.s("wl2NC8tGwA5Y4bQc/XC9Vlhqpxo="), h, callback)) {
                        anyFound = true
                    }
                }
            } else if (stType == _Z.s("zECVHg==")) {
                val quals = st.optJSONObject(_Z.s("21yYF9EIhkRd"))
                quals?.keys()?.forEach { qKey ->
                    val qObj = quals.optJSONObject(qKey) ?: return@forEach
                    val fUrl = qObj.optString(_Z.s("31uV"), "")
                    val reqProxy = qObj.optBoolean(_Z.s("2EyIDtEOilJ++r8I7Q=="), false)
                    val qExtra = qObj.optJSONObject(_Z.s("wkyYH90OnA=="))
                    
                    if (reqProxy && (qExtra == null || qExtra.length() == 0)) return@forEach
                    if (fUrl.startsWith(_Z.s("wl2NCw=="))) {
                        val baseMap = mapOf(_Z.s("/1qcCZU9iERA/A==") to ua)
                        val step1 = _e2(baseMap, st.optJSONObject(_Z.s("wkyYH90OnA==")))
                        val qHeaders = _e2(step1, qExtra)
                        if (!qHeaders.containsKey(_Z.s("+EyfHsoZnQ==")) && !reqProxy) {
                            qHeaders[_Z.s("+EyfHsoZnQ==")] = _Z.s("wl2NC8tGwA5Y4bQc/XC9Vlhqpxo=")
                        }
                        val qVal = when (qKey.lowercase()) {
                            _Z.s("nkI="), _Z.s("mBjPSw==") -> Qualities.P2160.value
                            _Z.s("mxnBSw==") -> Qualities.P1080.value
                            _Z.s("nRvJ") -> Qualities.P720.value
                            _Z.s("nhHJ") -> Qualities.P480.value
                            _Z.s("mR/J") -> Qualities.P360.value
                            else -> Qualities.Unknown.value
                        }
                        callback.invoke(
                            newExtractorLink(
                                source = name,
                                name = "$name - Stream B (${qKey}p EN)",
                                url = fUrl,
                                type = if (fUrl.contains(_Z.s("hETKDoA="))) ExtractorLinkType.M3U8 else INFER_TYPE
                            ) {
                                this.referer = qHeaders[_Z.s("+EyfHsoZnQ==")] ?: ""
                                this.headers = qHeaders
                                this.quality = qVal
                            }
                        )
                        anyFound = true
                    }
                }
            }

            val caps = st.optJSONArray(_Z.s("yUiJD9ETgVI="))
            if (caps != null) {
                for (c in 0 until caps.length()) {
                    val cap = caps.optJSONObject(c) ?: continue
                    val cUrl = cap.optString(_Z.s("31uV"), "")
                    val cLang = cap.optString(_Z.s("xkiXHM0diEQ="), cap.optString(_Z.s("w00="), ""))
                    if (cUrl.isNotBlank() && (cLang.contains("bg", true) || cLang.contains(_Z.s("yFyV"), true))) {
                        subtitleCallback.invoke(SubtitleFile(lang = _Z.s("ergo8WjHP5L+OAHwRZ8Gwvig6B33NoxamAn84zw="), url = cUrl))
                    }
                }
            }
            anyFound
        } catch (_: Exception) {
            false
        }
    }

    private suspend fun _f19(
        data: String,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        var foundAny = false

        val _v2 = Regex(_Z.s("3l2lH5M=")).find(data)?.value ?: ""
        if (_v2.isBlank()) return false

        val parts = data.split(_Z.s("1g=="))
        val type = if (parts.getOrNull(2) == _Z.s("x0aPEt0=")) _Z.s("x0aPEt0=") else if (data.contains(_Z.s("2UyLEt0P"))) _Z.s("2UyLEt0P") else _Z.s("x0aPEt0=")
        var _v1 = parts.getOrNull(1)?.toIntOrNull() ?: 0
        val season = if (type == _Z.s("2UyLEt0P")) parts.getOrNull(3)?.toIntOrNull() else null
        val episode = if (type == _Z.s("2UyLEt0P")) parts.getOrNull(4)?.toIntOrNull() else null
        var title = (if (type == _Z.s("2UyLEt0P")) parts.getOrNull(5) else parts.getOrNull(3)) ?: ""
        var year = (if (type == _Z.s("2UyLEt0P")) parts.getOrNull(6) else parts.getOrNull(4))?.toIntOrNull()?.takeIf { it > 0 }

        
        if (_v1 <= 0 || title.isBlank() || year == null) {
            try {
                val metaResp = app.get(mainUrl + _Z.s("hUScD9lT") + type + _Z.s("hQ==") + _v2 + _Z.s("hEOKFNY="), headers = _m0, timeout = 5).text
                val meta = JSONObject(metaResp).getJSONObject(_Z.s("x0yNGg=="))
                if (title.isBlank()) title = meta.optString(_Z.s("xEiUHg=="), "")
                if (_v1 <= 0) _v1 = meta.optInt(_Z.s("x0aPEt0YjX5H7A=="), 0)
                if (year == null) {
                    val yStr = (meta.optString(_Z.s("00yYCQ=="), "").ifBlank { meta.optString(_Z.s("2EyVHtkPimhA7r8="), "") }).trim()
                    year = yStr.take(4).toIntOrNull()
                }
            } catch (_: Exception) { }
        }

        
        coroutineScope {
            val _j4 = async {
                try {
                    _f12(_v2, season, episode, subtitleCallback)
                } catch (_: Exception) { }
            }
            val _j3 = async {
                try {
                    _f15(title, type, year, _v2, _v1, season, episode, subtitleCallback, callback)
                } catch (_: Exception) {
                    false
                }
            }
            if (_j3.await()) {
                foundAny = true
            } else if (_v1 > 0) {
                if (_f17(type, _v1, season, episode, callback)) {
                    foundAny = true
                } else if (_f18(type, _v1, season, episode, subtitleCallback, callback)) {
                    foundAny = true
                }
            }
            _j4.await()
        }

        return foundAny
    }
}
