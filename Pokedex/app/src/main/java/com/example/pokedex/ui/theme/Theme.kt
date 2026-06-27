package com.example.pokedex.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = PokeRed,
    onPrimary = Color.White,
    secondary = PokeBlue,
    onSecondary = Color.White,
    tertiary = PokeYellow
)

private val DarkColors = darkColorScheme(
    primary = PokeRed,
    onPrimary = Color.White,
    secondary = PokeBlueLight,
    onSecondary = Color.Black,
    tertiary = PokeYellow
)

/**
 * Glavna tema aplikacije (Material 3). Automatski bira svetlu ili
 * tamnu šemu boja prema sistemskom podešavanju uređaja.
 */
@Composable
fun PokedexTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
