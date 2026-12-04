package com.example.applemac_grupo14.data.remote

import retrofit2.http.GET

interface ApiService {
    @GET("actividades.json")
    suspend fun obtenerActividades(): List<ActividadDto>
}