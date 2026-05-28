package com.example.appusuariosgenaro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appusuariosgenaro.model.Usuario
import com.example.appusuariosgenaro.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class UsuariosViewModel : ViewModel() {

    private val _usuarios = MutableStateFlow<List<Usuario>>(emptyList())
    val usuarios: StateFlow<List<Usuario>> = _usuarios

    private val _mensajeError = MutableStateFlow<String?>(null)
    val mensajeError: StateFlow<String?> = _mensajeError

    init {
        obtenerListaDeUsuarios()
    }

    fun obtenerListaDeUsuarios() {
        viewModelScope.launch {
            try {
                val lista = RetrofitClient.apiService.obtenerUsuarios()
                _usuarios.value = lista
            } catch (e: Exception) {
                _mensajeError.value = "Error al conectar con el servidor"
            }
        }
    }

    fun limpiarError() {
        _mensajeError.value = null
    }
}