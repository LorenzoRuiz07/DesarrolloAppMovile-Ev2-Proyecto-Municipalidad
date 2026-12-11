package com.duoc.aplicacionmunicipalidad.model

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
    val fechaMillis: Long,
    val rutUsuario: String,
    val evidenciaNombre: String,
    val evidenciaDetalle: String,
    val latitud: Double? = null,
    val longitud: Double? = null
)

data class GestionSolicitud(
    val estado: String,
    val unidad: String,
    val derivadoA: String,
    val observacion: String,
    val observacionVisible: Boolean
)
