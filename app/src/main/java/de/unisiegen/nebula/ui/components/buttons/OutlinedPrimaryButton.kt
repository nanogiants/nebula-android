package de.unisiegen.nebula.ui.components.buttons

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonElevation
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.nanogiants.nebula.shared.SharedRes
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.UITheme
import de.unisiegen.nebula.ui.theme.toColor

@Composable
fun OutlinedPrimaryButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(20.dp),
    textStyle: TextStyle = UITheme.Typography.BodyRegular,
    borderStroke: BorderStroke? = BorderStroke(
        2.dp,
        SharedRes.colors.buttonBackgroundColorPrimaryActive.toColor()
    ),
    colors: ButtonColors = ButtonDefaults.outlinedButtonColors(
        contentColor = SharedRes.colors.buttonBackgroundColorPrimaryActive.toColor(),
        disabledContentColor = SharedRes.colors.buttonBackgroundColorPrimaryInactive.toColor()
    ),
    elevation: ButtonElevation? = ButtonDefaults.filledTonalButtonElevation(),
    contentPadding: PaddingValues = PaddingValues(
        horizontal = 16.dp,
        vertical = 12.dp
    ),
    content: @Composable RowScope.() -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.heightIn(min = 48.dp),
        shape = shape,
        colors = colors,
        border = borderStroke,
        elevation = elevation,
        contentPadding = contentPadding,
    ) {
        val mergedStyle = LocalTextStyle.current.merge(textStyle)
        CompositionLocalProvider(LocalTextStyle provides mergedStyle) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                content = content
            )
        }
    }
}

@Preview
@Composable
fun OutlinedPrimaryButtonPreview() {
    AppTheme {
        Surface {
            OutlinedPrimaryButton(
                onClick = {},
            ) {
                Image(
                    imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(LocalContentColor.current)
                )
            }
        }
    }
}