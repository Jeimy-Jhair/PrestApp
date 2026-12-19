package com.prestapp.app.presentation.autenticacion

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.prestapp.app.R
import com.prestapp.app.core.ui.theme.PrestAppTheme

@Composable
fun InicioSesionScreen(
    onIniciarSesion: () -> Unit,
    onRegistrarse: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(modifier = modifier.fillMaxSize()) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = stringResource(R.string.inicio_sesion_titulo),
                style = MaterialTheme.typography.headlineMedium,
            )
            Text(
                text = stringResource(R.string.inicio_sesion_descripcion),
                style = MaterialTheme.typography.bodyLarge,
            )
            Button(onClick = onIniciarSesion) {
                Text(text = stringResource(R.string.inicio_sesion_iniciar))
            }
            TextButton(onClick = onRegistrarse) {
                Text(text = stringResource(R.string.registrarse))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun InicioSesionScreenPreview() {
    PrestAppTheme {
        InicioSesionScreen(
            onIniciarSesion = {},
            onRegistrarse = {},
        )
    }
}
