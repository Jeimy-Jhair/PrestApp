package com.prestapp.app.domain.caso

import com.prestapp.app.core.resultado.CampoFormulario
import com.prestapp.app.core.resultado.ErrorDominio
import com.prestapp.app.core.resultado.ReglaValidacion
import com.prestapp.app.core.resultado.Resultado
import com.prestapp.app.domain.modelo.Usuario
import com.prestapp.app.domain.repositorio.AutenticacionRepositorio
import com.prestapp.app.domain.repositorio.UsuarioRepositorio
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RegistrarUsuarioCasoTest {

    private val autenticacion = FakeAutenticacionRepositorio()
    private val usuarios = FakeUsuarioRepositorio()
    private val caso = RegistrarUsuarioCaso(autenticacion, usuarios)

    @Test
    fun datosValidosCreanPerfilConCorreoNormalizadoYPrestAppId() = runTest {
        val resultado = caso(
            nombreReal = "  Juan  ",
            apellidoReal = "Pérez",
            nombreMostrado = "Juani",
            correo = "  USUARIO@EJEMPLO.COM  ",
            contrasena = "Abcdefg1",
        )

        assertEquals(Resultado.Exito("uid-1"), resultado)
        val creado = usuarios.usuarioCreado
        assertEquals("uid-1", creado?.uid)
        assertEquals("usuario@ejemplo.com", creado?.correo)
        assertEquals("Juan", creado?.nombreReal)
        assertEquals("Pérez", creado?.apellidoReal)
        assertEquals("Juani", creado?.nombreMostrado)
        assertTrue(Regex("^PA-[A-Z0-9]{6}$").matches(creado?.prestAppId ?: ""))
        assertEquals("usuario@ejemplo.com", autenticacion.correoRegistrado)
    }

    @Test
    fun validarConCamposVaciosDevuelveErrorEnLosCincoCampos() {
        val errores = caso.validar("", "", "", "", "")

        assertEquals(5, errores.size)
        assertEquals(ReglaValidacion.VACIO, errores[CampoFormulario.NOMBRE_REAL])
        assertEquals(ReglaValidacion.VACIO, errores[CampoFormulario.APELLIDO_REAL])
        assertEquals(ReglaValidacion.VACIO, errores[CampoFormulario.NOMBRE_MOSTRADO])
        assertEquals(ReglaValidacion.FORMATO_CORREO, errores[CampoFormulario.CORREO])
        assertEquals(ReglaValidacion.CONTRASENA_CORTA, errores[CampoFormulario.CONTRASENA])
    }

    @Test
    fun validarContrasenaSinMayusculaNiNumeroDevuelveSinMayuscula() {
        val errores = caso.validar("Juan", "Pérez", "Juani", "usuario@ejemplo.com", "abcdefgh")

        assertEquals(ReglaValidacion.CONTRASENA_SIN_MAYUSCULA, errores[CampoFormulario.CONTRASENA])
    }

    @Test
    fun validarCorreoInvalidoDevuelveFormatoCorreo() {
        val errores = caso.validar("Juan", "Pérez", "Juani", "correo-invalido", "Abcdefg1")

        assertEquals(ReglaValidacion.FORMATO_CORREO, errores[CampoFormulario.CORREO])
        assertNull(errores[CampoFormulario.NOMBRE_REAL])
    }

    @Test
    fun datosInvalidosNoCreanCuentaNiPerfil() = runTest {
        val resultado = caso("", "", "", "", "")

        assertTrue(resultado is Resultado.Error)
        assertNull(autenticacion.correoRegistrado)
        assertNull(usuarios.usuarioCreado)
    }

    @Test
    fun correoYaRegistradoNoCreaPerfil() = runTest {
        autenticacion.resultadoRegistrar = Resultado.Error(ErrorDominio.CorreoYaRegistrado)

        val resultado = caso("Juan", "Pérez", "Juani", "usuario@ejemplo.com", "Abcdefg1")

        assertEquals(Resultado.Error(ErrorDominio.CorreoYaRegistrado), resultado)
        assertNull(usuarios.usuarioCreado)
        assertTrue(!autenticacion.eliminarCuentaLlamado)
    }

    @Test
    fun sinConexionNoCreaPerfil() = runTest {
        autenticacion.resultadoRegistrar = Resultado.Error(ErrorDominio.SinConexion)

        val resultado = caso("Juan", "Pérez", "Juani", "usuario@ejemplo.com", "Abcdefg1")

        assertEquals(Resultado.Error(ErrorDominio.SinConexion), resultado)
        assertNull(usuarios.usuarioCreado)
    }

    @Test
    fun falloAlCrearPerfilEliminaLaCuentaYDevuelveErrorDesconocido() = runTest {
        usuarios.resultadoCrear = Resultado.Error(ErrorDominio.ErrorDesconocido)

        val resultado = caso("Juan", "Pérez", "Juani", "usuario@ejemplo.com", "Abcdefg1")

        assertEquals(Resultado.Error(ErrorDominio.ErrorDesconocido), resultado)
        assertTrue(autenticacion.eliminarCuentaLlamado)
    }
}

private class FakeAutenticacionRepositorio : AutenticacionRepositorio {
    var resultadoRegistrar: Resultado<String> = Resultado.Exito("uid-1")
    var correoRegistrado: String? = null
    var eliminarCuentaLlamado = false

    override suspend fun registrar(correo: String, contrasena: String): Resultado<String> {
        correoRegistrado = correo
        return resultadoRegistrar
    }

    override suspend fun eliminarCuentaActual(): Resultado<Unit> {
        eliminarCuentaLlamado = true
        return Resultado.Exito(Unit)
    }

    override suspend fun usuarioActual(): String? = null

    override suspend fun iniciarSesion(correo: String, contrasena: String): Resultado<String> =
        Resultado.Exito("uid-1")
}

private class FakeUsuarioRepositorio : UsuarioRepositorio {
    var resultadoCrear: Resultado<Unit> = Resultado.Exito(Unit)
    var usuarioCreado: Usuario? = null

    override suspend fun crearPerfil(usuario: Usuario): Resultado<Unit> {
        usuarioCreado = usuario
        return resultadoCrear
    }
}
