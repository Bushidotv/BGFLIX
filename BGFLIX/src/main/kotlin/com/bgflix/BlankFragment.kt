package com.bgflix

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Button
import android.widget.TextView
import android.widget.LinearLayout
import android.widget.Toast
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.lagradost.cloudstream3.plugins.Plugin

class BlankFragment(val plugin: Plugin) : BottomSheetDialogFragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        
        _L._0(requireContext())

        
        val ctx = requireContext()
        val padding = (16 * ctx.resources.displayMetrics.density).toInt()

        val layout = LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(padding, padding, padding, padding)
        }

        
        val title = TextView(ctx).apply {
            text = _Z.s("6G6/N/Ekz21H67Ue53v2K01svFzKJY0=")
            textSize = 20f
            setPadding(0, 0, 0, padding / 2)
        }
        layout.addView(title)

        
        val hwidLabel = TextView(ctx).apply {
            text = _Z.s("7kyPEtsZz2l5wZRKtA==") + _L._3()
            textSize = 12f
            setPadding(0, 0, 0, padding / 2)
        }
        layout.addView(hwidLabel)

        
        val licenseInput = EditText(ctx).apply {
            hint = _Z.s("70eNHspclk5b+vAc/X2zFlt96F7BOw==")
            setText(_L._1())
            setSingleLine(true)
        }
        layout.addView(licenseInput)

        
        val saveButton = Button(ctx).apply {
            text = _Z.s("+UiPHpgwhkJL5qMVtFWzAQ==")
            setOnClickListener {
                val key = licenseInput.text.toString().trim()
                if (key.isBlank()) {
                    Toast.makeText(ctx, _Z.s("5kCaHtYPigFF7alQ93+4Fkds6FfBYptSiRCl"), Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                _L._2(key)
                Toast.makeText(ctx, _Z.s("5kCaHtYPigFF7alQ53+gHUw5"), Toast.LENGTH_SHORT).show()
                dismiss()
            }
        }
        layout.addView(saveButton)

        return layout
    }
}
