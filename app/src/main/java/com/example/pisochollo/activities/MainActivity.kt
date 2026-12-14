package com.example.pisochollo.activities

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.pisochollo.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvDatosUsuario = findViewById<TextView>(R.id.tvDatosUsuario)
        val usuarioRecibido = intent.getStringExtra("EXTRA_USER") ?: "Invitado"
        tvDatosUsuario.text = "Hola, $usuarioRecibido"
    }
}
