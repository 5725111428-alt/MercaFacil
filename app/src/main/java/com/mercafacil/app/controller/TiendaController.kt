package com.mercafacil.app.controller

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.mercafacil.app.model.RepositorioTiendas
import com.mercafacil.app.model.Tienda

// CONTROLLER: recibe los datos del formulario de tienda y le pide al Model que los guarde.
class TiendaController : ViewModel() {

    var mensajeError by mutableStateOf<String?>(null)
        private set

    var cargando by mutableStateOf(false)
        private set

    var tiendas by mutableStateOf<List<Tienda>>(emptyList())
        private set

    fun guardarTienda(
        vendedorUid: String,
        nombre: String,
        descripcion: String,
        categoria: String,
        direccion: String,
        telefono: String,
        alTerminar: () -> Unit
    ) {
        cargando = true
        val tienda = Tienda("", vendedorUid, nombre, descripcion, categoria, direccion, telefono)
        RepositorioTiendas.guardar(tienda) { ok, error ->
            cargando = false
            if (ok) {
                mensajeError = null
                alTerminar()
            } else {
                mensajeError = error
            }
        }
    }

    fun cargarTiendas() {
        cargando = true
        RepositorioTiendas.obtenerTodas { lista, error ->
            cargando = false
            tiendas = lista
            mensajeError = error
        }
    }

    fun limpiarError() {
        mensajeError = null
    }
}
