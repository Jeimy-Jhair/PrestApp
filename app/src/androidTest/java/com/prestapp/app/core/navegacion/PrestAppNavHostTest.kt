package com.prestapp.app.core.navegacion

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.prestapp.app.MainActivity
import com.prestapp.app.R
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class PrestAppNavHostTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun navegaDeInicioSesionARegistroYVuelve() {
        val inicioSesion = composeRule.activity.getString(R.string.inicio_sesion_descripcion)
        val registro = composeRule.activity.getString(R.string.registro_descripcion)
        val registrarse = composeRule.activity.getString(R.string.registrarse)
        val yaTengoCuenta = composeRule.activity.getString(R.string.ya_tengo_cuenta)

        composeRule.onNodeWithText(inicioSesion).assertIsDisplayed()

        composeRule.onNodeWithText(registrarse).performClick()
        composeRule.onNodeWithText(registro).assertIsDisplayed()

        composeRule.onNodeWithText(yaTengoCuenta).performClick()
        composeRule.onNodeWithText(inicioSesion).assertIsDisplayed()
    }

    @Test
    fun alIniciarSesionNavegaAInicioYLimpiaElBackStack() {
        val inicioSesion = composeRule.activity.getString(R.string.inicio_sesion_descripcion)
        val iniciarSesion = composeRule.activity.getString(R.string.inicio_sesion_iniciar)
        val inicio = composeRule.activity.getString(R.string.inicio_descripcion)

        composeRule.onNodeWithText(inicioSesion).assertIsDisplayed()

        composeRule.onNodeWithText(iniciarSesion).performClick()
        composeRule.onNodeWithText(inicio).assertIsDisplayed()

        presionarAtras()
        assertTrue(composeRule.activity.isFinishing)
    }

    @Test
    fun alRegistrarseNavegaAInicioYLimpiaElBackStack() {
        val registrarse = composeRule.activity.getString(R.string.registrarse)
        val registro = composeRule.activity.getString(R.string.registro_descripcion)
        val inicio = composeRule.activity.getString(R.string.inicio_descripcion)

        composeRule.onNodeWithText(registrarse).performClick()
        composeRule.onNodeWithText(registro).assertIsDisplayed()

        composeRule.onNodeWithText(registrarse).performClick()
        composeRule.onNodeWithText(inicio).assertIsDisplayed()

        presionarAtras()
        assertTrue(composeRule.activity.isFinishing)
    }

    private fun presionarAtras() {
        composeRule.activityRule.scenario.onActivity { activity ->
            activity.onBackPressedDispatcher.onBackPressed()
        }
    }
}
