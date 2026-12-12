package com.duoc.aplicacionmunicipalidad.model

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

data class Requerimiento(
    val id: String,
    val titulo: String,
    val lugar: String,
    val sector: String,
    val categoria: String,
    val prioridad: String,
    val estado: String,
    val fechaMillis: Long,
    val tipo: String = "",
    val descripcion: String = "",
    val evidenciaNombre: String = "",
    val evidenciaDetalle: String = "",
    val rutUsuario: String = "",
    val unidad: String = "",
    val derivadoA: String = "",
    val observacion: String = "",
    val observacionVisible: Boolean = false,
    val latitud: Double? = null,
    val longitud: Double? = null
) {

    /**
     * Código que ve el vecino, por ejemplo SJ-2026-0149: el año del reporte y el número
     * de registro que entrega Xano. Si el identificador no es un número se muestra tal cual.
     */
    val codigo: String
        get() = if (id.isNotEmpty() && id.all { it.isDigit() }) {
            val anio = Calendar.getInstance().apply { timeInMillis = fechaMillis }.get(Calendar.YEAR)
            "SJ-$anio-${id.padStart(4, '0')}"
        } else {
            id
        }

    val fechaFormateada: String
        get() = SimpleDateFormat("d MMM · HH:mm", Locale("es", "CL"))
            .format(fechaMillis)
            .replace(".", "")
}


val ESTADOS = listOf("Recibido", "En atención", "Resuelto")
val CATEGORIAS = listOf("Alumbrado", "Seguridad", "Espacio público", "Tránsito")
val PRIORIDADES = listOf("Alta", "Media", "Baja")

/** Posición de urgencia: 0 = Alta, 1 = Media, 2 = Baja. Un valor desconocido queda al final. */
fun ordenDePrioridad(prioridad: String): Int =
    PRIORIDADES.indexOf(prioridad).let { if (it == -1) PRIORIDADES.size else it }

/**
 * Casos abiertos primero, del más urgente al menos urgente; los resueltos van al final.
 * Dentro de cada grupo se muestra primero el más reciente.
 */
fun List<Requerimiento>.ordenarPorUrgencia(): List<Requerimiento> =
    sortedWith(
        compareBy<Requerimiento> { it.estado == "Resuelto" }
            .thenBy { ordenDePrioridad(it.prioridad) }
            .thenByDescending { it.fechaMillis }
    )


fun tiposDe(categoria: String): List<String> = when (categoria) {
    "Alumbrado" -> listOf("Luminaria apagada", "Luminaria dañada", "Poste en mal estado", "Cableado expuesto")
    "Seguridad" -> listOf("Ruidos molestos", "Riña o disturbios", "Persona sospechosa", "Consumo en vía pública", "Vandalismo")
    "Espacio público" -> listOf("Basura acumulada", "Área verde dañada", "Mobiliario dañado", "Grafiti")
    "Tránsito" -> listOf("Semáforo sin funcionar", "Señalética dañada", "Vehículo mal estacionado", "Hoyo en la calzada")
    else -> emptyList()
}