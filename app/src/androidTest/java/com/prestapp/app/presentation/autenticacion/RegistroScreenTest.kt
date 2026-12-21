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

class RegistroScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun muestraElTituloYLosCincoCampos() {
        composeRule.setContent {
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

        composeRule.onNodeWithText(composeRule.activity.getString(R.string.registro_nombre_real)).assertIsDisplayed()
        composeRule.onNodeWithText(composeRule.activity.getString(R.string.registro_apellido_real)).assertIsDisplayed()
        composeRule.onNodeWithText(composeRule.activity.getString(R.string.registro_nombre_mostrado)).assertIsDisplayed()
        composeRule.onNodeWithText(composeRule.activity.getString(R.string.registro_correo)).assertIsDisplayed()
        composeRule.onNodeWithText(composeRule.activity.getString(R.string.registro_contrasena)).assertIsDisplayed()
        composeRule.onNodeWithText(composeRule.activity.getString(R.string.registrarse)).assertIsEnabled()
    }

    @Test
    fun muestraErrorObligatorioEnCadaCampoConError() {
        val estado = RegistroUiState(
            errores = CampoFormulario.entries.associateWith { ReglaValidacion.VACIO },
        )
        composeRule.setContent {
            PrestAppTheme {
                RegistroScreen(
                    estado = estado,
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

        val obligatorio = composeRule.activity.getString(R.string.error_campo_obligatorio)
        composeRule.onAllNodesWithText(obligatorio).assertCountEquals(5)
    }

    @Test
    fun botonRegistrarseSeDeshabilitaMientrasCarga() {
        composeRule.setContent {
            PrestAppTheme {
                RegistroScreen(
                    estado = RegistroUiState(cargando = true),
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

        composeRule.onNodeWithText(composeRule.activity.getString(R.string.registrarse)).assertIsNotEnabled()
    }

    @Test
    fun muestraErrorGeneralDeCorreoYaRegistrado() {
        composeRule.setContent {
            PrestAppTheme {
                RegistroScreen(
                    estado = RegistroUiState(errorGeneral = ErrorDominio.CorreoYaRegistrado),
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

        val mensaje = composeRule.activity.getString(R.string.error_correo_ya_registrado)
        composeRule.onNodeWithText(mensaje).assertIsDisplayed()
    }

    @Test
    fun pulsarRegistrarseInvocaElCallback() {
        var pulsado = false
        composeRule.setContent {
            PrestAppTheme {
                RegistroScreen(
                    estado = RegistroUiState(),
                    alCambiarNombreReal = {},
                    alCambiarApellidoReal = {},
                    alCambiarNombreMostrado = {},
                    alCambiarCorreo = {},
                    alCambiarContrasena = {},
                    alRegistrarse = { pulsado = true },
                    onYaTengoCuenta = {},
                )
            }
        }

        composeRule.onNodeWithText(composeRule.activity.getString(R.string.registrarse)).performClick()

        assertTrue(pulsado)
    }
}
