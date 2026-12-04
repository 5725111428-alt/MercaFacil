package com.mercafacil.app.view.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.mercafacil.app.R
import com.mercafacil.app.controller.AuthController
import com.mercafacil.app.controller.TiendaController
import com.mercafacil.app.model.Rol
import com.mercafacil.app.model.Tienda
import com.mercafacil.app.ui.theme.Negro
import com.mercafacil.app.ui.theme.Rojo

// VIEW: pantalla principal.
// - Vendedor: puede registrar su tienda.
// - Cliente: ve la lista de tiendas registradas.
@Composable
fun HomeScreen(
    controller: AuthController,
    tiendaController: TiendaController,
    onRegisterStore: () -> Unit,
    onLogout: () -> Unit
) {
    val usuario = controller.usuarioActual
    val esVendedor = usuario?.rol == Rol.VENDEDOR

    // Pestaña del cliente: false = Inicio, true = Tiendas
    var verTiendas by rememberSaveable { mutableStateOf(false) }

    // El cliente carga las tiendas al entrar
    LaunchedEffect(usuario?.uid) {
        if (!esVendedor) tiendaController.cargarTiendas()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(16.dp)
    ) {
        Text(
            text = "HOLA, ${(usuario?.nombre ?: "").uppercase()}",
            style = MaterialTheme.typography.titleLarge,
            color = Negro
        )
        Text(
            text = if (esVendedor) "CUENTA DE VENDEDOR" else "CUENTA DE CLIENTE",
            style = MaterialTheme.typography.labelLarge,
            color = Rojo
        )
        Spacer(modifier = Modifier.height(16.dp))

        if (esVendedor) {
            Button(
                onClick = onRegisterStore,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Rojo, contentColor = Color.White)
            ) { Text("REGISTRAR MI TIENDA", style = MaterialTheme.typography.labelLarge) }
            Spacer(modifier = Modifier.weight(1f))
        } else if (!verTiendas) {
            Text("BIENVENIDO A MERCAFÁCIL", style = MaterialTheme.typography.titleMedium, color = Negro)
            Text("Abre la pestaña Tiendas para ver los negocios registrados.", color = Negro)
            Spacer(modifier = Modifier.weight(1f))
        } else {
            Text("TIENDAS", style = MaterialTheme.typography.titleMedium, color = Negro)
            Spacer(modifier = Modifier.height(8.dp))
            tiendaController.mensajeError?.let {
                Text(text = it, color = MaterialTheme.colorScheme.error)
            }
            if (tiendaController.cargando) {
                Text("Cargando tiendas...")
            } else if (tiendaController.tiendas.isEmpty() && tiendaController.mensajeError == null) {
                Text("Aún no hay tiendas registradas")
            }
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(tiendaController.tiendas) { tienda -> TarjetaTienda(tienda) }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        OutlinedButton(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth(),
            border = BorderStroke(2.dp, Negro),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Negro)
        ) { Text("CERRAR SESIÓN", style = MaterialTheme.typography.labelLarge) }

        // Barra inferior, solo para el cliente
        if (!esVendedor) {
            NavigationBar {
                NavigationBarItem(
                    selected = !verTiendas,
                    onClick = { verTiendas = false },
                    icon = { Icon(painterResource(R.drawable.mf_cliente), null, Modifier.size(24.dp)) },
                    label = { Text("Inicio") }
                )
                NavigationBarItem(
                    selected = verTiendas,
                    onClick = {
                        verTiendas = true
                        tiendaController.cargarTiendas()
                    },
                    icon = { Icon(painterResource(R.drawable.mf_tienda), null, Modifier.size(24.dp)) },
                    label = { Text("Tiendas") }
                )
            }
        }
    }
}

// Tarjeta de una tienda en la lista del cliente
@Composable
private fun TarjetaTienda(tienda: Tienda) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(2.dp, Negro)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.mf_tienda),
                contentDescription = "Tienda",
                tint = Color.White,
                modifier = Modifier.background(Rojo).padding(8.dp).size(40.dp)
            )
            Column(modifier = Modifier.padding(start = 12.dp)) {
                Text(tienda.nombre.uppercase(), style = MaterialTheme.typography.titleMedium, color = Negro)
                Text(tienda.categoria, style = MaterialTheme.typography.labelLarge, color = Rojo)
                Text(tienda.descripcion, color = Negro)
                Text("${tienda.direccion} · ${tienda.telefono}", color = Negro)
            }
        }
    }
}
