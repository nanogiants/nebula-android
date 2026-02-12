package de.unisiegen.nebula.ui.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.Hyphens
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.unit.sp
import de.nanogiants.nebula.shared.SharedRes

object UITheme {
    object Typography {
        private val interFamily = FontFamily(
            Font(SharedRes.fonts.inter_light.fontResourceId, FontWeight.Light),
            Font(SharedRes.fonts.inter_regular.fontResourceId, FontWeight.Normal),
            Font(SharedRes.fonts.inter_medium.fontResourceId, FontWeight.Medium),
            Font(SharedRes.fonts.inter_bold.fontResourceId, FontWeight.Bold)
        )

        private val BaseTextStyle = TextStyle(
            fontFamily = interFamily,
            hyphens = Hyphens.Auto,
            lineBreak = LineBreak.Paragraph,
        )

        val Headline2Bold = BaseTextStyle.copy(
            fontSize = 22.sp,
            lineHeight = 28.6.sp,
            fontWeight = FontWeight(700),
        )

        val BodyRegular = BaseTextStyle.copy(
            fontWeight = FontWeight(400),
            fontSize = 17.sp,
            lineHeight = 25.5.sp,
        )

        val BodyBold = BodyRegular.copy(
            fontWeight = FontWeight(700)
        )

        val CaptionRegular = BaseTextStyle.copy(
            fontWeight = FontWeight(500),
            fontSize = 14.sp,
            lineHeight = 21.sp,
        )
    }
}
