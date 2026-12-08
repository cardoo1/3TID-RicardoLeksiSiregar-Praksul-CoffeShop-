package com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.praksul_4.Activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.R
import com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.padForSystemBars
import com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.praksul_4.Model.CoffeeMenu
import com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.praksul_4.Model.toRupiah
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class Praksul4Activity : AppCompatActivity() {

    private val tag = "Praksul4Lifecycle"

    private val menuList = listOf(
        CoffeeMenu("☕", "Espresso", "Kopi Hitam", "Kopi hitam pekat dengan crema tebal.", 18000),
        CoffeeMenu("🥤", "Americano", "Kopi Hitam", "Espresso dengan air panas, ringan dan segar.", 20000),
        CoffeeMenu("🥛", "Caffe Latte", "Kopi Susu", "Espresso dengan susu steamed yang lembut.", 25000),
        CoffeeMenu("☁️", "Cappuccino", "Kopi Susu", "Espresso, susu, dan busa susu yang tebal.", 25000),
        CoffeeMenu("🍫", "Mocha", "Kopi Cokelat", "Perpaduan espresso, cokelat, dan susu.", 28000),
        CoffeeMenu("🍮", "Caramel Macchiato", "Kopi Manis", "Susu vanila dengan espresso dan saus karamel.", 30000),
        CoffeeMenu("🧊", "Es Kopi Susu", "Kopi Dingin", "Kopi susu gula aren dengan es batu.", 22000),
        CoffeeMenu("🍵", "Matcha Latte", "Non-Kopi", "Teh hijau matcha dengan susu, tanpa kafein kopi.", 27000)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_praksul4)

        findViewById<View>(R.id.headerPraksul4).padForSystemBars(includeBottom = false)
        findViewById<View>(R.id.containerMenu).padForSystemBars(includeTop = false)

        Log.d(tag, "onCreate")

        // finish(): tutup Activity ini dan hapus dari stack
        findViewById<ImageView>(R.id.ivBack).setOnClickListener { finish() }

        val container = findViewById<LinearLayout>(R.id.containerMenu)
        menuList.forEach { menu -> container.addView(createMenuCard(container, menu)) }
    }

    /** Membuat satu MaterialCardView menu dari layout item_coffee_menu. */
    private fun createMenuCard(parent: LinearLayout, menu: CoffeeMenu): View {
        val card = layoutInflater.inflate(R.layout.item_coffee_menu, parent, false)

        card.findViewById<TextView>(R.id.tvEmoji).text = menu.emoji
        card.findViewById<TextView>(R.id.tvName).text = menu.name
        card.findViewById<TextView>(R.id.tvCategory).text = menu.category.uppercase()
        card.findViewById<TextView>(R.id.tvDesc).text = menu.description
        card.findViewById<TextView>(R.id.tvPrice).text = menu.price.toRupiah()

        var qty = 1
        val tvQty = card.findViewById<TextView>(R.id.tvQty)

        card.findViewById<Button>(R.id.btnMinus).setOnClickListener {
            if (qty > 1) {
                qty--
                tvQty.text = qty.toString()
            }
        }

        card.findViewById<Button>(R.id.btnPlus).setOnClickListener {
            if (qty < 10) {
                qty++
                tvQty.text = qty.toString()
            } else {
                Snackbar.make(findViewById(R.id.main), "Maksimal 10 porsi per menu", Snackbar.LENGTH_SHORT).show()
            }
        }

        card.findViewById<Button>(R.id.btnOrder).setOnClickListener {
            onOrderClicked(menu, qty)
        }

        return card
    }

    private fun onOrderClicked(menu: CoffeeMenu, qty: Int) {
        val root = findViewById<View>(R.id.main)
        val tilCustomer = findViewById<TextInputLayout>(R.id.tilCustomer)
        val etCustomer = findViewById<TextInputEditText>(R.id.etCustomer)
        val customer = etCustomer.text.toString().trim()

        // Snackbar: peringatan input kosong
        if (customer.isEmpty()) {
            tilCustomer.error = "Nama pemesan wajib diisi"
            Snackbar.make(root, "Isi nama pemesan terlebih dahulu", Snackbar.LENGTH_LONG)
                .setAction("OK") { etCustomer.requestFocus() }
                .show()
            return
        }
        tilCustomer.error = null

        val total = menu.price * qty

        // MaterialAlertDialog: konfirmasi pesanan
        MaterialAlertDialogBuilder(this)
            .setTitle("Konfirmasi Pesanan")
            .setMessage(
                "Pemesan : $customer\n\n" +
                    "${menu.emoji} ${menu.name} x $qty\n" +
                    "Total : ${total.toRupiah()}\n\n" +
                    "Lanjutkan pesanan?"
            )
            .setPositiveButton("Ya, Pesan") { _, _ ->
                // Intent: kirim data ke OrderDetailActivity
                val intent = Intent(this, OrderDetailActivity::class.java).apply {
                    putExtra(OrderDetailActivity.EXTRA_CUSTOMER, customer)
                    putExtra(OrderDetailActivity.EXTRA_EMOJI, menu.emoji)
                    putExtra(OrderDetailActivity.EXTRA_COFFEE_NAME, menu.name)
                    putExtra(OrderDetailActivity.EXTRA_PRICE, menu.price)
                    putExtra(OrderDetailActivity.EXTRA_QTY, qty)
                }
                startActivity(intent)
            }
            .setNegativeButton("Batal") { _, _ ->
                Snackbar.make(root, "Pesanan ${menu.name} dibatalkan", Snackbar.LENGTH_SHORT).show()
            }
            .show()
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
