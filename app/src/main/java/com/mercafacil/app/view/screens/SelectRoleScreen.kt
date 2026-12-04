package com.mercafacil.app.view.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.mercafacil.app.R
import com.mercafacil.app.ui.theme.Negro
import com.mercafacil.app.ui.theme.Rojo

// VIEW: el usuario elige si se registra como vendedor o como cliente
@Composable
fun SelectRoleScreen(
    onGoToRegisterSeller: () -> Unit,
    onGoToRegisterCustomer: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "¿CÓMO QUIERES USAR LA APP?",
            style = MaterialTheme.typography.titleLarge,
            color = Negro
        )
        Spacer(modifier = Modifier.height(20.dp))
        TarjetaRol(R.drawable.mf_vendedor, "REGISTRARME COMO VENDEDOR", Rojo, onGoToRegisterSeller)
        Spacer(modifier = Modifier.height(16.dp))
        TarjetaRol(R.drawable.mf_cliente, "REGISTRARME COMO CLIENTE", Negro, onGoToRegisterCustomer)
    }
}

// Tarjeta cuadrada con ícono propio sobre fondo de color
@Composable
private fun TarjetaRol(
    @DrawableRes icono: Int,
    texto: String,
    colorFondo: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(3.dp, Negro)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.background(colorFondo).padding(16.dp)
            ) {
                Icon(
                    painter = painterResource(id = icono),
                    contentDescription = texto,
                    tint = Color.White,
                    modifier = Modifier.size(80.dp)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = texto, style = MaterialTheme.typography.labelLarge, color = Negro)
        }
    }
}
