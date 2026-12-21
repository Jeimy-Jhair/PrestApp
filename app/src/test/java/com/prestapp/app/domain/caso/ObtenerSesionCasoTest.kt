package com.prestapp.app.domain.caso

import com.prestapp.app.core.resultado.Resultado
import com.prestapp.app.domain.repositorio.AutenticacionRepositorio
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ObtenerSesionCasoTest {

    private val autenticacion = FakeAutenticacionSesion()
    private val caso = ObtenerSesionCaso(autenticacion)

    @Test
    fun devuelveElUidCuandoHaySesionActiva() = runTest {
        autenticacion.uidActual = "uid-1"

        assertEquals("uid-1", caso())
    }

    @Test
    fun devuelveNuloCuandoNoHaySesion() = runTest {
        assertNull(caso())
    }
}

private class FakeAutenticacionSesion : AutenticacionRepositorio {
    var uidActual: String? = null

    override suspend fun registrar(correo: String, contrasena: String): Resultado<String> =
        Resultado.Exito("uid-1")

    override suspend fun eliminarCuentaActual(): Resultado<Unit> = Resultado.Exito(Unit)

    override suspend fun usuarioActual(): String? = uidActual

    override suspend fun iniciarSesion(correo: String, contrasena: String): Resultado<String> =
        Resultado.Exito("uid-1")
}
