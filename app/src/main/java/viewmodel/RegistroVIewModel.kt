package com.example.applemac_grupo14.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.applemac_grupo14.data.AppDatabase
import com.example.applemac_grupo14.data.RegistroRepository
import com.example.applemac_grupo14.model.Registro
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class RegistroViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = RegistroRepository(AppDatabase.obtener(app).registroDao())
    private val idUsuario = MutableStateFlow(-1)

    // Se actualiza sola cada vez que cambia la tabla (Room emite un Flow)
    val registros: StateFlow<List<Registro>> = idUsuario
        .flatMapLatest { repo.observar(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setUsuario(id: Int) {
        idUsuario.value = id
    }

    fun guardar(registro: Registro) {
        viewModelScope.launch { repo.insertar(registro) }
    }

    fun actualizar(registro: Registro) {
        viewModelScope.launch { repo.actualizar(registro) }
    }

    fun eliminar(registro: Registro) {
        viewModelScope.launch { repo.eliminar(registro) }
    }
}