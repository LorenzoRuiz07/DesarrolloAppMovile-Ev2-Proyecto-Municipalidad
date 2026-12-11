package com.duoc.aplicacionmunicipalidad.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    // Base URL del API group "municipalidad" de Xano (usuarios y requerimientos).
    // Reemplaza REEMPLAZAR por el código de tu grupo, por ejemplo "api:AbCd1234". Debe terminar en "/".
    private const val URL_BASE = "https://x8ki-letl-twmt.n7.xano.io/api:YKMzIn-u/"

    val api: MunicipalidadApi by lazy {
        Retrofit.Builder()
            .baseUrl(URL_BASE)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MunicipalidadApi::class.java)
    }
}
