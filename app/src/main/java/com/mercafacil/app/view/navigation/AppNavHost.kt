package com.mercafacil.app.view.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mercafacil.app.controller.AuthController
import com.mercafacil.app.controller.TiendaController
import com.mercafacil.app.view.screens.HomeScreen
import com.mercafacil.app.view.screens.LoginScreen
import com.mercafacil.app.view.screens.RegisterCustomerScreen
import com.mercafacil.app.view.screens.RegisterSellerScreen
import com.mercafacil.app.view.screens.RegisterStoreScreen
import com.mercafacil.app.view.screens.SelectRoleScreen

// El mapa de la app: dice qué pantalla se muestra y a dónde se puede ir desde cada una
@Composable
fun AppNavHost(
    navController: NavHostController,
    controller: AuthController
) {
    val tiendaController: TiendaController = viewModel()

    // Cuando alguien inicia sesión o se registra, se va a la pantalla principal
    LaunchedEffect(controller.usuarioActual) {
        if (controller.usuarioActual != null) {
            // ¿Viene de registrarse como vendedor?
            val vendedorNuevo =
                navController.currentDestination?.route == AppRoute.RegisterSeller.route
            navController.navigate(AppRoute.Home.route) {
                popUpTo(AppRoute.Login.route) { inclusive = true }
            }
            // El vendedor nuevo pasa directo a registrar su tienda
            if (vendedorNuevo) navController.navigate(AppRoute.RegisterStore.route)
        }
    }

    NavHost(
        navController = navController,
        startDestination = AppRoute.Login.route
    ) {
        composable(AppRoute.Login.route) {
            LoginScreen(
                controller = controller,
                onGoToSelectRole = { navController.navigate(AppRoute.SelectRole.route) }
            )
        }

        composable(AppRoute.SelectRole.route) {
            SelectRoleScreen(
                onGoToRegisterSeller = { navController.navigate(AppRoute.RegisterSeller.route) },
                onGoToRegisterCustomer = { navController.navigate(AppRoute.RegisterCustomer.route) }
            )
        }

        composable(AppRoute.RegisterSeller.route) {
            RegisterSellerScreen(
                controller = controller,
                onBack = { navController.popBackStack() }
            )
        }

        composable(AppRoute.RegisterCustomer.route) {
            RegisterCustomerScreen(
                controller = controller,
                onBack = { navController.popBackStack() }
            )
        }

        composable(AppRoute.RegisterStore.route) {
            LaunchedEffect(Unit) { tiendaController.limpiarError() }
            RegisterStoreScreen(
                cargando = tiendaController.cargando,
                errorExterno = tiendaController.mensajeError,
                onGuardar = { nombre, descripcion, categoria, direccion, telefono ->
                    tiendaController.guardarTienda(
                        vendedorUid = controller.usuarioActual?.uid ?: "",
                        nombre = nombre,
                        descripcion = descripcion,
                        categoria = categoria,
                        direccion = direccion,
                        telefono = telefono,
                        alTerminar = { navController.popBackStack() }
                    )
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(AppRoute.Home.route) {
            HomeScreen(
                controller = controller,
                tiendaController = tiendaController,
                onRegisterStore = { navController.navigate(AppRoute.RegisterStore.route) },
                onLogout = {
                    controller.cerrarSesion()
                    navController.navigate(AppRoute.Login.route) {
                        popUpTo(AppRoute.Home.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
