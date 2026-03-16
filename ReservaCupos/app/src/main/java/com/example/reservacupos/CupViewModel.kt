package com.example.reservacupos

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CupViewModel : ViewModel() {
    private val _cupos = MutableLiveData(10)
    val cupos: LiveData<Int> get() = _cupos

    private val _agotado = MutableLiveData(false)
    val agotado: LiveData<Boolean> get() = _agotado

    fun reservar() {
        val actual = _cupos.value ?: 0
        if (actual > 0) {
            _cupos.value = actual - 1
            if (_cupos.value == 0) {
                _agotado.value = true
            }
        }
    }
}