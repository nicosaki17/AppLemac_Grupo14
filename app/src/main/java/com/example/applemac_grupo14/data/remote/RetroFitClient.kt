package com.example.applemac_grupo14.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // Debe terminar en "/"
    private const val BASE_URL =
        "https://raw.githubusercontent.com/TU_USUARIO/TU_REPO/master/api/"

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}