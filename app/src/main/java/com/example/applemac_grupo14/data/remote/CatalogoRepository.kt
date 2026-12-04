package com.example.applemac_grupo14.data

import com.example.applemac_grupo14.data.remote.ActividadDto
import com.example.applemac_grupo14.data.remote.ApiService

class CatalogoRepository(private val api: ApiService) {
    suspend fun obtenerActividades(): List<ActividadDto> = api.obtenerActividades()
}