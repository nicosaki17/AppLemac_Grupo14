package com.example.applemac_grupo14.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    

    private const val BASE_URL =
        "https://raw.githubusercontent.com/nicosaki17/AppLemac_Grupo14/master/api/"

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}