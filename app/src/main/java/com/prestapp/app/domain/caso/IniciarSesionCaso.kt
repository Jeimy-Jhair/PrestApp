package com.prestapp.app.domain.caso

import com.prestapp.app.core.resultado.CampoFormulario
import com.prestapp.app.core.resultado.ErrorDominio
import com.prestapp.app.core.resultado.ReglaValidacion
import com.prestapp.app.core.resultado.Resultado
import com.prestapp.app.core.util.validarCorreo
import com.prestapp.app.domain.repositorio.AutenticacionRepositorio

class IniciarSesionCaso(
    private val autenticacionRepositorio: AutenticacionRepositorio,
) {
    fun validar(
        correo: String,
        contrasena: String,
    ): Map<CampoFormulario, ReglaValidacion> = buildMap {
        if (correo.trim().isEmpty()) {
            put(CampoFormulario.CORREO, ReglaValidacion.VACIO)
        } else {
            validarCorreo(correo)?.let { put(CampoFormulario.CORREO, it) }
        }
        if (contrasena.isEmpty()) {
            put(CampoFormulario.CONTRASENA, ReglaValidacion.VACIO)
        }
    }

    suspend operator fun invoke(
        correo: String,
        contrasena: String,
    ): Resultado<String> {
        val errores = validar(correo, contrasena)
        if (errores.isNotEmpty()) {
            val primero = errores.entries.first()
            return Resultado.Error(ErrorDominio.Validacion(primero.key, primero.value))
        }

        val correoNormalizado = correo.trim().lowercase()
        return autenticacionRepositorio.iniciarSesion(correoNormalizado, contrasena)
    }
}
