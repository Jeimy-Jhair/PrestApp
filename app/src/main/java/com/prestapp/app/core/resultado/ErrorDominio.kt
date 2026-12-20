package com.prestapp.app.core.resultado

enum class CampoFormulario { NOMBRE_REAL, APELLIDO_REAL, NOMBRE_MOSTRADO, CORREO, CONTRASENA }

enum class ReglaValidacion {
    VACIO, LONGITUD_MAXIMA, FORMATO_CORREO,
    CONTRASENA_CORTA, CONTRASENA_SIN_MAYUSCULA, CONTRASENA_SIN_MINUSCULA, CONTRASENA_SIN_NUMERO
}

sealed interface ErrorDominio {
    data class Validacion(val campo: CampoFormulario, val regla: ReglaValidacion) : ErrorDominio
    data object CorreoYaRegistrado : ErrorDominio
    data object CredencialesInvalidas : ErrorDominio
    data object SinConexion : ErrorDominio
    data object ErrorDesconocido : ErrorDominio
}
