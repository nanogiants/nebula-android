package de.unisiegen.nebula.ui.theme.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.ArrowBackIosNew
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.unisiegen.nebula.R
import de.unisiegen.nebula.ui.theme.ColorPalette
import de.unisiegen.nebula.ui.theme.NebDimens
import de.unisiegen.nebula.ui.theme.NebTypography
import de.unisiegen.nebula.ui.theme.AppTheme

@Composable
fun NavTopBar(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit,
    title: String,
    subtitle: String,
    color: Color = Color.Black
) {
    Row(modifier = modifier
        .fillMaxWidth()
        .offset(x = (-16).dp)) {
        TextButton(
            onClick = onBackClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = color
            )
        ) {
            Icon(
                imageVector = Icons.Outlined.ArrowBackIosNew,
                contentDescription = null
            )
            Spacer(modifier = Modifier.size(NebDimens.contentSpacing))
            Column {
                Text(text = title, style = NebTypography.bodySmallBold)
                Text(text = subtitle, style = NebTypography.bodySmall)
            }
        }
    }
}


@Composable
fun SearchBar(
    modifier: Modifier = Modifier,
    onSearchClick: () -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = NebDimens.containerPadding),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(R.string.search_bar_title),
            style = NebTypography.titleMediumBold
        )
        Row(
            Modifier
                .clip(RoundedCornerShape(12.dp))
                .clickable { onSearchClick() }
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(NebDimens.contentSpacing)
        ) {
            Text(
                text = stringResource(R.string.button_search_text),
                style = NebTypography.bodyLarge,
                textDecoration = TextDecoration.Underline
            )
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun NavTopBarPreview() {
    AppTheme {
        NavTopBar(
            onBackClick = {},
            title = stringResource(id = R.string.nav_back_button_text),
            subtitle = stringResource(id = R.string.back_button_subtitle_to_start_screen),
            color = ColorPalette.DarkText
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SearchBarPreview() {
    AppTheme {
        SearchBar()
    }
}