package com.example.app5

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.TextView

class saludoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_saludo)
        val saludo = findViewById<TextView>(R.id.saludo)
//        val pepe:String = intent.extras("TEXTOS")
//        val pepe: String = intent.extras?.getString("TEXTOS").orEmpty()
//        val gro: String = intent.extras?.getString("TEXTOS").orEmpty()

        val gro = intent.getStringExtra("TEXTOS")

        saludo.text = "hola $gro"



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}