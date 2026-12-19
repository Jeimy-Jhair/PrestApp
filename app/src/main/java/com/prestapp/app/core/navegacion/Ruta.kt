package com.prestapp.app.core.navegacion

sealed class Ruta(val ruta: String) {
    object InicioSesion : Ruta("inicio_sesion")
    object Registro : Ruta("registro")
    object Inicio : Ruta("inicio")
}
