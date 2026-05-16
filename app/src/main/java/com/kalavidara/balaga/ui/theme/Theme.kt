package com.kalavidara.balaga.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Traditional Karnataka saffron palette
val Saffron       = Color(0xFFE8871A)
val SaffronDark   = Color(0xFFC46A0A)
val SaffronLight  = Color(0xFFF5A94E)
val TurmericYellow = Color(0xFFF9C74F)
val DeepRed       = Color(0xFFB71C1C)
val BgCream       = Color(0xFFFFF8F0)
val CardBg        = Color(0xFFFFFFFF)
val TextPrimary   = Color(0xFF1A1A1A)
val TextSecondary = Color(0xFF6B6B6B)
val Divider       = Color(0xFFE0D5C8)

private val KalaviadaraColorScheme = lightColorScheme(
    primary          = Saffron,
    onPrimary        = Color.White,
    primaryContainer = SaffronLight,
    secondary        = TurmericYellow,
    onSecondary      = TextPrimary,
    tertiary         = DeepRed,
    background       = BgCream,
    surface          = CardBg,
    onBackground     = TextPrimary,
    onSurface        = TextPrimary,
)

@Composable
fun KalaviadaraTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = KalaviadaraColorScheme,
        typography  = Typography,
        content     = content
    )
}
