package com.mercafacil.app.model

// MODEL: representa a una persona que usa la app.
// La contraseña NO se guarda aquí: la guarda Firebase Authentication.
data class Usuario(
    val uid: String = "",
    val nombre: String = "",
    val apellidos: String = "",
    val correo: String = "",
    val telefono: String = "",
    val rol: Rol = Rol.CLIENTE
)
