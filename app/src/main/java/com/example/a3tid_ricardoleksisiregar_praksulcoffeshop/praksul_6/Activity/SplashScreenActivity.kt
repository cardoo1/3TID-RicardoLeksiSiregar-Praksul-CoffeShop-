package com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.praksul_6.Activity

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.R
import com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.padForSystemBars
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash_screen)
        findViewById<android.view.View>(R.id.main).padForSystemBars()

        val tvStatus = findViewById<TextView>(R.id.tvSplashStatus)

        lifecycleScope.launch {
            // Tahan splash sebentar
            delay(1500)

            // Cek sesi login di SharedPreferences
            val prefs = getSharedPreferences(LoginActivity.PREF_NAME, MODE_PRIVATE)
            val isLoggedIn = prefs.getBoolean(LoginActivity.KEY_IS_LOGGED_IN, false)
            val username = prefs.getString(LoginActivity.KEY_USERNAME, "")

            tvStatus.text = if (isLoggedIn) {
                "Sesi ditemukan, selamat datang kembali $username!"
            } else {
                "Belum ada sesi, silakan login."
            }
            delay(1000)

            // Redirect berdasarkan status login
            val target = if (isLoggedIn) HomeActivity::class.java else LoginActivity::class.java
            startActivity(Intent(this@SplashScreenActivity, target))
            finish()
        }
    }
}
