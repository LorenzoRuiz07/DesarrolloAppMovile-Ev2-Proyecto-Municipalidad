package com.duoc.aplicacionmunicipalidad.model

import com.google.gson.annotations.SerializedName

// ---------------------------------------------------------------------------------------------
// Datos que la app envía a Xano. Los nombres de SerializedName son los de las columnas de Xano.
// ---------------------------------------------------------------------------------------------

data class LoginSolicitud(val identificador: String, val password: String)

data class RegistroSolicitud(
    val rut: String,
    val nombre: String,
    val correo: String,
    val telefono: String,
    val direccion: String,
    val password: String
)

data class ActualizarUsuarioSolicitud(
    val nombre: String,
    val correo: String,
    val telefono: String,
    val direccion: String
)

data class NuevoRequerimientoSolicitud(
    val categoria: String,
    val tipo: String,
    val lugar: String,
    val descripcion: String,
    val prioridad: String,
    @SerializedName("fecha_millis") val fechaMillis: Long,
    @SerializedName("rut_usuario") val rutUsuario: String,
    @SerializedName("evidencia_nombre") val evidenciaNombre: String,
    @SerializedName("evidencia_detalle") val evidenciaDetalle: String,
    val latitud: Double? = null,
    val longitud: Double? = null,
    // Xano no arma estos textos, por eso la app los entrega listos
    val titulo: String = "$tipo en $lugar",
    val sector: String = "San Joaquín"
)

data class GestionSolicitud(
    val estado: String,
    val unidad: String,
    @SerializedName("derivado_a") val derivadoA: String,
    val observacion: String,
    @SerializedName("observacion_visible") val observacionVisible: Boolean
)
