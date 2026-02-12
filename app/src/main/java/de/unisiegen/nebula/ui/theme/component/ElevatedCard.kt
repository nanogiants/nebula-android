package de.unisiegen.nebula.ui.theme.component

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.unisiegen.nebula.ui.theme.ColorPalette
import de.unisiegen.nebula.ui.theme.NebDimens
import de.unisiegen.nebula.ui.theme.AppTheme

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ElevatedCard(
    modifier: Modifier = Modifier,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    verticalArrangement: Arrangement.Vertical = Arrangement.spacedBy(NebDimens.contentSpacing),
    onCardClick: (() -> Unit)? = null,
    onCardLongClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    Card(
        modifier = modifier.padding(bottom = 12.dp, top = 8.dp),
        elevation = CardDefaults.cardElevation(12.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = ColorPalette.White,
            contentColor = ColorPalette.DarkText
        )
    ) {
        val columnModifier = when {
            onCardClick != null || onCardLongClick != null -> Modifier.combinedClickable(
                onClick = { onCardClick?.invoke() },
                onLongClick = { onCardLongClick?.invoke() }
            )
            else -> Modifier
        }
        Column(
            modifier = columnModifier.padding(12.dp),
            verticalArrangement = verticalArrangement,
            horizontalAlignment = horizontalAlignment
        ) {
            content()
        }
    }
}

@Composable
@Preview
private fun ElevatedCardPreview() {
    AppTheme {
        ElevatedCard {
            Text("Hello World")
        }
    }
}