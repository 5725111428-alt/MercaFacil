package com.mercafacil.app.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Identidad visual de MercaFácil: negro, rojo y blanco, estilo urbano (streetwear)
val Negro = Color(0xFF0A0A0A)
val Rojo = Color(0xFFE10600)
val Blanco = Color(0xFFFFFFFF)
val GrisClaro = Color(0xFFF2F2F2)

private val Colores = lightColorScheme(
    primary = Negro,
    onPrimary = Blanco,
    secondary = Rojo,
    onSecondary = Blanco,
    tertiary = Rojo,
    background = Blanco,
    onBackground = Negro,
    surface = Blanco,
    onSurface = Negro,
    surfaceVariant = GrisClaro,
    onSurfaceVariant = Negro,
    outline = Negro,
    error = Rojo
)

// Bordes rectos en todos los componentes
private val FormasRectas = Shapes(
    extraSmall = RoundedCornerShape(0.dp),
    small = RoundedCornerShape(0.dp),
    medium = RoundedCornerShape(0.dp),
    large = RoundedCornerShape(0.dp),
    extraLarge = RoundedCornerShape(0.dp)
)

// Letras gruesas y con espacio
private val Tipografia = Typography(
    headlineMedium = TextStyle(fontWeight = FontWeight.Black, fontSize = 30.sp, letterSpacing = 2.sp),
    titleLarge = TextStyle(fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, letterSpacing = 1.sp),
    titleMedium = TextStyle(fontWeight = FontWeight.Bold, fontSize = 16.sp, letterSpacing = 1.sp),
    labelLarge = TextStyle(fontWeight = FontWeight.ExtraBold, fontSize = 14.sp, letterSpacing = 1.5.sp),
    bodyLarge = TextStyle(fontWeight = FontWeight.Medium, fontSize = 16.sp)
)

@Composable
fun MercaFacilTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = Colores,
        shapes = FormasRectas,
        typography = Tipografia,
        content = content
    )
}
