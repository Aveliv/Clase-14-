package com.example.superheroes.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = HeroPurple,
    primaryContainer = HeroPurpleContainer,
    surface = HeroSurface,
    background = HeroSurface
)

private val DarkColors = darkColorScheme(
    primary = HeroPurpleContainer,
    surface = HeroDarkSurface,
    background = HeroDarkSurface
)

@Composable
fun SuperheroesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = HeroTypography,
        shapes = HeroShapes,
        content = content
    )
}
