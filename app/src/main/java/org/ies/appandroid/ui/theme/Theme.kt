package org.ies.appandroid.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = VestiDoradoMadera,
    onPrimary = VestiTextoOscuro,
    secondary = VestiMarronMedio,
    background = Color(0xFF1E140E),
    surface = Color(0xFF2B1D14),
    onBackground = VestiCremaFondo,
    onSurface = VestiCremaFondo
)

private val LightColorScheme = lightColorScheme(
    primary = VestiMarronOscuro,          // Botón principal, borde activo y enlaces
    onPrimary = Color.White,              // Texto dentro del botón principal
    secondary = VestiDoradoMadera,        // Detalles secundarios
    onSecondary = Color.White,
    background = VestiCremaFondo,         // Fondo general de las pantallas
    surface = VestiCremaFondo,            // Fondo de cajas de texto y tarjetas
    onBackground = VestiTextoOscuro,      // Color principal del texto
    onSurface = VestiTextoOscuro,         // Texto dentro de los TextField
    outline = VestiDoradoMadera           // Borde de los OutlinedTextField cuando no están pulsados
)

@Composable
fun AppAndroidTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // IMPORTANTE: en false para que respete tus colores
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}