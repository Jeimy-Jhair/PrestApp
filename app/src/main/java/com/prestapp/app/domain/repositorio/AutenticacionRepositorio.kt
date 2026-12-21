package com.prestapp.app.domain.repositorio

import com.prestapp.app.core.resultado.Resultado

interface AutenticacionRepositorio {
    suspend fun registrar(correo: String, contrasena: String): Resultado<String>

    suspend fun eliminarCuentaActual(): Resultado<Unit>

    suspend fun usuarioActual(): String?

    suspend fun iniciarSesion(correo: String, contrasena: String): Resultado<String>
}
