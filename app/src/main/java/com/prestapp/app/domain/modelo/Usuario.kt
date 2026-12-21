package com.prestapp.app.domain.modelo

data class Usuario(
    val uid: String,
    val correo: String,
    val nombreReal: String,
    val apellidoReal: String,
    val nombreMostrado: String,
    val prestAppId: String,
    val creadoEn: Long,
    val actualizadoEn: Long
)
