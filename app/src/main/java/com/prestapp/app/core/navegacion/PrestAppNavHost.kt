package com.prestapp.app.core.navegacion

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.prestapp.app.presentation.autenticacion.InicioSesionScreen
import com.prestapp.app.presentation.autenticacion.RegistroScreen
import com.prestapp.app.presentation.inicio.InicioScreen

@Composable
fun PrestAppNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Ruta.InicioSesion.ruta,
        modifier = modifier,
    ) {
        composable(Ruta.InicioSesion.ruta) {
            InicioSesionScreen(
                onIniciarSesion = { navController.navegarAInicio() },
                onRegistrarse = { navController.navigate(Ruta.Registro.ruta) },
            )
        }
        composable(Ruta.Registro.ruta) {
            RegistroScreen(
                onRegistrarse = { navController.navegarAInicio() },
                onYaTengoCuenta = { navController.popBackStack() },
            )
        }
        composable(Ruta.Inicio.ruta) {
            InicioScreen()
        }
    }
}

private fun NavHostController.navegarAInicio() {
    navigate(Ruta.Inicio.ruta) {
        popUpTo(Ruta.InicioSesion.ruta) {
            inclusive = true
        }
    }
}
