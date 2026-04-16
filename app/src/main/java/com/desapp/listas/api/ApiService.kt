package com.desapp.listas.api

import com.desapp.listas.model.Usuario
import retrofit2.http.GET

interface ApiService {
    @GET("usuarios") suspend fun getUsuarios(): List<Usuario>
}
