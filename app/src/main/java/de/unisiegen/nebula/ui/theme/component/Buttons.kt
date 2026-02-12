package de.unisiegen.nebula.ui.theme.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.unisiegen.nebula.ui.theme.ColorPalette
import de.unisiegen.nebula.ui.theme.AppTheme


@Composable
fun BlueBorderButton(
    modifier: Modifier = Modifier,
    text: String = "",
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
    onClick: () -> Unit
) {
    Button(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(50.dp),
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = ColorPalette.DarkBlue700),
        border = BorderStroke(2.dp, ColorPalette.DarkBlue700),
        onClick = onClick
    ) {
        leadingIcon?.let {
            Image(
                modifier = Modifier.padding(end = 8.dp),
                imageVector = it,
                contentDescription = null,
                colorFilter = ColorFilter.tint(ColorPalette.DarkBlue700)
            )
        }
        Text(text = text, fontSize = 17.sp, color = ColorPalette.DarkBlue700)
        trailingIcon?.let {
            Image(
                modifier = Modifier.padding(start = 8.dp),
                imageVector = it,
                contentDescription = null,
                colorFilter = ColorFilter.tint(ColorPalette.DarkBlue700)
            )
        }
    }
}

@Composable
fun WhiteBorderButton(
    modifier: Modifier = Modifier,
    text: String = "",
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
    onClick: () -> Unit
) {
    Button(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(50.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = ColorPalette.White),
        border = BorderStroke(2.dp, ColorPalette.White),
        onClick = onClick
    ) {
        leadingIcon?.let {
            Image(
                modifier = Modifier.padding(end = 8.dp),
                imageVector = it,
                contentDescription = null,
                colorFilter = ColorFilter.tint(ColorPalette.White)
            )
        }
        Text(text = text, fontSize = 17.sp, color = ColorPalette.White)
        trailingIcon?.let {
            Image(
                modifier = Modifier.padding(start = 8.dp),
                imageVector = it,
                contentDescription = null,
                colorFilter = ColorFilter.tint(ColorPalette.White)
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun BlueBorderButtonTrailingIconPreview() {
    AppTheme {
        BlueBorderButton(
            text = "Upload",
            trailingIcon = Icons.Default.Upload,
            onClick = {})
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun BlueBorderButtonLeadingIconPreview() {
    AppTheme {
        BlueBorderButton(
            text = "Upload",
            leadingIcon = Icons.Default.Upload,
            onClick = {})
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF2196F3)
@Composable
private fun WhiteBorderButtonTrailingIconPreview() {
    AppTheme {
        WhiteBorderButton(
            text = "Upload",
            trailingIcon = Icons.Default.Upload,
            onClick = {})
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF2196F3)
@Composable
private fun WhiteBorderButtonLeadingIconPreview() {
    AppTheme {
        WhiteBorderButton(
            text = "Upload",
            leadingIcon = Icons.Default.Upload,
            onClick = {})
    }
}