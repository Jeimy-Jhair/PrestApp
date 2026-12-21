package com.prestapp.app.data.repositorio

import com.prestapp.app.core.resultado.Resultado
import com.prestapp.app.data.firebase.AuthDataSource
import com.prestapp.app.domain.repositorio.AutenticacionRepositorio

class AutenticacionRepositorioImpl(
    private val authDataSource: AuthDataSource,
) : AutenticacionRepositorio {
    override suspend fun registrar(correo: String, contrasena: String): Resultado<String> =
        authDataSource.registrar(correo, contrasena)

    override suspend fun eliminarCuentaActual(): Resultado<Unit> =
        authDataSource.eliminarCuentaActual()

    override suspend fun usuarioActual(): String? = authDataSource.uidActual()

    override suspend fun iniciarSesion(correo: String, contrasena: String): Resultado<String> =
        authDataSource.iniciarSesion(correo, contrasena)
}
