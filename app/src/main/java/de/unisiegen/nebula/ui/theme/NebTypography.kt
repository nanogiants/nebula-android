package de.unisiegen.nebula.ui.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import de.nanogiants.nebula.shared.SharedRes
import de.unisiegen.nebula.R

// Set of Material typography styles to start with
object NebTypography {
    private val interFamily = FontFamily(
        Font(SharedRes.fonts.inter_light.fontResourceId, FontWeight.Light),
        Font(SharedRes.fonts.inter_regular.fontResourceId, FontWeight.Normal),
        Font(SharedRes.fonts.inter_medium.fontResourceId, FontWeight.Medium),
        Font(SharedRes.fonts.inter_bold.fontResourceId, FontWeight.Bold)
    )

    object FontWeights {
        val Light = FontWeight(300)
        val Regular = FontWeight(400)
        val Medium = FontWeight(500)
        val Bold = FontWeight(700)
    }

    val titleLarge = TextStyle(
        fontFamily = interFamily,
        fontWeight = FontWeights.Medium,
        fontSize = 28.sp,
        lineHeight = 36.sp,
        letterSpacing = 0.5.sp
    )

    val titleLargeBold = titleLarge.copy(
        fontWeight = FontWeights.Bold
    )

    val titleMedium = TextStyle(
        fontFamily = interFamily,
        fontWeight = FontWeights.Medium,
        fontSize = 22.sp,
        lineHeight = 33.sp
    )

    val titleMediumBold = titleMedium.copy(
        fontWeight = FontWeights.Bold
    )

    val titleSmall = TextStyle(
        fontFamily = interFamily,
        fontWeight = FontWeights.Medium,
        fontSize = 17.sp,
        lineHeight = 27.sp,
        letterSpacing = 0.1.sp
    )
    val bodyLarge = TextStyle(
        fontFamily = interFamily,
        fontWeight = FontWeights.Medium,
        fontSize = 20.sp,
        lineHeight = 30.sp,
    )

    val bodyLargeBold = bodyLarge.copy(
        fontWeight = FontWeights.Bold
    )

    val bodyMedium = TextStyle(
        fontFamily = interFamily,
        fontWeight = FontWeights.Medium,
        fontSize = 17.sp,
        lineHeight = 25.sp,
    )

    val bodySmall = TextStyle(
        fontFamily = interFamily,
        fontWeight = FontWeights.Medium,
        fontSize = 14.sp,
        lineHeight = 21.sp,
    )

    val bodySmallBold: TextStyle = bodySmall.copy(
        fontWeight = FontWeights.Bold
    )
}