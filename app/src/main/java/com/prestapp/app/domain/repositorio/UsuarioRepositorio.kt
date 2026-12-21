package com.prestapp.app.domain.repositorio

import com.prestapp.app.core.resultado.Resultado
import com.prestapp.app.domain.modelo.Usuario

interface UsuarioRepositorio {
    suspend fun crearPerfil(usuario: Usuario): Resultado<Unit>
}
