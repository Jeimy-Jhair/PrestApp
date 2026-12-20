package com.prestapp.app.core.resultado

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ResultadoTest {

    @Test
    fun exitoConservaElValor() {
        val resultado: Resultado<String> = Resultado.Exito("valor")

        assertEquals("valor", (resultado as Resultado.Exito).valor)
    }

    @Test
    fun errorConservaElErrorDeDominio() {
        val resultado: Resultado<String> = Resultado.Error(ErrorDominio.SinConexion)

        assertEquals(ErrorDominio.SinConexion, (resultado as Resultado.Error).error)
    }

    @Test
    fun errorSirveParaCualquierTipoDeExito() {
        val resultado: Resultado<Int> = Resultado.Error(ErrorDominio.CredencialesInvalidas)

        assertTrue(resultado is Resultado.Error)
    }
}
