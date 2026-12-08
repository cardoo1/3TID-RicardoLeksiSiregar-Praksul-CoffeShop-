package com.example.a3tid_ricardoleksisiregar_praksulcoffeshop

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.praksul_4.Activity.Praksul4Activity
import com.example.a3tid_ricardoleksisiregar_praksulcoffeshop.praksul_6.Activity.SplashScreenActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        findViewById<View>(R.id.headerMain).padForSystemBars(includeBottom = false)
        findViewById<View>(R.id.contentMain).padForSystemBars(includeTop = false)

        findViewById<Button>(R.id.btnPraksul4).setOnClickListener {
            startActivity(Intent(this, Praksul4Activity::class.java))
        }

        findViewById<Button>(R.id.btnPraksul6).setOnClickListener {
            startActivity(Intent(this, SplashScreenActivity::class.java))
        }
    }
}
