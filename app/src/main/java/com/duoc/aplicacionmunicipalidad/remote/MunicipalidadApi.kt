package com.duoc.aplicacionmunicipalidad.remote

import com.duoc.aplicacionmunicipalidad.model.ActualizarUsuarioSolicitud
import com.duoc.aplicacionmunicipalidad.model.GestionSolicitud
import com.duoc.aplicacionmunicipalidad.model.LoginSolicitud
import com.duoc.aplicacionmunicipalidad.model.NuevoRequerimientoSolicitud
import com.duoc.aplicacionmunicipalidad.model.RegistroSolicitud
import com.duoc.aplicacionmunicipalidad.model.RequerimientoRespuesta
import com.duoc.aplicacionmunicipalidad.model.UsuarioRespuesta
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query
// ---------------------------------------------------------------------------------------------
// Endpoints del microservicio municipalidad-api
// ---------------------------------------------------------------------------------------------

interface MunicipalidadApi {

    @POST("api/auth/login")
    suspend fun iniciarSesion(@Body solicitud: LoginSolicitud): UsuarioRespuesta

    @POST("api/auth/registro")
    suspend fun registrar(@Body solicitud: RegistroSolicitud): UsuarioRespuesta

    @GET("api/usuarios/{rut}")
    suspend fun obtenerUsuario(@Path("rut") rut: String): UsuarioRespuesta

    @PUT("api/usuarios/{rut}")
    suspend fun actualizarUsuario(
        @Path("rut") rut: String,
        @Body solicitud: ActualizarUsuarioSolicitud
    ): UsuarioRespuesta

    @GET("api/requerimientos")
    suspend fun listarRequerimientos(
        @Query("rutUsuario") rutUsuario: String? = null
    ): List<RequerimientoRespuesta>

    @GET("api/requerimientos/{id}")
    suspend fun obtenerRequerimiento(@Path("id") id: String): RequerimientoRespuesta

    @POST("api/requerimientos")
    suspend fun crearRequerimiento(@Body solicitud: NuevoRequerimientoSolicitud): RequerimientoRespuesta

    @PUT("api/requerimientos/{id}")
    suspend fun gestionarRequerimiento(
        @Path("id") id: String,
        @Body solicitud: GestionSolicitud
    ): RequerimientoRespuesta

    @DELETE("api/requerimientos/{id}")
    suspend fun eliminarRequerimiento(@Path("id") id: String)
}
