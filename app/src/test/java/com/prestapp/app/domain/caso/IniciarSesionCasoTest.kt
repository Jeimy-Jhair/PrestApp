package com.prestapp.app.domain.caso

import com.prestapp.app.core.resultado.CampoFormulario
import com.prestapp.app.core.resultado.ErrorDominio
import com.prestapp.app.core.resultado.ReglaValidacion
import com.prestapp.app.core.resultado.Resultado
import com.prestapp.app.domain.repositorio.AutenticacionRepositorio
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class IniciarSesionCasoTest {

    private val autenticacion = FakeAutenticacionInicioSesion()
    private val caso = IniciarSesionCaso(autenticacion)

    @Test
    fun datosValidosNormalizaElCorreoYDevuelveElUid() = runTest {
        val resultado = caso("  USUARIO@EJEMPLO.COM  ", "Abcdefg1")

        assertEquals(Resultado.Exito("uid-1"), resultado)
        assertEquals("usuario@ejemplo.com", autenticacion.correoIniciado)
    }

    @Test
    fun validarConCamposVaciosDevuelveVacioEnAmbosCampos() {
        val errores = caso.validar("", "")

        assertEquals(2, errores.size)
        assertEquals(ReglaValidacion.VACIO, errores[CampoFormulario.CORREO])
        assertEquals(ReglaValidacion.VACIO, errores[CampoFormulario.CONTRASENA])
    }

    @Test
    fun validarCorreoConEspaciosDevuelveVacio() {
        val errores = caso.validar("   ", "Abcdefg1")

        assertEquals(ReglaValidacion.VACIO, errores[CampoFormulario.CORREO])
        assertNull(errores[CampoFormulario.CONTRASENA])
    }

    @Test
    fun validarCorreoInvalidoDevuelveFormatoCorreo() {
        val errores = caso.validar("correo-invalido", "Abcdefg1")

        assertEquals(ReglaValidacion.FORMATO_CORREO, errores[CampoFormulario.CORREO])
        assertNull(errores[CampoFormulario.CONTRASENA])
    }

    @Test
    fun validarContrasenaCortaPeroNoVaciaNoEsError() {
        val errores = caso.validar("usuario@ejemplo.com", "abc")

        assertTrue(errores.isEmpty())
    }

    @Test
    fun datosInvalidosNoLlamanAlRepositorio() = runTest {
        val resultado = caso("", "")

        assertEquals(
            Resultado.Error(ErrorDominio.Validacion(CampoFormulario.CORREO, ReglaValidacion.VACIO)),
            resultado,
        )
        assertNull(autenticacion.correoIniciado)
    }

    @Test
    fun credencialesInvalidasSePropaganSinSesion() = runTest {
        autenticacion.resultadoIniciarSesion = Resultado.Error(ErrorDominio.CredencialesInvalidas)

        val resultado = caso("usuario@ejemplo.com", "Abcdefg1")

        assertEquals(Resultado.Error(ErrorDominio.CredencialesInvalidas), resultado)
    }

    @Test
    fun sinConexionSePropaga() = runTest {
        autenticacion.resultadoIniciarSesion = Resultado.Error(ErrorDominio.SinConexion)

        val resultado = caso("usuario@ejemplo.com", "Abcdefg1")

        assertEquals(Resultado.Error(ErrorDominio.SinConexion), resultado)
    }
}

private class FakeAutenticacionInicioSesion : AutenticacionRepositorio {
    var resultadoIniciarSesion: Resultado<String> = Resultado.Exito("uid-1")
    var correoIniciado: String? = null

    override suspend fun registrar(correo: String, contrasena: String): Resultado<String> =
        Resultado.Exito("uid-1")

    override suspend fun eliminarCuentaActual(): Resultado<Unit> = Resultado.Exito(Unit)

    override suspend fun usuarioActual(): String? = null

    override suspend fun iniciarSesion(correo: String, contrasena: String): Resultado<String> {
        correoIniciado = correo
        return resultadoIniciarSesion
    }
}
