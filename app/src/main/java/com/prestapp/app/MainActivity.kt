package com.prestapp.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.prestapp.app.core.ui.theme.PrestAppTheme
import com.prestapp.app.presentation.inicio.InicioScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PrestAppTheme {
                InicioScreen()
            }
        }
    }
}
