package com.mercafacil.app.view.screens

import androidx.compose.runtime.Composable
import com.mercafacil.app.R
import com.mercafacil.app.controller.AuthController
import com.mercafacil.app.model.Rol

// VIEW: registro del vendedor
@Composable
fun RegisterSellerScreen(
    controller: AuthController,
    onBack: () -> Unit
) {
    RegisterForm(
        titulo = "Registro del Vendedor",
        icono = R.drawable.mf_vendedor,
        textoBoton = "Siguiente",
        rol = Rol.VENDEDOR,
        controller = controller,
        onBack = onBack
    )
}
