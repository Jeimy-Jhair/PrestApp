package com.prestapp.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import com.prestapp.app.core.navegacion.PrestAppNavHost
import com.prestapp.app.core.ui.theme.PrestAppTheme
import com.prestapp.app.di.ContenedorDependencias

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val contenedor = remember { ContenedorDependencias() }
            PrestAppTheme {
                PrestAppNavHost(contenedor = contenedor)
            }
        }
    }
}
