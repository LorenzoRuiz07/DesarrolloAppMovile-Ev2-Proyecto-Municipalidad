package com.duoc.aplicacionmunicipalidad.model

import java.util.Calendar
import org.junit.Assert.assertEquals
import org.junit.Test

class RequerimientoTest {

    private fun requerimiento(
        id: String,
        prioridad: String = "Media",
        estado: String = "Recibido",
        fecha: Long = 0L
    ) = Requerimiento(
        id = id, titulo = "Caso $id", lugar = "Plaza", sector = "Carmen",
        categoria = "Seguridad", prioridad = prioridad, estado = estado, fechaMillis = fecha
    )

    @Test
    fun `el codigo se arma con el anio del reporte y el numero de registro`() {
        val fecha = Calendar.getInstance().apply { set(2026, Calendar.NOVEMBER, 24, 12, 0) }.timeInMillis

        assertEquals("SJ-2026-0149", requerimiento("149", fecha = fecha).codigo)
    }

    @Test
    fun `un identificador que no es un numero se muestra tal cual`() {
        assertEquals("SJ-2026-0001", requerimiento("SJ-2026-0001").codigo)
    }

    @Test
    fun `la prioridad alta tiene el primer lugar de urgencia`() {
        assertEquals(0, ordenDePrioridad("Alta"))
        assertEquals(1, ordenDePrioridad("Media"))
        assertEquals(2, ordenDePrioridad("Baja"))
        assertEquals(3, ordenDePrioridad("Otra"))
    }

    @Test
    fun `ordenar por urgencia pone primero lo abierto y mas urgente`() {
        val lista = listOf(
            requerimiento("BAJA", "Baja", fecha = 3L),
            requerimiento("RESUELTO", "Alta", "Resuelto", fecha = 9L),
            requerimiento("ALTA", "Alta", fecha = 1L),
            requerimiento("MEDIA", "Media", fecha = 2L)
        )

        assertEquals(
            listOf("ALTA", "MEDIA", "BAJA", "RESUELTO"),
            lista.ordenarPorUrgencia().map { it.id }
        )
    }
}
