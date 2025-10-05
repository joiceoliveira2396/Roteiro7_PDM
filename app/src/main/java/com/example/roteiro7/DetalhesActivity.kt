package com.example.roteiro7

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalhesActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NOME    = "EXTRA_NOME"
        const val EXTRA_TEL     = "EXTRA_TEL"
        const val EXTRA_EMAIL   = "EXTRA_EMAIL"
        const val EXTRA_URL     = "EXTRA_URL"
        const val EXTRA_IMG_RES = "EXTRA_IMG_RES"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhes)

        val txtNome      = findViewById<TextView>(R.id.txtNome)
        val txtSubtitulo = findViewById<TextView>(R.id.txtSubtitulo)
        val avatar       = findViewById<ImageView>(R.id.avatarDetalhe)

        val icPhone      = findViewById<ImageView>(R.id.phone)
        val icEmail      = findViewById<ImageView>(R.id.email)
        val icLinkedin   = findViewById<ImageView>(R.id.linkedin)

        val txtTelefone  = findViewById<TextView>(R.id.txtTelefone)
        val txtEmail     = findViewById<TextView>(R.id.txtEmail)
        val txtLinkedin  = findViewById<TextView>(R.id.txtLinkedin)

        val btnShare     = findViewById<Button>(R.id.btnVoltar) // mantendo seu id


        val nome   = intent.getStringExtra(EXTRA_NOME) ?: txtNome.text.toString()
        val tel    = intent.getStringExtra(EXTRA_TEL) ?: txtTelefone.text.toString()
        val email  = intent.getStringExtra(EXTRA_EMAIL) ?: txtEmail.text.toString()
        val url    = intent.getStringExtra(EXTRA_URL) ?: txtLinkedin.text.toString()
        val imgRes = intent.getIntExtra(EXTRA_IMG_RES, 0)

        txtNome.text = if (nome.isNotBlank()) "Sobre $nome" else "Sobre"

        if (imgRes != 0) avatar.setImageResource(imgRes)

        fun normalizePhone(raw: String): String =
            raw.filter { it.isDigit() || it == '+' }

        fun normalizeUrl(raw: String): String =
            if (raw.startsWith("http://") || raw.startsWith("https://")) raw else "https://$raw"

        val dialClick = { _: android.view.View ->
            val uri = Uri.parse("tel:${normalizePhone(tel)}")
            startActivity(Intent(Intent.ACTION_DIAL, uri))
        }
        icPhone.setOnClickListener(dialClick)
        txtTelefone.setOnClickListener(dialClick)

        val emailClick = { _: android.view.View ->
            val uri = Uri.parse("mailto:$email")
            startActivity(Intent(Intent.ACTION_SENDTO, uri))
        }
        icEmail.setOnClickListener(emailClick)
        txtEmail.setOnClickListener(emailClick)

        val webClick = { _: android.view.View ->
            val view = Intent(Intent.ACTION_VIEW, Uri.parse(normalizeUrl(url)))
            startActivity(view)
        }
        icLinkedin.setOnClickListener(webClick)
        txtLinkedin.setOnClickListener(webClick)

        btnShare.setOnClickListener {
            val shareText = buildString {
                appendLine("Contato de ${if (nome.isBlank()) "Profissional" else nome}:")
                appendLine("Telefone: $tel")
                appendLine("E-mail: $email")
                append("Site/LinkedIn: $url")
            }
            val share = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, shareText)
            }
            startActivity(Intent.createChooser(share, "Compartilhar via"))
        }

        if (txtSubtitulo.text.isNullOrBlank()) {
            txtSubtitulo.text = "Engenheira Agrimensora e Cartógrafa"
        }
    }
}