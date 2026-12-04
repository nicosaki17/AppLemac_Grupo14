package com.example.applemac_grupo14.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.applemac_grupo14.data.CatalogoRepository
import com.example.applemac_grupo14.data.remote.ActividadDto
import com.example.applemac_grupo14.data.remote.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class CatalogoUiState(
    val cargando: Boolean = false,
    val datos: List<ActividadDto> = emptyList(),
    val error: String? = null
)

class CatalogoViewModel : ViewModel() {
    private val repository = CatalogoRepository(RetrofitClient.api)

    private val _uiState = MutableStateFlow(CatalogoUiState())
    val uiState: StateFlow<CatalogoUiState> = _uiState.asStateFlow()

    fun cargar() {
        viewModelScope.launch {
            _uiState.value = CatalogoUiState(cargando = true)
            try {
                val resultado = repository.obtenerActividades()
                _uiState.value = CatalogoUiState(datos = resultado)
            } catch (e: Exception) {
                _uiState.value = CatalogoUiState(
                    error = "No fue posible cargar el catálogo. Revisa tu conexión."
                )
            }
        }
    }
}