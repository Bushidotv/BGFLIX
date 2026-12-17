package com.bgflix

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import com.lagradost.cloudstream3.plugins.CloudstreamPlugin
import com.lagradost.cloudstream3.plugins.Plugin

@CloudstreamPlugin
class BGFLIXPlugin: Plugin() {
    private var activity: AppCompatActivity? = null

    companion object {
        val LICENSE_PREF_KEY = _Z.s("yE6fF9EEsE1H67Ue53uJE01h")
    }

    override fun load(context: Context) {
        activity = context as? AppCompatActivity

        
        _L._0(context)

        
        registerMainAPI(BGFLIXProvider())

        openSettings = {
            val frag = BlankFragment(this)
            activity?.let {
                frag.show(it.supportFragmentManager, _Z.s("6G6/N/EkvERa/Lke820="))
            }
        }
    }
}
