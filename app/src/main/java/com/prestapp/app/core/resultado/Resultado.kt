package com.prestapp.app.core.resultado

sealed interface Resultado<out T> {
    data class Exito<T>(val valor: T) : Resultado<T>
    data class Error(val error: ErrorDominio) : Resultado<Nothing>
}
