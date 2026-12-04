package com.mercafacil.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.mercafacil.app.controller.AuthController
import com.mercafacil.app.ui.theme.MercaFacilTheme
import com.mercafacil.app.view.navigation.AppNavHost

// Punto de entrada: es lo primero que Android abre
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MercaFacilTheme {
                val navController = rememberNavController()
                val controller: AuthController = viewModel()
                AppNavHost(navController = navController, controller = controller)
            }
        }
    }
}
