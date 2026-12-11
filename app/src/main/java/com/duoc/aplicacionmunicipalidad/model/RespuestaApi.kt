package com.duoc.aplicacionmunicipalidad.model

data class UsuarioRespuesta(
    val rut: String?,
    val nombre: String?,
    val correo: String?,
    val telefono: String?,
    val direccion: String?,
    val tipoPerfil: String?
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
    val fechaMillis: Long?,
    val tipo: String?,
    val descripcion: String?,
    val evidenciaNombre: String?,
    val evidenciaDetalle: String?,
    val rutUsuario: String?,
    val unidad: String?,
    val derivadoA: String?,
    val observacion: String?,
    val observacionVisible: Boolean?,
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

data class ErrorRespuesta(val mensaje: String?)