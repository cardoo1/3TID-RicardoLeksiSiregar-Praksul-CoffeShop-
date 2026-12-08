package com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.praksul_6.Activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.R
import com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.padForSystemBars
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        findViewById<View>(R.id.headerHome).padForSystemBars(includeBottom = false)
        findViewById<View>(R.id.contentHome).padForSystemBars(includeTop = false)

        // Baca data sesi dari SharedPreferences
        val prefs = getSharedPreferences(LoginActivity.PREF_NAME, MODE_PRIVATE)
        val username = prefs.getString(LoginActivity.KEY_USERNAME, "-") ?: "-"
        val loginTime = prefs.getLong(LoginActivity.KEY_LOGIN_TIME, 0L)

        val formatter = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.forLanguageTag("id-ID"))
        val loginText = if (loginTime > 0) formatter.format(Date(loginTime)) else "-"

        findViewById<TextView>(R.id.tvAvatar).text = username.take(1).uppercase()
        findViewById<TextView>(R.id.tvWelcome).text = username
        findViewById<TextView>(R.id.tvInfoUsername).text = username
        findViewById<TextView>(R.id.tvInfoLoginTime).text = loginText

        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            MaterialAlertDialogBuilder(this)
                .setTitle("Keluar dari akun?")
                .setMessage("Sesi login akan dihapus dari SharedPreferences.")
                .setPositiveButton("Ya, Keluar") { _, _ ->
                    prefs.edit { clear() }
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }
}
