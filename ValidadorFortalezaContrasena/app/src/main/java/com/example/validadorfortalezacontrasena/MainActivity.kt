package com.example.validadorfortalezacontrasena;

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    private val viewModel: PasswordViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextPassword = findViewById<EditText>(R.id.editTextPassword)
        val textViewFortaleza = findViewById<TextView>(R.id.textViewFortaleza)

        // Observa cambios en la fortaleza
        viewModel.fortaleza.observe(this) { nivel ->
            textViewFortaleza.text = "Fortaleza: $nivel"
        }

        // Listener en tiempo real
        editTextPassword.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                viewModel.evaluar(s.toString())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }
}