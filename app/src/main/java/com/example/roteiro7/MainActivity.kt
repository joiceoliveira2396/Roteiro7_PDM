package com.example.roteiro7

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_IMG_RES = "EXTRA_IMG_RES"
        const val EXTRA_TEXTO  = "EXTRA_TEXTO"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val bt: Button = findViewById(R.id.botaoDetalhe)
        val tv: TextView = findViewById(R.id.textView)

        bt.setOnClickListener {
            val texto = tv.text?.toString().orEmpty()
            val intent = Intent(this, DetalhesActivity::class.java).apply {
                putExtra(EXTRA_IMG_RES, R.drawable.avatar2)
                putExtra(EXTRA_TEXTO,texto)
            }
            startActivity(intent) }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}