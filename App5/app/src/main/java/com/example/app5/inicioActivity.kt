package com.example.app5

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.appcompat.widget.AppCompatEditText
import androidx.appcompat.widget.AppCompatButton


class inicioActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_inicio)

        val textoEnvio = findViewById<AppCompatEditText>(R.id.textoEnvio)
        val btnEnvio = findViewById<AppCompatButton>(R.id.btnEnvio)

        btnEnvio.setOnClickListener {

            val textoEnviado = textoEnvio.text.toString()

            if (textoEnviado.isNotEmpty()){
                val saludando = Intent(this, saludoActivity::class.java)
                saludando.putExtra("TEXTOS", textoEnviado)
                startActivity (saludando)
            }
//            println(textoEnviado)
//            println (textoEnvio.text.toString())


        }




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}