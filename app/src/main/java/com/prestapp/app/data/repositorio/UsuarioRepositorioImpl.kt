package com.prestapp.app.data.repositorio

import com.prestapp.app.core.resultado.Resultado
import com.prestapp.app.data.firebase.FirestoreDataSource
import com.prestapp.app.data.mapper.UsuarioMapper
import com.prestapp.app.domain.modelo.Usuario
import com.prestapp.app.domain.repositorio.UsuarioRepositorio

class UsuarioRepositorioImpl(
    private val firestoreDataSource: FirestoreDataSource,
    private val usuarioMapper: UsuarioMapper,
) : UsuarioRepositorio {
    override suspend fun crearPerfil(usuario: Usuario): Resultado<Unit> =
        firestoreDataSource.crearUsuario(usuario.uid, usuarioMapper.aFirestore(usuario))
}
