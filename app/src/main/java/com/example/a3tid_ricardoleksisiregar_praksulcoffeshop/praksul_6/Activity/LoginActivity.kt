package com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.praksul_6.Activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.R
import com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.padForSystemBars
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class LoginActivity : AppCompatActivity() {

    companion object {
        const val PREF_NAME = "session_pref"
        const val KEY_IS_LOGGED_IN = "is_logged_in"
        const val KEY_USERNAME = "username"
        const val KEY_LOGIN_TIME = "login_time"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        findViewById<View>(R.id.headerLogin).padForSystemBars(includeBottom = false)
        findViewById<View>(R.id.contentLogin).padForSystemBars(includeTop = false)

        val tilUsername = findViewById<TextInputLayout>(R.id.tilUsername)
        val tilPassword = findViewById<TextInputLayout>(R.id.tilPassword)
        val etUsername = findViewById<TextInputEditText>(R.id.etUsername)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString()

            tilUsername.error = when {
                username.isEmpty() -> "Username wajib diisi"
                username.length < 3 -> "Username minimal 3 karakter"
                else -> null
            }
            tilPassword.error = when {
                password.isEmpty() -> "Password wajib diisi"
                password.length < 6 -> "Password minimal 6 karakter"
                else -> null
            }
            if (tilUsername.error != null || tilPassword.error != null) return@setOnClickListener

            // Simpan status login, username, dan waktu login ke SharedPreferences
            getSharedPreferences(PREF_NAME, MODE_PRIVATE).edit {
                putBoolean(KEY_IS_LOGGED_IN, true)
                putString(KEY_USERNAME, username)
                putLong(KEY_LOGIN_TIME, System.currentTimeMillis())
            }

            Toast.makeText(this, "Login berhasil", Toast.LENGTH_SHORT).show()

            // Redirect otomatis ke Home
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }
    }
}
