package com.prestapp.app.presentation.autenticacion

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.prestapp.app.core.resultado.CampoFormulario
import com.prestapp.app.core.resultado.ErrorDominio
import com.prestapp.app.core.resultado.ReglaValidacion
import com.prestapp.app.core.resultado.Resultado
import com.prestapp.app.domain.caso.IniciarSesionCaso
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class InicioSesionUiState(
    val correo: String = "",
    val contrasena: String = "",
    val errores: Map<CampoFormulario, ReglaValidacion> = emptyMap(),
    val errorGeneral: ErrorDominio? = null,
    val cargando: Boolean = false,
    val sesionIniciada: Boolean = false,
)

class InicioSesionViewModel(
    private val iniciarSesionCaso: IniciarSesionCaso,
) : ViewModel() {
    private val _estado = MutableStateFlow(InicioSesionUiState())
    val estado: StateFlow<InicioSesionUiState> = _estado.asStateFlow()

    fun alCambiarCorreo(valor: String) {
        _estado.update { it.copy(correo = valor, errores = it.errores - CampoFormulario.CORREO, errorGeneral = null) }
    }

    fun alCambiarContrasena(valor: String) {
        _estado.update { it.copy(contrasena = valor, errores = it.errores - CampoFormulario.CONTRASENA, errorGeneral = null) }
    }

    fun alIniciarSesion() {
        val actual = _estado.value
        if (actual.cargando) return

        val errores = iniciarSesionCaso.validar(
            correo = actual.correo,
            contrasena = actual.contrasena,
        )
        if (errores.isNotEmpty()) {
            _estado.update { it.copy(errores = errores, errorGeneral = null) }
            return
        }

        _estado.update { it.copy(cargando = true, errores = emptyMap(), errorGeneral = null) }
        viewModelScope.launch {
            when (val resultado = iniciarSesionCaso(
                correo = actual.correo,
                contrasena = actual.contrasena,
            )) {
                is Resultado.Exito -> _estado.update { it.copy(cargando = false, sesionIniciada = true) }
                is Resultado.Error -> _estado.update { estado ->
                    when (val error = resultado.error) {
                        is ErrorDominio.Validacion -> estado.copy(
                            cargando = false,
                            errores = mapOf(error.campo to error.regla),
                        )
                        else -> estado.copy(cargando = false, errorGeneral = error)
                    }
                }
            }
        }
    }

    companion object {
        fun fabrica(iniciarSesionCaso: IniciarSesionCaso): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T =
                    InicioSesionViewModel(iniciarSesionCaso) as T
            }
    }
}
