package com.prestapp.app.core.util

import com.prestapp.app.core.resultado.ReglaValidacion

private val patronCorreo = Regex("^[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,}$")

fun validarNombre(valor: String): ReglaValidacion? {
    val recortado = valor.trim()
    if (recortado.isEmpty()) return ReglaValidacion.VACIO
    if (recortado.length > 50) return ReglaValidacion.LONGITUD_MAXIMA
    return null
}

fun validarCorreo(correo: String): ReglaValidacion? {
    val normalizado = correo.trim().lowercase()
    if (!patronCorreo.matches(normalizado)) return ReglaValidacion.FORMATO_CORREO
    return null
}

fun validarContrasena(contrasena: String): ReglaValidacion? {
    if (contrasena.length < 8) return ReglaValidacion.CONTRASENA_CORTA
    if (contrasena.none { it.isUpperCase() }) return ReglaValidacion.CONTRASENA_SIN_MAYUSCULA
    if (contrasena.none { it.isLowerCase() }) return ReglaValidacion.CONTRASENA_SIN_MINUSCULA
    if (contrasena.none { it.isDigit() }) return ReglaValidacion.CONTRASENA_SIN_NUMERO
    return null
}
