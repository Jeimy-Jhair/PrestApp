package com.prestapp.app.core.navegacion

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.prestapp.app.di.ContenedorDependencias
import com.prestapp.app.presentation.autenticacion.InicioSesionScreen
import com.prestapp.app.presentation.autenticacion.InicioSesionViewModel
import com.prestapp.app.presentation.autenticacion.RegistroScreen
import com.prestapp.app.presentation.autenticacion.RegistroViewModel
import com.prestapp.app.presentation.inicio.InicioScreen

@Composable
fun PrestAppNavHost(
    contenedor: ContenedorDependencias,
    modifier: Modifier = Modifier,
) {
    val navController = rememberNavController()
    val destinoInicial by produceState<String?>(initialValue = null) {
        value = if (contenedor.obtenerSesionCaso() != null) Ruta.Inicio.ruta else Ruta.InicioSesion.ruta
    }
    val destino = destinoInicial ?: return

    NavHost(
        navController = navController,
        startDestination = destino,
        modifier = modifier,
    ) {
        composable(Ruta.InicioSesion.ruta) {
            val inicioSesionViewModel: InicioSesionViewModel = viewModel(
                factory = InicioSesionViewModel.fabrica(contenedor.iniciarSesionCaso),
            )
            val estadoInicioSesion by inicioSesionViewModel.estado.collectAsState()

            LaunchedEffect(estadoInicioSesion.sesionIniciada) {
                if (estadoInicioSesion.sesionIniciada) {
                    navController.navegarAInicio()
                }
            }

            InicioSesionScreen(
                estado = estadoInicioSesion,
                alCambiarCorreo = inicioSesionViewModel::alCambiarCorreo,
                alCambiarContrasena = inicioSesionViewModel::alCambiarContrasena,
                alIniciarSesion = inicioSesionViewModel::alIniciarSesion,
                onRegistrarse = { navController.navigate(Ruta.Registro.ruta) },
            )
        }
        composable(Ruta.Registro.ruta) {
            val registroViewModel: RegistroViewModel = viewModel(
                factory = RegistroViewModel.fabrica(contenedor.registrarUsuarioCaso),
            )
            val estadoRegistro by registroViewModel.estado.collectAsState()

            LaunchedEffect(estadoRegistro.registroExitoso) {
                if (estadoRegistro.registroExitoso) {
                    navController.navegarAInicio()
                }
            }

            RegistroScreen(
                estado = estadoRegistro,
                alCambiarNombreReal = registroViewModel::alCambiarNombreReal,
                alCambiarApellidoReal = registroViewModel::alCambiarApellidoReal,
                alCambiarNombreMostrado = registroViewModel::alCambiarNombreMostrado,
                alCambiarCorreo = registroViewModel::alCambiarCorreo,
                alCambiarContrasena = registroViewModel::alCambiarContrasena,
                alRegistrarse = registroViewModel::alRegistrarse,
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
