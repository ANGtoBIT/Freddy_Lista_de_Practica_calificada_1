package com.example.termometroseguridad

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val viewModel: TermometroViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextTemp = findViewById<EditText>(R.id.editTextTemp)
        val buttonVerificar = findViewById<Button>(R.id.buttonVerificar)
        val textViewEstado = findViewById<TextView>(R.id.textViewEstado)

        viewModel.estado.observe(this) { estado ->
            textViewEstado.text = estado
            textViewEstado.setTextColor(
                if (estado == "Normal") Color.BLUE else Color.RED
            )
        }

        buttonVerificar.setOnClickListener {
            val temp = editTextTemp.text.toString().toIntOrNull()
            if (temp != null) {
                viewModel.verificarTemperatura(temp)
            } else {
                textViewEstado.text = "Ingrese un número válido"
                textViewEstado.setTextColor(Color.GRAY)
            }
        }
    }
}