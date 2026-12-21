package com.prestapp.app.presentation.autenticacion

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.prestapp.app.R
import com.prestapp.app.core.resultado.CampoFormulario
import com.prestapp.app.core.resultado.ErrorDominio
import com.prestapp.app.core.resultado.ReglaValidacion
import com.prestapp.app.core.ui.theme.PrestAppTheme

@Composable
fun RegistroScreen(
    estado: RegistroUiState,
    alCambiarNombreReal: (String) -> Unit,
    alCambiarApellidoReal: (String) -> Unit,
    alCambiarNombreMostrado: (String) -> Unit,
    alCambiarCorreo: (String) -> Unit,
    alCambiarContrasena: (String) -> Unit,
    alRegistrarse: () -> Unit,
    onYaTengoCuenta: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(modifier = modifier.fillMaxSize()) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = stringResource(R.string.registro_titulo),
                style = MaterialTheme.typography.headlineMedium,
            )
            Text(
                text = stringResource(R.string.registro_descripcion),
                style = MaterialTheme.typography.bodyLarge,
            )
            CampoRegistro(
                valor = estado.nombreReal,
                etiqueta = stringResource(R.string.registro_nombre_real),
                error = estado.errores[CampoFormulario.NOMBRE_REAL],
                habilitado = !estado.cargando,
                alCambiar = alCambiarNombreReal,
            )
            CampoRegistro(
                valor = estado.apellidoReal,
                etiqueta = stringResource(R.string.registro_apellido_real),
                error = estado.errores[CampoFormulario.APELLIDO_REAL],
                habilitado = !estado.cargando,
                alCambiar = alCambiarApellidoReal,
            )
            CampoRegistro(
                valor = estado.nombreMostrado,
                etiqueta = stringResource(R.string.registro_nombre_mostrado),
                error = estado.errores[CampoFormulario.NOMBRE_MOSTRADO],
                habilitado = !estado.cargando,
                alCambiar = alCambiarNombreMostrado,
            )
            CampoRegistro(
                valor = estado.correo,
                etiqueta = stringResource(R.string.registro_correo),
                error = estado.errores[CampoFormulario.CORREO],
                habilitado = !estado.cargando,
                tipoTeclado = KeyboardType.Email,
                alCambiar = alCambiarCorreo,
            )
            CampoRegistro(
                valor = estado.contrasena,
                etiqueta = stringResource(R.string.registro_contrasena),
                error = estado.errores[CampoFormulario.CONTRASENA],
                habilitado = !estado.cargando,
                tipoTeclado = KeyboardType.Password,
                esContrasena = true,
                alCambiar = alCambiarContrasena,
            )
            estado.errorGeneral?.let { errorGeneral ->
                TextoErrorGeneral(error = errorGeneral)
            }
            Button(
                onClick = alRegistrarse,
                enabled = !estado.cargando,
                modifier = Modifier.fillMaxWidth(),
            ) {
                if (estado.cargando) {
                    CircularProgressIndicator(modifier = Modifier.size(18.dp))
                }
                Text(text = stringResource(R.string.registrarse))
            }
            TextButton(onClick = onYaTengoCuenta) {
                Text(text = stringResource(R.string.ya_tengo_cuenta))
            }
        }
    }
}

@Composable
private fun CampoRegistro(
    valor: String,
    etiqueta: String,
    error: ReglaValidacion?,
    habilitado: Boolean,
    alCambiar: (String) -> Unit,
    tipoTeclado: KeyboardType = KeyboardType.Text,
    esContrasena: Boolean = false,
) {
    OutlinedTextField(
        value = valor,
        onValueChange = alCambiar,
        label = { Text(text = etiqueta) },
        supportingText = error?.let { regla ->
            { Text(text = mensajeError(regla)) }
        },
        isError = error != null,
        enabled = habilitado,
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = tipoTeclado),
        visualTransformation = if (esContrasena) PasswordVisualTransformation() else VisualTransformation.None,
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
private fun TextoErrorGeneral(error: ErrorDominio) {
    val mensaje = when (error) {
        is ErrorDominio.CorreoYaRegistrado -> stringResource(R.string.error_correo_ya_registrado)
        is ErrorDominio.SinConexion -> stringResource(R.string.error_sin_conexion)
        is ErrorDominio.CredencialesInvalidas -> stringResource(R.string.error_desconocido)
        is ErrorDominio.ErrorDesconocido -> stringResource(R.string.error_desconocido)
        is ErrorDominio.Validacion -> null
    }
    if (mensaje != null) {
        Text(
            text = mensaje,
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

@Composable
private fun mensajeError(regla: ReglaValidacion): String = stringResource(
    when (regla) {
        ReglaValidacion.VACIO -> R.string.error_campo_obligatorio
        ReglaValidacion.LONGITUD_MAXIMA -> R.string.error_longitud_maxima
        ReglaValidacion.FORMATO_CORREO -> R.string.error_formato_correo
        ReglaValidacion.CONTRASENA_CORTA -> R.string.error_contrasena_corta
        ReglaValidacion.CONTRASENA_SIN_MAYUSCULA -> R.string.error_contrasena_sin_mayuscula
        ReglaValidacion.CONTRASENA_SIN_MINUSCULA -> R.string.error_contrasena_sin_minuscula
        ReglaValidacion.CONTRASENA_SIN_NUMERO -> R.string.error_contrasena_sin_numero
    }
)

@Preview(showBackground = true)
@Composable
private fun RegistroScreenPreview() {
    PrestAppTheme {
        RegistroScreen(
            estado = RegistroUiState(),
            alCambiarNombreReal = {},
            alCambiarApellidoReal = {},
            alCambiarNombreMostrado = {},
            alCambiarCorreo = {},
            alCambiarContrasena = {},
            alRegistrarse = {},
            onYaTengoCuenta = {},
        )
    }
}
