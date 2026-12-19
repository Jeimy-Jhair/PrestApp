package com.prestapp.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.prestapp.app.core.navegacion.PrestAppNavHost
import com.prestapp.app.core.ui.theme.PrestAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PrestAppTheme {
                PrestAppNavHost()
            }
        }
    }
}
