package com.mercafacil.app.controller

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.mercafacil.app.model.RepositorioUsuarios
import com.mercafacil.app.model.Rol
import com.mercafacil.app.model.Usuario

// CONTROLLER: recibe lo que hace el usuario en la pantalla,
// consulta al Model y le dice a la View qué mostrar.
class AuthController : ViewModel() {

    var usuarioActual by mutableStateOf<Usuario?>(null)
        private set

    var mensajeError by mutableStateOf<String?>(null)
        private set

    var cargando by mutableStateOf(false)
        private set

    // Al abrir la app, recupera la sesión que haya quedado abierta
    init {
        RepositorioUsuarios.usuarioConSesion { usuario ->
            if (usuario != null) usuarioActual = usuario
        }
    }

    fun iniciarSesion(correo: String, contrasena: String) {
        if (correo.isBlank() || contrasena.isBlank()) {
            mensajeError = "Escribe tu correo y contraseña"
            return
        }
        cargando = true
        RepositorioUsuarios.iniciarSesion(correo.trim(), contrasena) { usuario, error ->
            cargando = false
            if (usuario == null) {
                mensajeError = error
            } else {
                mensajeError = null
                usuarioActual = usuario
            }
        }
    }

    fun registrar(
        nombre: String,
        apellidos: String,
        correo: String,
        contrasena: String,
        telefono: String,
        rol: Rol
    ) {
        if (nombre.isBlank() || apellidos.isBlank() || correo.isBlank() ||
            contrasena.isBlank() || telefono.isBlank()
        ) {
            mensajeError = "Completa todos los campos"
            return
        }
        if (!correo.contains("@")) {
            mensajeError = "Escribe un correo válido"
            return
        }
        if (contrasena.length < 6) {
            mensajeError = "La contraseña debe tener al menos 6 caracteres"
            return
        }
        cargando = true
        RepositorioUsuarios.registrar(
            nombre.trim(), apellidos.trim(), correo.trim(), contrasena, telefono.trim(), rol
        ) { usuario, error ->
            cargando = false
            if (usuario == null) {
                mensajeError = error
            } else {
                mensajeError = null
                usuarioActual = usuario
            }
        }
    }

    fun limpiarError() {
        mensajeError = null
    }

    fun cerrarSesion() {
        RepositorioUsuarios.cerrarSesion()
        usuarioActual = null
    }
}
