package com.mercafacil.app.model

// MODEL: representa una tienda registrada por un vendedor.
// Se relaciona con el vendedor por medio de vendedorUid (su uid en Firebase).
data class Tienda(
    val id: String = "",
    val vendedorUid: String = "",
    val nombre: String = "",
    val descripcion: String = "",
    val categoria: String = "",
    val direccion: String = "",
    val telefono: String = ""
)
