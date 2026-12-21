package com.prestapp.app.presentation.autenticacion

import com.prestapp.app.core.resultado.CampoFormulario
import com.prestapp.app.core.resultado.ErrorDominio
import com.prestapp.app.core.resultado.Resultado
import com.prestapp.app.domain.caso.IniciarSesionCaso
import com.prestapp.app.domain.repositorio.AutenticacionRepositorio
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
class InicioSesionViewModelTest {

    private val autenticacion = FakeAutenticacionInicioSesion()
    private val viewModel = InicioSesionViewModel(IniciarSesionCaso(autenticacion))

    @Before
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun alIniciarSesionConCamposVaciosMuestraErroresSinLlamarAFirebase() = runTest {
        viewModel.alIniciarSesion()

        val estado = viewModel.estado.value
        assertEquals(2, estado.errores.size)
        assertFalse(estado.cargando)
        assertFalse(estado.sesionIniciada)
        assertEquals(null, autenticacion.correoIniciado)
    }

    @Test
    fun inicioSesionExitosoMarcaSesionIniciadaYDejaDeCargar() = runTest {
        completarFormularioValido()

        viewModel.alIniciarSesion()

        val estado = viewModel.estado.value
        assertTrue(estado.sesionIniciada)
        assertFalse(estado.cargando)
        assertTrue(estado.errores.isEmpty())
        assertEquals(null, estado.errorGeneral)
        assertEquals("usuario@ejemplo.com", autenticacion.correoIniciado)
    }

    @Test
    fun credencialesInvalidasMuestranErrorGeneralSinIniciarSesion() = runTest {
        autenticacion.resultadoIniciarSesion = Resultado.Error(ErrorDominio.CredencialesInvalidas)
        completarFormularioValido()

        viewModel.alIniciarSesion()

        val estado = viewModel.estado.value
        assertEquals(ErrorDominio.CredencialesInvalidas, estado.errorGeneral)
        assertFalse(estado.sesionIniciada)
        assertFalse(estado.cargando)
    }

    @Test
    fun sinConexionMuestraErrorGeneral() = runTest {
        autenticacion.resultadoIniciarSesion = Resultado.Error(ErrorDominio.SinConexion)
        completarFormularioValido()

        viewModel.alIniciarSesion()

        assertEquals(ErrorDominio.SinConexion, viewModel.estado.value.errorGeneral)
        assertFalse(viewModel.estado.value.sesionIniciada)
    }

    @Test
    fun alCambiarUnCampoLimpiaSuError() = runTest {
        viewModel.alIniciarSesion()
        assertTrue(viewModel.estado.value.errores.containsKey(CampoFormulario.CORREO))

        viewModel.alCambiarCorreo("usuario@ejemplo.com")

        val estado = viewModel.estado.value
        assertFalse(estado.errores.containsKey(CampoFormulario.CORREO))
        assertTrue(estado.errores.containsKey(CampoFormulario.CONTRASENA))
    }

    private fun completarFormularioValido() {
        viewModel.alCambiarCorreo("usuario@ejemplo.com")
        viewModel.alCambiarContrasena("Abcdefg1")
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
