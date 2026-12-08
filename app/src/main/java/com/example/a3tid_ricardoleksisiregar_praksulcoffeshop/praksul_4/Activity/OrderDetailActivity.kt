package com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.praksul_4.Activity

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.R
import com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.padForSystemBars
import com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.praksul_4.Model.toRupiah
import com.google.android.material.snackbar.Snackbar

class OrderDetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_CUSTOMER = "extra_customer"
        const val EXTRA_EMOJI = "extra_emoji"
        const val EXTRA_COFFEE_NAME = "extra_coffee_name"
        const val EXTRA_PRICE = "extra_price"
        const val EXTRA_QTY = "extra_qty"
    }

    private val tag = "OrderDetailLifecycle"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_order_detail)

        findViewById<View>(R.id.headerDetail).padForSystemBars(includeBottom = false)
        findViewById<View>(R.id.contentDetail).padForSystemBars(includeTop = false)

        Log.d(tag, "onCreate")

        // Menerima data dari Intent
        val customer = intent.getStringExtra(EXTRA_CUSTOMER) ?: "-"
        val emoji = intent.getStringExtra(EXTRA_EMOJI) ?: "☕"
        val coffeeName = intent.getStringExtra(EXTRA_COFFEE_NAME) ?: "-"
        val price = intent.getIntExtra(EXTRA_PRICE, 0)
        val qty = intent.getIntExtra(EXTRA_QTY, 1)

        findViewById<TextView>(R.id.tvOrderNo).text = "Pesanan #CS-${(1000..9999).random()}"
        findViewById<TextView>(R.id.tvDetailEmoji).text = emoji
        findViewById<TextView>(R.id.tvDetailCustomer).text = customer
        findViewById<TextView>(R.id.tvDetailCoffee).text = coffeeName
        findViewById<TextView>(R.id.tvDetailQty).text = "$qty porsi"
        findViewById<TextView>(R.id.tvDetailPrice).text = price.toRupiah()
        findViewById<TextView>(R.id.tvDetailTotal).text = (price * qty).toRupiah()

        // Snackbar: pesanan diterima
        Snackbar.make(
            findViewById(R.id.main),
            "Pesanan atas nama $customer diterima",
            Snackbar.LENGTH_LONG
        ).show()

        // finish(): hapus Activity ini dari stack, kembali ke menu
        findViewById<Button>(R.id.btnKembali).setOnClickListener {
            finish()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(tag, "onStart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(tag, "onDestroy")
    }
}
