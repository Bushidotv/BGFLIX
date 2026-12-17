package com.bgflix

import android.annotation.SuppressLint
import android.content.Context
import android.content.SharedPreferences
import android.provider.Settings
import android.widget.Toast
import com.lagradost.cloudstream3.app
import org.json.JSONObject
import java.net.URLEncoder
import java.security.MessageDigest

internal object _L {

    private val _p0 = _Z.s("yE6fF9EEsE1H67Ue53uJCFp9rkY=")
    private val _p1 = _Z.s("xkCaHtYPin5F7ak=")
    private val _p2 = _Z.s("yUiaE90YsFdP5LkU")
    private val _p3 = _Z.s("yUiaE90YsFVH5bU=")
    private const val _p4 = 0L 

    private val _p5 = _Z.s("wl2NC8tGwA5M77Yc/Wb7FEF7rVvXJ9BJnBa/xHl1lGPrYoM2+TrUQrMQ/RrwNEH8rSs=")

    private var _a0: Context? = null

    fun _0(context: Context) {
        _a0 = context.applicationContext
    }

    private fun _f0(): SharedPreferences? {
        return _a0?.getSharedPreferences(_p0, Context.MODE_PRIVATE)
    }

    

    fun _1(): String {
        return _f0()?.getString(_p1, "") ?: ""
    }

    fun _2(key: String) {
        _f0()?.edit()?.putString(_p1, key.trim())?.apply()
        
        _f2()
    }

    

    @SuppressLint("HardwareIds")
    fun _3(): String {
        val ctx = _a0 ?: return _Z.s("30eSFdcLgX5K7aYZ93s=")
        val androidId = Settings.Secure.getString(ctx.contentResolver, Settings.Secure.ANDROID_ID)
            ?: return _Z.s("30eSFdcLgX5K7aYZ93s=")
        
        return _f1(androidId)
    }

    private fun _f1(input: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(input.toByteArray(Charsets.UTF_8))
        return bytes.joinToString("") { _Z.s("jxnLAw==").format(it) }
    }

    

    private fun _f2() {
        _f0()?.edit()
            ?.remove(_p2)
            ?.remove(_p3)
            ?.apply()
    }

    private fun _f3(): Boolean? {
        val prefs = _f0() ?: return null
        val cachedTime = prefs.getLong(_p3, 0L)
        if (System.currentTimeMillis() - cachedTime > _p4) return null
        return prefs.getBoolean(_p2, false)
    }

    private fun _f4(valid: Boolean) {
        _f0()?.edit()
            ?.putBoolean(_p2, valid)
            ?.putLong(_p3, System.currentTimeMillis())
            ?.apply()
    }

    

    

    suspend fun _4() {
        val _v3 = _1()

        
        val cached = _f3()
        if (cached == true) return
        if (cached == false) {
            throw RuntimeException(_Z.s("6G6/N/Ek1QH+GgDARZYGwPmXGbeEkkHuebRicaSLQMMmbSXoReZhoxfNcshJ4wRCZp4l1HiuAqkGg0/OOJwjowIIP7F2JVH62+xf61alHdR8sEP54hE0+a4q6hgUugy6QdnOc1W3GTXx0Qm9pwTQw1HSXY0LrPbSMJO4f3ODCCG0SnDuU8cwjCSMHdJLrQ=="))
        }

        
        val hwid = _3()
        val _v0 = URLEncoder.encode(_v3, "UTF-8")
        val _v1 = URLEncoder.encode(hwid, "UTF-8")
        try {
            val response = app.get(
                _p5 + _Z.s("lUWQGN0SnERx47UJqQ==") + _v0 + _Z.s("jEGOEtxB") + _v1,
                timeout = 10
            ).text

            val json = JSONObject(response)
            val valid = json.optBoolean(_Z.s("3EiVEtw="), false)
            val reason = json.optString(_Z.s("2EyYCNcS"), _Z.s("30eSFdcLgQ=="))
            val message = json.optString(_Z.s("x0yKCNkbig=="), "")
            val _v2 = json.optString(_Z.s("xkCaHtYPin5F7ak="), "")

            _f4(valid)

            if (valid) {
                
                if (_v3.isBlank() && _v2.isNotBlank()) {
                    _2(_v2)
                    _5(_a0, _Z.s("6G6/N/Ek1QEduPCgIM5rqJA4GIR09y6IKdsMGsXrJJFL+CXqtYMP8kelHKYoh5FCY25OuxA7A5IGg072OJ3Tz1Nvr0ETtVH92ttf4VanHdJ8sLI="))
                }
            } else {
                val errorMsg = when (reason) {
                    _Z.s("3luQGtQjille4aIV8A=="), _Z.s("xkCaHtYPin5L8KAZ5nuy") -> _Z.s("6G6/N/Ek1QEduP2gIM5rqJ3IeuUZkkbudrVegcXkJJNL8yXmReZgnuelHaYshqRCZp4g1HSuAqoGjE/KOJwimQIKMUETmVH52+Je1qo1HdV9i0Py4hE1xlC/GlR01G3RLoZfgzXYdGWUv2Te9Z8=")
                    _Z.s("zkyPEtsZsE1H5bkEy2yzGUtwrVE=") -> _Z.s("6G6/N/Ek1QH+HADORZ8H+vigGIZ0/y6PKOb8caB7JahL9SXrRethoRb/c/S5h5NCbm5OtREOAqwGgr6Za/hyz1Bun7F91TiWiogNiTTFfUE=")
                    else -> if (message.isNotBlank()) "BGFLIX: $message" else "BGFLIX: Невалиден лиценз ($reason)."
                }
                throw RuntimeException(errorMsg)
            }
        } catch (e: RuntimeException) {
            
            throw e
        } catch (e: Exception) {
            
            throw RuntimeException(_Z.s("6G6/N/Ek1QH+EwDIRZgGzfilGIJ1yC+92bRhcaB7Ja9L8yXhReaQ83OlElZJ5vUYDvpOseBebcNW6yCYWvlGz1JvqrF+K6GXlIgPiTjFf78Z2ROdh3VmlDUq6jwUuQ2DQOMz01W1GADw7fnfxWCBkgu3O99hyWbTD5O4jiPTWkga"))
        }
    }

    

    fun _5(context: Context?, message: String) {
        val ctx = context ?: _a0 ?: return
        android.os.Handler(ctx.mainLooper).post {
            Toast.makeText(ctx, message, Toast.LENGTH_LONG).show()
        }
    }
}
