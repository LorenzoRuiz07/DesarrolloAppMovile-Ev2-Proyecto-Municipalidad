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

/** Endpoints del API group "municipalidad" en Xano: usuarios y requerimientos. */
interface MunicipalidadApi {

    @POST("auth/login")
    suspend fun iniciarSesion(@Body solicitud: LoginSolicitud): UsuarioRespuesta

    @POST("auth/registro")
    suspend fun registrar(@Body solicitud: RegistroSolicitud): UsuarioRespuesta

    @GET("usuario/{rut}")
    suspend fun obtenerUsuario(@Path("rut") rut: String): UsuarioRespuesta

    @PUT("usuario/{rut}")
    suspend fun actualizarUsuario(
        @Path("rut") rut: String,
        @Body solicitud: ActualizarUsuarioSolicitud
    ): UsuarioRespuesta

    @GET("requerimiento")
    suspend fun listarRequerimientos(
        @Query("rut_usuario") rutUsuario: String? = null
    ): List<RequerimientoRespuesta>

    @GET("requerimiento/{id}")
    suspend fun obtenerRequerimiento(@Path("id") id: String): RequerimientoRespuesta

    @POST("requerimiento")
    suspend fun crearRequerimiento(@Body solicitud: NuevoRequerimientoSolicitud): RequerimientoRespuesta

    @PUT("requerimiento/{id}")
    suspend fun gestionarRequerimiento(
        @Path("id") id: String,
        @Body solicitud: GestionSolicitud
    ): RequerimientoRespuesta

    @DELETE("requerimiento/{id}")
    suspend fun eliminarRequerimiento(@Path("id") id: String)
}
