package com.example.validadorfortalezacontrasena;
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class PasswordViewModel : ViewModel() {

    private val _fortaleza = MutableLiveData<String>()
    val fortaleza: LiveData<String> get() = _fortaleza

    fun evaluar(password: String) {
        _fortaleza.value = when {
            password.length < 5 -> "Corta"
            password.length in 5..10 -> "Media"
            else -> "Fuerte"
        }
    }
}