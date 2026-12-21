package com.prestapp.app.core.util

import com.prestapp.app.core.resultado.ReglaValidacion
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ValidadoresTest {

    @Test
    fun nombreVacioDevuelveVacio() {
        assertEquals(ReglaValidacion.VACIO, validarNombre(""))
    }

    @Test
    fun nombreSoloEspaciosDevuelveVacio() {
        assertEquals(ReglaValidacion.VACIO, validarNombre("   "))
    }

    @Test
    fun nombreDe50CaracteresEsValido() {
        assertNull(validarNombre("a".repeat(50)))
    }

    @Test
    fun nombreDe51CaracteresDevuelveLongitudMaxima() {
        assertEquals(ReglaValidacion.LONGITUD_MAXIMA, validarNombre("a".repeat(51)))
    }

    @Test
    fun nombreValidoDevuelveNull() {
        assertNull(validarNombre("Juan"))
    }

    @Test
    fun correoValidoDevuelveNull() {
        assertNull(validarCorreo("usuario@ejemplo.com"))
    }

    @Test
    fun correoSinArrobaDevuelveFormatoCorreo() {
        assertEquals(ReglaValidacion.FORMATO_CORREO, validarCorreo("usuarioejemplo.com"))
    }

    @Test
    fun correoConEspaciosSeNormaliza() {
        assertNull(validarCorreo("  usuario@ejemplo.com  "))
    }

    @Test
    fun correoConMayusculasSeNormaliza() {
        assertNull(validarCorreo("USUARIO@EJEMPLO.COM"))
    }

    @Test
    fun contrasenaDe7CaracteresDevuelveCorta() {
        assertEquals(ReglaValidacion.CONTRASENA_CORTA, validarContrasena("Abc1234"))
    }

    @Test
    fun contrasenaSinMayusculaDevuelveSinMayuscula() {
        assertEquals(ReglaValidacion.CONTRASENA_SIN_MAYUSCULA, validarContrasena("abcdefg1"))
    }

    @Test
    fun contrasenaSinMinusculaDevuelveSinMinuscula() {
        assertEquals(ReglaValidacion.CONTRASENA_SIN_MINUSCULA, validarContrasena("ABCDEFG1"))
    }

    @Test
    fun contrasenaSinNumeroDevuelveSinNumero() {
        assertEquals(ReglaValidacion.CONTRASENA_SIN_NUMERO, validarContrasena("Abcdefgh"))
    }

    @Test
    fun contrasenaValidaDevuelveNull() {
        assertNull(validarContrasena("Abcdefg1"))
    }

    @Test
    fun contrasenaConEspaciosEsValidaSiCumpleLasReglas() {
        assertNull(validarContrasena("Abc defg1"))
    }
}
