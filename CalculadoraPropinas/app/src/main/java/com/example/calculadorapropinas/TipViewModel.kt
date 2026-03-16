package com.example.calculadorapropinas

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TipViewModel : ViewModel() {

    private val _propina = MutableLiveData<Double>()
    val propina: LiveData<Double> get() = _propina

    private val _total = MutableLiveData<Double>()
    val total: LiveData<Double> get() = _total

    fun calcularPropina(monto: Double, nivel: String) {
        val porcentaje = when (nivel) {
            "Bueno" -> 0.15
            "Regular" -> 0.10
            "Malo" -> 0.05
            else -> 0.0
        }
        val propinaCalculada = monto * porcentaje
        _propina.value = propinaCalculada
        _total.value = monto + propinaCalculada
    }
}