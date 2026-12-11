package com.duoc.aplicacionmunicipalidad.model

import com.google.gson.annotations.SerializedName

// ---------------------------------------------------------------------------------------------
// Datos que Xano devuelve a la app (los campos pueden venir nulos desde el JSON)
// ---------------------------------------------------------------------------------------------

data class UsuarioRespuesta(
    val rut: String?,
    val nombre: String?,
    val correo: String?,
    val telefono: String?,
    val direccion: String?,
    @SerializedName("tipo_perfil") val tipoPerfil: String?
) {
    fun aPerfilUsuario(): PerfilUsuario = PerfilUsuario(
        nombre = nombre.orEmpty(),
        rut = rut.orEmpty(),
        correo = correo.orEmpty(),
        telefono = telefono.orEmpty(),
        direccion = direccion.orEmpty(),
        tipoPerfil = tipoPerfil ?: "Residente"
    )
}

data class RequerimientoRespuesta(
    val id: String?,
    val titulo: String?,
    val lugar: String?,
    val sector: String?,
    val categoria: String?,
    val prioridad: String?,
    val estado: String?,
    @SerializedName("fecha_millis") val fechaMillis: Long?,
    val tipo: String?,
    val descripcion: String?,
    @SerializedName("evidencia_nombre") val evidenciaNombre: String?,
    @SerializedName("evidencia_detalle") val evidenciaDetalle: String?,
    @SerializedName("rut_usuario") val rutUsuario: String?,
    val unidad: String?,
    @SerializedName("derivado_a") val derivadoA: String?,
    val observacion: String?,
    @SerializedName("observacion_visible") val observacionVisible: Boolean?,
    val latitud: Double?,
    val longitud: Double?
) {
    fun aRequerimiento(): Requerimiento = Requerimiento(
        id = id.orEmpty(),
        titulo = titulo.orEmpty(),
        lugar = lugar.orEmpty(),
        sector = sector.orEmpty(),
        categoria = categoria.orEmpty(),
        prioridad = prioridad.orEmpty(),
        estado = estado ?: "Recibido",
        fechaMillis = fechaMillis ?: 0L,
        tipo = tipo.orEmpty(),
        descripcion = descripcion.orEmpty(),
        evidenciaNombre = evidenciaNombre.orEmpty(),
        evidenciaDetalle = evidenciaDetalle.orEmpty(),
        rutUsuario = rutUsuario.orEmpty(),
        unidad = unidad.orEmpty(),
        derivadoA = derivadoA.orEmpty(),
        observacion = observacion.orEmpty(),
        observacionVisible = observacionVisible ?: false,
        latitud = latitud,
        longitud = longitud
    )
}

/** Xano responde los errores como {"code": "...", "message": "..."} */
data class ErrorRespuesta(@SerializedName("message") val mensaje: String?)
