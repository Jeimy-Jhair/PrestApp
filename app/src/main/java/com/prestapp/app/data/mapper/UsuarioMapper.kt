package com.prestapp.app.data.mapper

import com.prestapp.app.domain.modelo.Usuario
import com.google.firebase.firestore.FieldValue

class UsuarioMapper {
    fun aFirestore(usuario: Usuario): Map<String, Any> = mapOf(
        "uid" to usuario.uid,
        "correo" to usuario.correo,
        "nombreReal" to usuario.nombreReal,
        "apellidoReal" to usuario.apellidoReal,
        "nombreMostrado" to usuario.nombreMostrado,
        "prestAppId" to usuario.prestAppId,
        "creadoEn" to FieldValue.serverTimestamp(),
        "actualizadoEn" to FieldValue.serverTimestamp(),
    )
}
