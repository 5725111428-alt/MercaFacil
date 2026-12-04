package com.mercafacil.app.view.navigation

// Las "direcciones" de cada pantalla de la app
sealed class AppRoute(val route: String) {
    data object Login : AppRoute("login")
    data object SelectRole : AppRoute("select_role")
    data object RegisterSeller : AppRoute("register_seller")
    data object RegisterCustomer : AppRoute("register_customer")
    data object RegisterStore : AppRoute("register_store")
    data object Home : AppRoute("home")
}
