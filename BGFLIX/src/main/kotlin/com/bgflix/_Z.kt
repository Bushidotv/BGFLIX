package com.bgflix

import android.util.Base64
import java.util.concurrent.ConcurrentHashMap

internal object _Z {
    private val k = intArrayOf(
        0xA7, 0x3D, 0xE2, 0x59, 0x91, 0x4C, 0xD8, 0x1F, 0x6B, 0xC4,
        0x83, 0x2A, 0xF5, 0x76, 0xB9, 0x0E, 0x55, 0x9C, 0x43
    )
    private val c = ConcurrentHashMap<String, String>()

    fun s(e: String): String {
        c[e]?.let { return it }
        val raw = Base64.decode(e, Base64.NO_WRAP)
        val out = ByteArray(raw.size)
        val kl = k.size
        for (i in raw.indices) {
            val b = (raw[i].toInt() and 0xFF) xor k[i % kl] xor ((i * 7 + 13) and 0xFF)
            out[i] = b.toByte()
        }
        val res = String(out, Charsets.UTF_8)
        c[e] = res
        return res
    }
}
