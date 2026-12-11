package com.duoc.aplicacionmunicipalidad.ui.theme

import androidx.compose.ui.graphics.Color

fun colorFondoPrioridad(prioridad: String): Color = when (prioridad) {
    "Alta" -> Color(0xFFFFDAD6)
    "Media" -> Color(0xFFFFE5BF)
    else -> Color(0xFFE3EAE6)
}

fun colorTextoPrioridad(prioridad: String): Color = when (prioridad) {
    "Alta" -> Color(0xFF8C1D18)
    "Media" -> Color(0xFF6B4300)
    else -> Color(0xFF3F4A46)
}