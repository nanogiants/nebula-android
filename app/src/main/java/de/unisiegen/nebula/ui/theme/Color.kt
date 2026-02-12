package de.unisiegen.nebula.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

object ColorPalette {
    val NebulaBlue = Color(0xFF3CB9F5)
    val GreyBackground = Color(0xFFF6F6F6)

    val DarkText = Color(0xFF06101F)

    val DarkBlue700 = Color(0xFF1D4593)

    val Blue100: Color = Color(0xFFB1E3FB)
    val Blue300 = Color(0xFF64B5F6)
    val Blue700 = Color(0xFF1B46C6)
    val Blue800 = Color(0xFF1565C0)

    val Orange500 = Color(0xFFEF6E11)

    val Violet600 = Color(0xFF61478A)

    val Green500 = Color(0xFF4CAF50)
    val Red500 = Color(0xFFF44336)
    
    val Grey500 = Color(0xFFA9ABB1)
    val Grey400 = Color(0xFFBCBDC2)
    val Grey200 = Color(0xFFDDDDE0)

    val White = Color(0xFFFFFFFF)
}

object GradientPalette {
    val BlueGradient = Brush.verticalGradient(
        0f to ColorPalette.DarkBlue700,
        1f to ColorPalette.Blue300,
        startY = 0f,
        endY = Float.POSITIVE_INFINITY
    )
    val BlueGradientReverted = Brush.verticalGradient(
        0f to ColorPalette.Blue300,
        1f to ColorPalette.DarkBlue700,
        startY = 0f,
        endY = Float.POSITIVE_INFINITY
    )
}