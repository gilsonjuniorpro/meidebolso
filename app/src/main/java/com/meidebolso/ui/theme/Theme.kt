package com.meidebolso.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = LedgerBlueDark,
    secondary = ReceiptAmberDark,
    tertiary = ReceiptAmberDark,
    background = PaperSurfaceDark,
    surface = PaperSurfaceDark,
)

private val LightColorScheme = lightColorScheme(
    primary = LedgerBlue,
    secondary = ReceiptAmber,
    tertiary = ReceiptAmber,
    background = PaperSurface,
    surface = PaperSurface,
    onBackground = Ink,
    onSurface = Ink,
)

@Composable
fun MeiDeBolsoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}
