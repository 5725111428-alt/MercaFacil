package com.mercafacil.app.model

import com.google.firebase.firestore.FirebaseFirestore

// MODEL: guarda las tiendas en Firestore, colección "tiendas".
// Cada documento lleva el uid del vendedor que la registró.
object RepositorioTiendas {

    private val coleccion = FirebaseFirestore.getInstance().collection("tiendas")

    fun guardar(tienda: Tienda, resultado: (Boolean, String?) -> Unit) {
        val documento = coleccion.document()   // Firestore genera el id
        val datos = mapOf(
            "vendedorUid" to tienda.vendedorUid,
            "nombre" to tienda.nombre,
            "descripcion" to tienda.descripcion,
            "categoria" to tienda.categoria,
            "direccion" to tienda.direccion,
            "telefono" to tienda.telefono
        )
        documento.set(datos)
            .addOnSuccessListener { resultado(true, null) }
            .addOnFailureListener { resultado(false, "No se pudo guardar la tienda. Revisa tu internet") }
    }

    // Trae todas las tiendas registradas (para el Home del cliente)
    fun obtenerTodas(resultado: (List<Tienda>, String?) -> Unit) {
        coleccion.get()
            .addOnSuccessListener { consulta ->
                val tiendas = consulta.documents.map { doc ->
                    Tienda(
                        id = doc.id,
                        vendedorUid = doc.getString("vendedorUid") ?: "",
                        nombre = doc.getString("nombre") ?: "",
                        descripcion = doc.getString("descripcion") ?: "",
                        categoria = doc.getString("categoria") ?: "",
                        direccion = doc.getString("direccion") ?: "",
                        telefono = doc.getString("telefono") ?: ""
                    )
                }
                resultado(tiendas, null)
            }
            .addOnFailureListener { resultado(emptyList(), "No se pudieron cargar las tiendas") }
    }
}
