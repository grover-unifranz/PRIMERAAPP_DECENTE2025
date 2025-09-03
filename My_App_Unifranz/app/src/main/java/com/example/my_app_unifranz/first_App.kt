package com.example.my_app_unifranz

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.appcompat.widget.AppCompatButton
import android.util.Log
import androidx.appcompat.widget.AppCompatEditText
import android.content.Intent



class first_App : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_first_app)
        val btnInicio = findViewById<AppCompatButton>(R.id.btnInicio)
        val textoNombre = findViewById<AppCompatEditText>(R.id.textoNombre)




        btnInicio.setOnClickListener {
            //Log.i("respuesta del boton Inicio", "Probando actividad")

//            println (textoNombre.text.toString())

            val nombre = textoNombre.text.toString()
            if (nombre.isNotEmpty()){
                val intent = Intent(this, SaludoActivity::class.java)
                intent.putExtra("EXTRA_NAME", nombre)


                startActivity(intent)
            }


        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}