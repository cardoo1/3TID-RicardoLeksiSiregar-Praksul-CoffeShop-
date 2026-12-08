package com.example.a3tid_ricardoleksisiregar_praksulcoffeshop

import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * Menambah padding sebesar status bar / navigation bar / keyboard
 * supaya konten tidak tertutup (edge-to-edge).
 */
fun View.padForSystemBars(includeTop: Boolean = true, includeBottom: Boolean = true) {
    val l = paddingLeft
    val t = paddingTop
    val r = paddingRight
    val b = paddingBottom
    ViewCompat.setOnApplyWindowInsetsListener(this) { v, insets ->
        val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
        val ime = insets.getInsets(WindowInsetsCompat.Type.ime())
        v.setPadding(
            l + bars.left,
            t + if (includeTop) bars.top else 0,
            r + bars.right,
            b + if (includeBottom) maxOf(bars.bottom, ime.bottom) else 0
        )
        insets
    }
}
