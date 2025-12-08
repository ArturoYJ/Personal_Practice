package com.pruebas.examenunidad3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.pruebas.examenunidad3.ui.navigation.AppNavigation
import com.pruebas.examenunidad3.ui.theme.ExamenUnidad3Theme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExamenUnidad3Theme {
                AppNavigation()
            }
        }
    }
}