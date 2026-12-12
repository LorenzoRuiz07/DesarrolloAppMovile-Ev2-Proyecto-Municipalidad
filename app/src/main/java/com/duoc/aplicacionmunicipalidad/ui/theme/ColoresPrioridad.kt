package com.duoc.aplicacionmunicipalidad.ui.theme

import androidx.compose.ui.graphics.Color

// ---------------------------------------------------------------------------------------------
// Semáforo de prioridad: rojo = Alta, ámbar = Media, verde = Baja.
// Se usa solo para prioridad y estado, así el verde de la marca no se confunde con "poco urgente".
// ---------------------------------------------------------------------------------------------

/** Color fuerte: barra lateral de la tarjeta y punto de la etiqueta. */
fun colorSemaforoPrioridad(prioridad: String): Color = when (prioridad) {
    "Alta" -> Color(0xFFC62828)
    "Media" -> Color(0xFFF2A100)
    else -> Color(0xFF2E9E4F)
}

/** Color suave para el fondo de la etiqueta de prioridad. */
fun colorFondoPrioridad(prioridad: String): Color = when (prioridad) {
    "Alta" -> Color(0xFFFFDAD6)
    "Media" -> Color(0xFFFFE5BF)
    else -> Color(0xFFDDF3E2)
}

/** Color del texto sobre el fondo de la etiqueta de prioridad. */
fun colorTextoPrioridad(prioridad: String): Color = when (prioridad) {
    "Alta" -> Color(0xFF8C1D18)
    "Media" -> Color(0xFF6B4300)
    else -> Color(0xFF1F6B3A)
}

// Estado del caso: gris = recibido, azul = en atención, verde apagado = resuelto
fun colorFondoEstado(estado: String): Color = when (estado) {
    "En atención" -> Color(0xFFDCE8FF)
    "Resuelto" -> Color(0xFFE3EAE6)
    else -> Color(0xFFEDEFF2)
}

fun colorTextoEstado(estado: String): Color = when (estado) {
    "En atención" -> Color(0xFF123D8F)
    "Resuelto" -> Color(0xFF3F4A46)
    else -> Color(0xFF3B4250)
}
