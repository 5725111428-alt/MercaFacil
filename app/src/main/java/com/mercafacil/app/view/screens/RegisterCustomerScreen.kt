package com.mercafacil.app.view.screens

import androidx.compose.runtime.Composable
import com.mercafacil.app.R
import com.mercafacil.app.controller.AuthController
import com.mercafacil.app.model.Rol

// VIEW: registro del cliente
@Composable
fun RegisterCustomerScreen(
    controller: AuthController,
    onBack: () -> Unit
) {
    RegisterForm(
        titulo = "Registro del Cliente",
        icono = R.drawable.mf_cliente,
        textoBoton = "Registrar",
        rol = Rol.CLIENTE,
        controller = controller,
        onBack = onBack
    )
}
