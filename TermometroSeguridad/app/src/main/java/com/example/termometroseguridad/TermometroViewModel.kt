package com.example.termometroseguridad

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TermometroViewModel : ViewModel() {

    private val _estado = MutableLiveData<String>()
    val estado: LiveData<String> = _estado

    fun verificarTemperatura(temp: Int) {
        if (temp <= 80) {
            _estado.value = "Normal"
        } else {
            _estado.value = "Alerta: Sobrecalentamiento"
        }
    }
}
