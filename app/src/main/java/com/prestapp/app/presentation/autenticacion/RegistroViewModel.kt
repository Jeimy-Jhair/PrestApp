package com.prestapp.app.presentation.autenticacion

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.prestapp.app.core.resultado.CampoFormulario
import com.prestapp.app.core.resultado.ErrorDominio
import com.prestapp.app.core.resultado.ReglaValidacion
import com.prestapp.app.core.resultado.Resultado
import com.prestapp.app.domain.caso.RegistrarUsuarioCaso
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RegistroUiState(
    val nombreReal: String = "",
    val apellidoReal: String = "",
    val nombreMostrado: String = "",
    val correo: String = "",
    val contrasena: String = "",
    val errores: Map<CampoFormulario, ReglaValidacion> = emptyMap(),
    val errorGeneral: ErrorDominio? = null,
    val cargando: Boolean = false,
    val registroExitoso: Boolean = false,
)

class RegistroViewModel(
    private val registrarUsuarioCaso: RegistrarUsuarioCaso,
) : ViewModel() {
    private val _estado = MutableStateFlow(RegistroUiState())
    val estado: StateFlow<RegistroUiState> = _estado.asStateFlow()

    fun alCambiarNombreReal(valor: String) {
        _estado.update { it.copy(nombreReal = valor, errores = it.errores - CampoFormulario.NOMBRE_REAL, errorGeneral = null) }
    }

    fun alCambiarApellidoReal(valor: String) {
        _estado.update { it.copy(apellidoReal = valor, errores = it.errores - CampoFormulario.APELLIDO_REAL, errorGeneral = null) }
    }

    fun alCambiarNombreMostrado(valor: String) {
        _estado.update { it.copy(nombreMostrado = valor, errores = it.errores - CampoFormulario.NOMBRE_MOSTRADO, errorGeneral = null) }
    }

    fun alCambiarCorreo(valor: String) {
        _estado.update { it.copy(correo = valor, errores = it.errores - CampoFormulario.CORREO, errorGeneral = null) }
    }

    fun alCambiarContrasena(valor: String) {
        _estado.update { it.copy(contrasena = valor, errores = it.errores - CampoFormulario.CONTRASENA, errorGeneral = null) }
    }

    fun alRegistrarse() {
        val actual = _estado.value
        if (actual.cargando) return

        val errores = registrarUsuarioCaso.validar(
            nombreReal = actual.nombreReal,
            apellidoReal = actual.apellidoReal,
            nombreMostrado = actual.nombreMostrado,
            correo = actual.correo,
            contrasena = actual.contrasena,
        )
        if (errores.isNotEmpty()) {
            _estado.update { it.copy(errores = errores, errorGeneral = null) }
            return
        }

        _estado.update { it.copy(cargando = true, errores = emptyMap(), errorGeneral = null) }
        viewModelScope.launch {
            when (val resultado = registrarUsuarioCaso(
                nombreReal = actual.nombreReal,
                apellidoReal = actual.apellidoReal,
                nombreMostrado = actual.nombreMostrado,
                correo = actual.correo,
                contrasena = actual.contrasena,
            )) {
                is Resultado.Exito -> _estado.update { it.copy(cargando = false, registroExitoso = true) }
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
        fun fabrica(registrarUsuarioCaso: RegistrarUsuarioCaso): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T =
                    RegistroViewModel(registrarUsuarioCaso) as T
            }
    }
}
