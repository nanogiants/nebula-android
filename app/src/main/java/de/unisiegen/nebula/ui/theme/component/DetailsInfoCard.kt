package de.unisiegen.nebula.ui.theme.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AddCircleOutline
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.nanogiants.nebula.shared.SharedRes
import de.unisiegen.nebula.R
import de.unisiegen.nebula.ui.theme.ColorPalette
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.NebTypography

@Composable
fun DetailsInfoCard(
    modifier: Modifier = Modifier,
    painter: Painter? = null,
    icon: ImageVector? = null,
    title: String = "",
    description: String = "",
    onDetailsClick: (() -> Unit)? = null
) {
    ElevatedCard(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (painter != null)
            Image(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.5f),
                painter = painter,
                contentDescription = null
            )

        if (icon != null) Icon(imageVector = icon, contentDescription = null, tint = ColorPalette.Orange500)

        if (title.isNotEmpty()) Text(text = title, style = NebTypography.bodyLargeBold)
        if (description.isNotEmpty()) Text(text = description, style = NebTypography.bodyMedium)
        if (onDetailsClick != null)
            BlueBorderButton(
                text = stringResource(R.string.details_info_card_more_details_button_label),
                leadingIcon = Icons.Outlined.AddCircleOutline,
                onClick = onDetailsClick
            )
    }
}

@Preview
@Composable
private fun DetailsInfoCardPreview() {
    AppTheme {
        DetailsInfoCard(
            icon = Icons.Outlined.Info,
            painter = painterResource(id = SharedRes.images.logo_nebula.drawableResId),
            title = "Aufmerksamkeitserregendes Layout",
            description = "Durch Farben, Großschreibung oder Emojis soll Aufmerksamkeit erreicht werden. Es wirkt unseriös"
        )
    }
}