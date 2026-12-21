package com.prestapp.app.presentation.autenticacion

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.prestapp.app.R
import com.prestapp.app.core.resultado.CampoFormulario
import com.prestapp.app.core.resultado.ErrorDominio
import com.prestapp.app.core.resultado.ReglaValidacion
import com.prestapp.app.core.ui.theme.PrestAppTheme
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class InicioSesionScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun muestraElTituloYLosDosCampos() {
        composeRule.setContent {
            PrestAppTheme {
                InicioSesionScreen(
                    estado = InicioSesionUiState(),
                    alCambiarCorreo = {},
                    alCambiarContrasena = {},
                    alIniciarSesion = {},
                    onRegistrarse = {},
                )
            }
        }

        composeRule.onNodeWithText(composeRule.activity.getString(R.string.inicio_sesion_titulo)).assertIsDisplayed()
        composeRule.onNodeWithText(composeRule.activity.getString(R.string.registro_correo)).assertIsDisplayed()
        composeRule.onNodeWithText(composeRule.activity.getString(R.string.registro_contrasena)).assertIsDisplayed()
        composeRule.onNodeWithText(composeRule.activity.getString(R.string.inicio_sesion_iniciar)).assertIsEnabled()
    }

    @Test
    fun muestraErrorObligatorioEnCadaCampoConError() {
        val estado = InicioSesionUiState(
            errores = mapOf(
                CampoFormulario.CORREO to ReglaValidacion.VACIO,
                CampoFormulario.CONTRASENA to ReglaValidacion.VACIO,
            ),
        )
        composeRule.setContent {
            PrestAppTheme {
                InicioSesionScreen(
                    estado = estado,
                    alCambiarCorreo = {},
                    alCambiarContrasena = {},
                    alIniciarSesion = {},
                    onRegistrarse = {},
                )
            }
        }

        val obligatorio = composeRule.activity.getString(R.string.error_campo_obligatorio)
        composeRule.onAllNodesWithText(obligatorio).assertCountEquals(2)
    }

    @Test
    fun botonIniciarSesionSeDeshabilitaMientrasCarga() {
        composeRule.setContent {
            PrestAppTheme {
                InicioSesionScreen(
                    estado = InicioSesionUiState(cargando = true),
                    alCambiarCorreo = {},
                    alCambiarContrasena = {},
                    alIniciarSesion = {},
                    onRegistrarse = {},
                )
            }
        }

        composeRule.onNodeWithText(composeRule.activity.getString(R.string.inicio_sesion_iniciar)).assertIsNotEnabled()
    }

    @Test
    fun muestraErrorGeneralDeCredencialesInvalidas() {
        composeRule.setContent {
            PrestAppTheme {
                InicioSesionScreen(
                    estado = InicioSesionUiState(errorGeneral = ErrorDominio.CredencialesInvalidas),
                    alCambiarCorreo = {},
                    alCambiarContrasena = {},
                    alIniciarSesion = {},
                    onRegistrarse = {},
                )
            }
        }

        val mensaje = composeRule.activity.getString(R.string.error_credenciales_invalidas)
        composeRule.onNodeWithText(mensaje).assertIsDisplayed()
    }

    @Test
    fun pulsarIniciarSesionInvocaElCallback() {
        var pulsado = false
        composeRule.setContent {
            PrestAppTheme {
                InicioSesionScreen(
                    estado = InicioSesionUiState(),
                    alCambiarCorreo = {},
                    alCambiarContrasena = {},
                    alIniciarSesion = { pulsado = true },
                    onRegistrarse = {},
                )
            }
        }

        composeRule.onNodeWithText(composeRule.activity.getString(R.string.inicio_sesion_iniciar)).performClick()

        assertTrue(pulsado)
    }
}
