package com.prestapp.app.domain.caso

import com.prestapp.app.domain.repositorio.AutenticacionRepositorio

class ObtenerSesionCaso(
    private val autenticacionRepositorio: AutenticacionRepositorio,
) {
    suspend operator fun invoke(): String? = autenticacionRepositorio.usuarioActual()
}
