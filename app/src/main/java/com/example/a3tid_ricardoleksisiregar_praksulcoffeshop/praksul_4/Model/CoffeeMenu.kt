package com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.praksul_4.Model

import java.util.Locale

data class CoffeeMenu(
    val emoji: String,
    val name: String,
    val category: String,
    val description: String,
    val price: Int
)

/** Contoh: 25000 -> "Rp 25.000" */
fun Int.toRupiah(): String =
    "Rp " + String.format(Locale.US, "%,d", this).replace(',', '.')
