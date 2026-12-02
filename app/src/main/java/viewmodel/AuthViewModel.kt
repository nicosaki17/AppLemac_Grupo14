package com.example.applemac_grupo14.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.applemac_grupo14.data.AppDatabase
import com.example.applemac_grupo14.data.UsuarioRepository
import com.example.applemac_grupo14.model.Usuario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = UsuarioRepository(AppDatabase.obtener(app).usuarioDao())

    private val _usuarioActual = MutableStateFlow<Usuario?>(null)
    val usuarioActual: StateFlow<Usuario?> = _usuarioActual.asStateFlow()

    fun login(alias: String, contrasena: String, resultado: (Usuario?) -> Unit) {
        viewModelScope.launch {
            val usuario = repo.login(alias, contrasena)
            _usuarioActual.value = usuario
            resultado(usuario)
        }
    }

    fun registrar(alias: String, contrasena: String, resultado: (Usuario?) -> Unit) {
        viewModelScope.launch {
            val usuario = repo.registrar(alias, contrasena)
            _usuarioActual.value = usuario
            resultado(usuario)
        }
    }

    fun guardarRecordatorio(activo: Boolean, hora: String) {
        viewModelScope.launch {
            val actual = _usuarioActual.value ?: return@launch
            val nuevo = actual.copy(recordatorioActivo = activo, horaRecordatorio = hora)
            repo.actualizar(nuevo)
            _usuarioActual.value = nuevo
        }
    }

    fun cerrarSesion() {
        _usuarioActual.value = null
    }
}