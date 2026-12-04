package com.mercafacil.app.model

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.firestore.FirebaseFirestore

// MODEL: habla con Firebase.
// - Authentication: correo y contraseña de cada usuario.
// - Firestore: colección "usuarios" (un documento por usuario, con su uid).
object RepositorioUsuarios {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()
    private val coleccion = db.collection("usuarios")

    fun registrar(
        nombre: String,
        apellidos: String,
        correo: String,
        contrasena: String,
        telefono: String,
        rol: Rol,
        resultado: (Usuario?, String?) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(correo, contrasena)
            .addOnSuccessListener { cred ->
                val uid = cred.user?.uid ?: ""
                val usuario = Usuario(uid, nombre, apellidos, correo, telefono, rol)
                val datos = mapOf(
                    "nombre" to nombre,
                    "apellidos" to apellidos,
                    "correo" to correo,
                    "telefono" to telefono,
                    "rol" to rol.name
                )
                coleccion.document(uid).set(datos)
                    .addOnSuccessListener { resultado(usuario, null) }
                    .addOnFailureListener { resultado(null, "No se pudo guardar tu perfil") }
            }
            .addOnFailureListener { e ->
                val mensaje = when (e) {
                    is FirebaseAuthUserCollisionException -> "Ese correo ya está registrado"
                    else -> "No se pudo registrar. Revisa tu internet"
                }
                resultado(null, mensaje)
            }
    }

    fun iniciarSesion(
        correo: String,
        contrasena: String,
        resultado: (Usuario?, String?) -> Unit
    ) {
        auth.signInWithEmailAndPassword(correo, contrasena)
            .addOnSuccessListener { cred ->
                val uid = cred.user?.uid ?: ""
                coleccion.document(uid).get()
                    .addOnSuccessListener { doc ->
                        if (doc.exists()) {
                            val usuario = Usuario(
                                uid = uid,
                                nombre = doc.getString("nombre") ?: "",
                                apellidos = doc.getString("apellidos") ?: "",
                                correo = doc.getString("correo") ?: correo,
                                telefono = doc.getString("telefono") ?: "",
                                rol = Rol.valueOf(doc.getString("rol") ?: Rol.CLIENTE.name)
                            )
                            resultado(usuario, null)
                        } else {
                            resultado(null, "No se encontró tu perfil")
                        }
                    }
                    .addOnFailureListener { resultado(null, "No se pudo cargar tu perfil") }
            }
            .addOnFailureListener { e ->
                val mensaje = when (e) {
                    is FirebaseAuthInvalidCredentialsException -> "Correo o contraseña incorrectos"
                    else -> "Correo o contraseña incorrectos, o sin internet"
                }
                resultado(null, mensaje)
            }
    }

    // Si ya había una sesión abierta, trae el perfil guardado
    fun usuarioConSesion(resultado: (Usuario?) -> Unit) {
        val uid = auth.currentUser?.uid
        if (uid == null) {
            resultado(null)
            return
        }
        coleccion.document(uid).get()
            .addOnSuccessListener { doc ->
                if (doc.exists()) {
                    resultado(
                        Usuario(
                            uid = uid,
                            nombre = doc.getString("nombre") ?: "",
                            apellidos = doc.getString("apellidos") ?: "",
                            correo = doc.getString("correo") ?: "",
                            telefono = doc.getString("telefono") ?: "",
                            rol = Rol.valueOf(doc.getString("rol") ?: Rol.CLIENTE.name)
                        )
                    )
                } else {
                    resultado(null)
                }
            }
            .addOnFailureListener { resultado(null) }
    }

    fun cerrarSesion() {
        auth.signOut()
    }
}
