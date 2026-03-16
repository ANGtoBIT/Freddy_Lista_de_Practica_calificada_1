package com.example.reservacupos

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val viewModel: CupViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textViewCupos = findViewById<TextView>(R.id.textViewCupos)
        val buttonReservar = findViewById<Button>(R.id.buttonReservar)

        // Observa el numero de cupos
        viewModel.cupos.observe(this) { cupos ->
            textViewCupos.text = if (cupos > 0) {
                "Cupos disponibles: $cupos"
            } else {
                "Agotado"
            }
        }

        // Observa si está agotado
        viewModel.agotado.observe(this) { agotado ->
            buttonReservar.isEnabled = !agotado
        }

        // Acción del boton
        buttonReservar.setOnClickListener {
            viewModel.reservar()
        }
    }
}