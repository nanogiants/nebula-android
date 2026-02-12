package de.unisiegen.nebula.ui.components.buttons

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.toColor

@Composable
fun NebIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    colors: IconButtonColors = IconButtonDefaults.iconButtonColors(
        containerColor = AppTheme.colors.iconBackgroundColorNeutral.toColor(),
        contentColor = AppTheme.colors.iconFillColorNeutral.toColor()
    ),
    content: @Composable () -> Unit
) {
    IconButton(
        onClick = onClick,
        modifier = modifier,
        colors = colors,
        content = content
    )
}

@Preview
@Composable
private fun NebIconButtonPreview() {
    AppTheme {
        Surface {
            NebIconButton(
                onClick = { },
                content = {
                    Icon(imageVector = Icons.Outlined.Close, contentDescription = null)
                }
            )
        }
    }
}