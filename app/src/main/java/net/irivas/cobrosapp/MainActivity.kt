package net.irivas.cobrosapp

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import net.irivas.cobrosapp.ui.HistorialCobrosActivity
import net.irivas.cobrosapp.ui.ListarComerciantesActivity
import net.irivas.cobrosapp.ui.ListarPuestosActivity
import net.irivas.cobrosapp.ui.FormularioCobroActivity
import net.irivas.cobrosapp.ui.LoginActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<ImageView>(R.id.btnCerrarSesion).setOnClickListener {
            mostrarDialogoCerrarSesion()
        }

        findViewById<Button>(R.id.btnListarComerciantes).setOnClickListener {
            startActivity(Intent(this, ListarComerciantesActivity::class.java))
        }

        findViewById<Button>(R.id.btnRegistrarPuesto).setOnClickListener {
            startActivity(Intent(this, ListarPuestosActivity::class.java))
        }

        findViewById<Button>(R.id.btnRegistrarCobro).setOnClickListener {
            startActivity(Intent(this, FormularioCobroActivity::class.java))
        }

        findViewById<Button>(R.id.btnHistorial).setOnClickListener {
            startActivity(Intent(this, HistorialCobrosActivity::class.java))
        }

        findViewById<Button>(R.id.btnCerrarSesion).setOnClickListener {
            mostrarDialogoCerrarSesion()
        }
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                mostrarDialogoCerrarSesion()
            }
        })
    }
    private fun mostrarDialogoCerrarSesion() {
        AlertDialog.Builder(this)
            .setTitle("Cerrar sesión")
            .setMessage("¿Estás seguro de que deseas cerrar sesión?")
            .setPositiveButton("Sí.") { _, _ ->
                cerrarSesionYVolverALogin()
            }
            .setNegativeButton("Cancelar", null)
            .setCancelable(true)
            .show()
    }

    private fun cerrarSesionYVolverALogin() {

        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        finish()
    }
}

