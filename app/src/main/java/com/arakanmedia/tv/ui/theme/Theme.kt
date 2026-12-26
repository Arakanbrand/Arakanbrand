package com.arakanmedia.tv.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val MidnightBg = Color(0xFF090E1A)
val SurfaceCard = Color(0xFF131C2E)
val SurfaceCardFocused = Color(0xFF1C2942)
val ArakanAmber = Color(0xFFF5A623)
val ArakanTeal = Color(0xFF26C6DA)
val TextPrimary = Color(0xFFF4F7FB)
val TextSecondary = Color(0xFF9EB0CA)

private val ArakanDarkColors = darkColorScheme(
    primary = ArakanAmber,
    secondary = ArakanTeal,
    background = MidnightBg,
    surface = SurfaceCard,
    onPrimary = Color(0xFF0A0F1A),
    onSecondary = Color(0xFF0A0F1A),
    onBackground = TextPrimary,
    onSurface = TextPrimary
)

@Composable
fun ArakanMediaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ArakanDarkColors,
        content = content
    )
}
