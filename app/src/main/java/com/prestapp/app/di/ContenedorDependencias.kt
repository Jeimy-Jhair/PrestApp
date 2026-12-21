package com.prestapp.app.di

import com.prestapp.app.data.firebase.AuthDataSource
import com.prestapp.app.data.firebase.FirestoreDataSource
import com.prestapp.app.data.mapper.UsuarioMapper
import com.prestapp.app.data.repositorio.AutenticacionRepositorioImpl
import com.prestapp.app.data.repositorio.UsuarioRepositorioImpl
import com.prestapp.app.domain.caso.IniciarSesionCaso
import com.prestapp.app.domain.caso.ObtenerSesionCaso
import com.prestapp.app.domain.caso.RegistrarUsuarioCaso
import com.prestapp.app.domain.repositorio.AutenticacionRepositorio
import com.prestapp.app.domain.repositorio.UsuarioRepositorio

class ContenedorDependencias {
    val autenticacionRepositorio: AutenticacionRepositorio by lazy {
        AutenticacionRepositorioImpl(AuthDataSource())
    }

    val usuarioRepositorio: UsuarioRepositorio by lazy {
        UsuarioRepositorioImpl(FirestoreDataSource(), UsuarioMapper())
    }

    val registrarUsuarioCaso: RegistrarUsuarioCaso by lazy {
        RegistrarUsuarioCaso(autenticacionRepositorio, usuarioRepositorio)
    }

    val iniciarSesionCaso: IniciarSesionCaso by lazy {
        IniciarSesionCaso(autenticacionRepositorio)
    }

    val obtenerSesionCaso: ObtenerSesionCaso by lazy {
        ObtenerSesionCaso(autenticacionRepositorio)
    }
}
