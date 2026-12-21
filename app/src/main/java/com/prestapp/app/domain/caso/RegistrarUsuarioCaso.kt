package com.prestapp.app.domain.caso

import com.prestapp.app.core.resultado.CampoFormulario
import com.prestapp.app.core.resultado.ErrorDominio
import com.prestapp.app.core.resultado.ReglaValidacion
import com.prestapp.app.core.resultado.Resultado
import com.prestapp.app.core.util.generarPrestAppId
import com.prestapp.app.core.util.validarContrasena
import com.prestapp.app.core.util.validarCorreo
import com.prestapp.app.core.util.validarNombre
import com.prestapp.app.domain.modelo.Usuario
import com.prestapp.app.domain.repositorio.AutenticacionRepositorio
import com.prestapp.app.domain.repositorio.UsuarioRepositorio

class RegistrarUsuarioCaso(
    private val autenticacionRepositorio: AutenticacionRepositorio,
    private val usuarioRepositorio: UsuarioRepositorio,
) {
    fun validar(
        nombreReal: String,
        apellidoReal: String,
        nombreMostrado: String,
        correo: String,
        contrasena: String,
    ): Map<CampoFormulario, ReglaValidacion> = buildMap {
        validarNombre(nombreReal)?.let { put(CampoFormulario.NOMBRE_REAL, it) }
        validarNombre(apellidoReal)?.let { put(CampoFormulario.APELLIDO_REAL, it) }
        validarNombre(nombreMostrado)?.let { put(CampoFormulario.NOMBRE_MOSTRADO, it) }
        validarCorreo(correo)?.let { put(CampoFormulario.CORREO, it) }
        validarContrasena(contrasena)?.let { put(CampoFormulario.CONTRASENA, it) }
    }

    suspend operator fun invoke(
        nombreReal: String,
        apellidoReal: String,
        nombreMostrado: String,
        correo: String,
        contrasena: String,
    ): Resultado<String> {
        val errores = validar(nombreReal, apellidoReal, nombreMostrado, correo, contrasena)
        if (errores.isNotEmpty()) {
            val primero = errores.entries.first()
            return Resultado.Error(ErrorDominio.Validacion(primero.key, primero.value))
        }

        val correoNormalizado = correo.trim().lowercase()
        val uid = when (val resultado = autenticacionRepositorio.registrar(correoNormalizado, contrasena)) {
            is Resultado.Exito -> resultado.valor
            is Resultado.Error -> return resultado
        }

        val usuario = Usuario(
            uid = uid,
            correo = correoNormalizado,
            nombreReal = nombreReal.trim(),
            apellidoReal = apellidoReal.trim(),
            nombreMostrado = nombreMostrado.trim(),
            prestAppId = generarPrestAppId(),
            creadoEn = 0L,
            actualizadoEn = 0L,
        )

        return when (usuarioRepositorio.crearPerfil(usuario)) {
            is Resultado.Exito -> Resultado.Exito(uid)
            is Resultado.Error -> {
                autenticacionRepositorio.eliminarCuentaActual()
                Resultado.Error(ErrorDominio.ErrorDesconocido)
            }
        }
    }
}
