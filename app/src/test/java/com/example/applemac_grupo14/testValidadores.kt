package com.example.applemac_grupo14

import com.example.applemac_grupo14.model.Catalogo
import com.example.applemac_grupo14.model.Validadores
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test


class ValidadoresTest {

    // Validador de Alias
    @Test
    fun alias_valido_devuelveNull() {
        assertNull(Validadores.alias("usuario_1"))
    }

    @Test
    fun alias_demasiadoCorto_devuelveError() {
        assertNotNull(Validadores.alias("ab"))
    }

    @Test
    fun alias_limiteTresCaracteres_esValido() {
        assertNull(Validadores.alias("abc"))
    }

    @Test
    fun alias_vacioConEspacios_devuelveError() {
        assertNotNull(Validadores.alias("   "))
    }

    @Test
    fun alias_conCaracteresInvalidos_devuelveError() {
        assertNotNull(Validadores.alias("ab c!"))
    }

    // ---------- contraseña ----------
    @Test
    fun contrasena_cincoCaracteres_devuelveError() {
        assertNotNull(Validadores.contrasena("12345"))
    }

    @Test
    fun contrasena_limiteSeisCaracteres_esValida() {
        assertNull(Validadores.contrasena("123456"))
    }

    @Test
    fun confirmacion_distinta_devuelveMensaje() {
        assertEquals(
            "Las contraseñas no coinciden",
            Validadores.confirmacion("123456", "654321")
        )
    }

    // Validador de intensidad
    @Test
    fun intensidad_enRango_esValida() {
        assertNull(Validadores.intensidad(7))
    }

    @Test
    fun intensidad_limites_unoYDiez_sonValidos() {
        assertNull(Validadores.intensidad(1))
        assertNull(Validadores.intensidad(10))
    }

    @Test
    fun intensidad_fueraDeRango_devuelveError() {
        assertNotNull(Validadores.intensidad(0))
        assertNotNull(Validadores.intensidad(11))
    }

    // Validador de texto opcional
    @Test
    fun contexto_cienCaracteres_esValido_y_ciento1_no() {
        assertNull(Validadores.contexto("a".repeat(100)))
        assertNotNull(Validadores.contexto("a".repeat(101)))
    }

    // Validador de Catalogo
    @Test
    fun catalogo_actividadDeImpulsos_perteneceAAdicciones() {
        // Actividad 6 = "Registro de impulso" -> categoría 6 -> ámbito 4
        assertEquals("Adicciones", Catalogo.ambitoDeActividad(6)?.nombre)
    }
}