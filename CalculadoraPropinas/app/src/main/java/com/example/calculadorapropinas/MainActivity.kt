package com.example.calculadorapropinas
import com.example.calculadorapropinas.R
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    private val viewModel: TipViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextMonto = findViewById<EditText>(R.id.editTextMonto)
        val buttonBueno = findViewById<Button>(R.id.buttonBueno)
        val buttonRegular = findViewById<Button>(R.id.buttonRegular)
        val buttonMalo = findViewById<Button>(R.id.buttonMalo)
        val textViewPropina = findViewById<TextView>(R.id.textViewPropina)
        val textViewTotal = findViewById<TextView>(R.id.textViewTotal)

        // Observa los resultados
        viewModel.propina.observe(this) { propina ->
            textViewPropina.text = "Propina: S/. %.2f".format(propina)
        }

        viewModel.total.observe(this) { total ->
            textViewTotal.text = "Total a pagar: S/. %.2f".format(total)
        }

        // Acciones de los botones
        buttonBueno.setOnClickListener {
            val monto = editTextMonto.text.toString().toDoubleOrNull()
            if (monto != null) viewModel.calcularPropina(monto, "Bueno")
        }

        buttonRegular.setOnClickListener {
            val monto = editTextMonto.text.toString().toDoubleOrNull()
            if (monto != null) viewModel.calcularPropina(monto, "Regular")
        }

        buttonMalo.setOnClickListener {
            val monto = editTextMonto.text.toString().toDoubleOrNull()
            if (monto != null) viewModel.calcularPropina(monto, "Malo")
        }
    }
}