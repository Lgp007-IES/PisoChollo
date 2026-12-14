package com.example.pisochollo.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.pisochollo.R

class LoginActivity : AppCompatActivity() {

    companion object {
        const val MYUSER = "admin"
        const val MYPASS = "1234"
    }

    private lateinit var etUsuario: EditText
    private lateinit var etPassword: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etUsuario = findViewById(R.id.etUsuario)
        etPassword = findViewById(R.id.etPassword)
        val btnValidar = findViewById<Button>(R.id.btnValidar)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)

        btnValidar.setOnClickListener {
            iniciarLogin()
        }

        btnRegistrar.setOnClickListener {
            mostrarDialogoRegistro()
        }
    }

    private fun iniciarLogin() {
        val usuario = etUsuario.text.toString().trim()
        val password = etPassword.text.toString().trim()

        if (estaLogeado(usuario, password)) {
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("EXTRA_USER", usuario)
            startActivity(intent)
            finish()
        } else {
            Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
        }
    }

    private fun estaLogeado(usuario: String, password: String): Boolean {
        return usuario == MYUSER && password == MYPASS
    }

    private fun mostrarDialogoRegistro() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 30, 50, 10)
        }

        val etNuevoUsuario = EditText(this).apply { hint = "Nombre de usuario" }
        val etNuevaPass = EditText(this).apply {
            hint = "Contraseña"
            inputType = android.text.InputType.TYPE_CLASS_TEXT or
                    android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
        }

        layout.addView(etNuevoUsuario)
        layout.addView(etNuevaPass)

        AlertDialog.Builder(this)
            .setTitle("Crear cuenta en PisoChollo")
            .setView(layout)
            .setPositiveButton("Registrar") { _, _ ->
                val nombre = etNuevoUsuario.text.toString().trim()
                if (nombre.isNotEmpty()) {
                    Toast.makeText(this, "Usuario '$nombre' registrado correctamente", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Introduce al menos un nombre de usuario", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
