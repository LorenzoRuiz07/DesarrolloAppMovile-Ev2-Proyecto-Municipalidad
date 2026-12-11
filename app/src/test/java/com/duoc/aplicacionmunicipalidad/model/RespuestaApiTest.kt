package com.duoc.aplicacionmunicipalidad.model

import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Comprueba que los nombres de los campos coinciden con el JSON que entrega Xano. */
class RespuestaApiTest {

    private val gson = Gson()

    @Test
    fun `lee un requerimiento con los nombres de columna de Xano`() {
        val json = """
            {"id": 149, "created_at": 1782000000000, "titulo": "Luminaria apagada",
             "fecha_millis": 1782000000000, "rut_usuario": "12.345.678-5",
             "derivado_a": "Supervisor", "observacion_visible": true, "latitud": -33.49}
        """.trimIndent()

        val respuesta = gson.fromJson(json, RequerimientoRespuesta::class.java)
        val requerimiento = respuesta.aRequerimiento()

        assertEquals("149", requerimiento.id)
        assertEquals(1782000000000L, requerimiento.fechaMillis)
        assertEquals("12.345.678-5", requerimiento.rutUsuario)
        assertEquals("Supervisor", requerimiento.derivadoA)
        assertTrue(requerimiento.observacionVisible)
        assertEquals(-33.49, requerimiento.latitud ?: 0.0, 0.0001)
    }

    @Test
    fun `lee un usuario y toma el tipo de perfil de tipo_perfil`() {
        val json = """{"id": 1, "rut": "33.333.333-3", "nombre": "Admin", "tipo_perfil": "Administrador"}"""

        val perfil = gson.fromJson(json, UsuarioRespuesta::class.java).aPerfilUsuario()

        assertEquals("Administrador", perfil.tipoPerfil)
        assertEquals("33.333.333-3", perfil.rut)
    }

    @Test
    fun `lee el mensaje de error que entrega Xano`() {
        val error = gson.fromJson("""{"code": "ERROR_CODE_NOT_FOUND", "message": "No existe."}""", ErrorRespuesta::class.java)

        assertEquals("No existe.", error.mensaje)
    }

    @Test
    fun `la solicitud de un requerimiento viaja con los nombres de columna de Xano`() {
        val solicitud = NuevoRequerimientoSolicitud(
            categoria = "Alumbrado", tipo = "Luminaria apagada", lugar = "Plaza", descripcion = "No enciende",
            prioridad = "Media", fechaMillis = 1000L, rutUsuario = "12.345.678-5",
            evidenciaNombre = "", evidenciaDetalle = ""
        )

        val json = gson.toJson(solicitud)

        assertTrue(json.contains("\"fecha_millis\":1000"))
        assertTrue(json.contains("\"rut_usuario\":\"12.345.678-5\""))
        assertTrue(json.contains("\"titulo\":\"Luminaria apagada en Plaza\""))
        assertTrue(json.contains("\"sector\":\"San Joaquín\""))
        assertFalse(json.contains("latitud"))
    }
}
