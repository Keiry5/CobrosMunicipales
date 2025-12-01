package net.irivas.cobrosapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import net.irivas.cobrosapp.MainActivity
import net.irivas.cobrosapp.R

class CredencialesActivity: AppCompatActivity() {

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_credenciales)

            val usuario = findViewById<EditText>(R.id.elUsuario)
            val pass = findViewById<EditText>(R.id.agContraseña)
            val btn = findViewById<Button>(R.id.btnIniciar)

            btn.setOnClickListener {

                val u = usuario.text.toString()
                val p = pass.text.toString()

                if (u.isEmpty() || p.isEmpty()) {
                    Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                if (u == "rosa" && p == "1234") {
                    startActivity(Intent(this, MainActivity::class.java))

                } else {
                    Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }