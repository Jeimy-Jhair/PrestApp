package com.prestapp.app.core.util

import java.security.SecureRandom

private val caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"
private val aleatorio = SecureRandom()

fun generarPrestAppId(): String {
    val sufijo = StringBuilder(6)
    repeat(6) {
        sufijo.append(caracteres[aleatorio.nextInt(caracteres.length)])
    }
    return "PA-$sufijo"
}
