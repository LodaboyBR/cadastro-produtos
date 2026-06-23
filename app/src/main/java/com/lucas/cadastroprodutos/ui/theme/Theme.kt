package com.lucas.cadastroprodutos.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val AppColorScheme = lightColorScheme(
    primary = GrayDark,
    onPrimary = White,
    secondary = GrayMedium,
    background = White,
    surface = White,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    outline = GrayBorder
)

@Composable
fun CadastroProdutosTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = AppTypography,
        content = content
    )
}
