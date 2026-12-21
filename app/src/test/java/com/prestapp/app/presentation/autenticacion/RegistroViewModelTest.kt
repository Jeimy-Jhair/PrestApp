package com.prestapp.app.presentation.autenticacion

import com.prestapp.app.core.resultado.CampoFormulario
import com.prestapp.app.core.resultado.ErrorDominio
import com.prestapp.app.core.resultado.Resultado
import com.prestapp.app.domain.caso.RegistrarUsuarioCaso
import com.prestapp.app.domain.modelo.Usuario
import com.prestapp.app.domain.repositorio.AutenticacionRepositorio
import com.prestapp.app.domain.repositorio.UsuarioRepositorio
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class RegistroViewModelTest {

    private val autenticacion = FakeAutenticacionRepositorio()
    private val usuarios = FakeUsuarioRepositorio()
    private val viewModel = RegistroViewModel(RegistrarUsuarioCaso(autenticacion, usuarios))

    @Before
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun alRegistrarseConCamposVaciosMuestraErroresSinCrearCuenta() = runTest {
        viewModel.alRegistrarse()

        val estado = viewModel.estado.value
        assertEquals(5, estado.errores.size)
        assertFalse(estado.cargando)
        assertFalse(estado.registroExitoso)
        assertEquals(null, autenticacion.correoRegistrado)
    }

    @Test
    fun registroExitosoMarcaExitoYDejaDeCargar() = runTest {
        completarFormularioValido()

        viewModel.alRegistrarse()

        val estado = viewModel.estado.value
        assertTrue(estado.registroExitoso)
        assertFalse(estado.cargando)
        assertTrue(estado.errores.isEmpty())
        assertEquals("usuario@ejemplo.com", usuarios.usuarioCreado?.correo)
    }

    @Test
    fun correoYaRegistradoMuestraErrorGeneralSinNavegar() = runTest {
        autenticacion.resultadoRegistrar = Resultado.Error(ErrorDominio.CorreoYaRegistrado)
        completarFormularioValido()

        viewModel.alRegistrarse()

        val estado = viewModel.estado.value
        assertEquals(ErrorDominio.CorreoYaRegistrado, estado.errorGeneral)
        assertFalse(estado.registroExitoso)
        assertFalse(estado.cargando)
    }

    @Test
    fun sinConexionMuestraErrorGeneral() = runTest {
        autenticacion.resultadoRegistrar = Resultado.Error(ErrorDominio.SinConexion)
        completarFormularioValido()

        viewModel.alRegistrarse()

        assertEquals(ErrorDominio.SinConexion, viewModel.estado.value.errorGeneral)
        assertFalse(viewModel.estado.value.registroExitoso)
    }

    @Test
    fun alCambiarUnCampoLimpiaSuError() = runTest {
        viewModel.alRegistrarse()
        assertTrue(viewModel.estado.value.errores.containsKey(CampoFormulario.NOMBRE_REAL))

        viewModel.alCambiarNombreReal("Juan")

        val estado = viewModel.estado.value
        assertFalse(estado.errores.containsKey(CampoFormulario.NOMBRE_REAL))
        assertTrue(estado.errores.containsKey(CampoFormulario.CORREO))
    }

    private fun completarFormularioValido() {
        viewModel.alCambiarNombreReal("Juan")
        viewModel.alCambiarApellidoReal("Pérez")
        viewModel.alCambiarNombreMostrado("Juani")
        viewModel.alCambiarCorreo("usuario@ejemplo.com")
        viewModel.alCambiarContrasena("Abcdefg1")
    }
}

private class FakeAutenticacionRepositorio : AutenticacionRepositorio {
    var resultadoRegistrar: Resultado<String> = Resultado.Exito("uid-1")
    var correoRegistrado: String? = null

    override suspend fun registrar(correo: String, contrasena: String): Resultado<String> {
        correoRegistrado = correo
        return resultadoRegistrar
    }

    override suspend fun eliminarCuentaActual(): Resultado<Unit> = Resultado.Exito(Unit)

    override suspend fun usuarioActual(): String? = null

    override suspend fun iniciarSesion(correo: String, contrasena: String): Resultado<String> =
        Resultado.Exito("uid-1")
}

private class FakeUsuarioRepositorio : UsuarioRepositorio {
    var usuarioCreado: Usuario? = null

    override suspend fun crearPerfil(usuario: Usuario): Resultado<Unit> {
        usuarioCreado = usuario
        return Resultado.Exito(Unit)
    }
}
