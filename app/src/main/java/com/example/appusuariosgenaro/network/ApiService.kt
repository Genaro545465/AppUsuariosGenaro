package com.example.appusuariosgenaro.network

import com.example.appusuariosgenaro.model.Usuario
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    // Petición GET para obtener la lista de usuarios
    @GET("api/usuarios")
    suspend fun obtenerUsuarios(): List<Usuario>

    // Petición POST para enviar un nuevo usuario
    @POST("api/usuarios")
    suspend fun crearUsuario(@Body usuario: Usuario): Response<Usuario>
}