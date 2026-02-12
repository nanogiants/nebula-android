package de.unisiegen.nebula.ui.theme.component

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import de.unisiegen.nebula.ui.theme.ColorPalette
import de.unisiegen.nebula.ui.theme.NebDimens


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PagerIndicator(modifier: Modifier = Modifier, pager: PagerState) {
    Row(
        modifier = modifier.padding(vertical = NebDimens.contentSpacing),
        horizontalArrangement = Arrangement.spacedBy(NebDimens.large)
    ) {
        for (it in 0 until pager.pageCount) {
            IndicatorDot(active = it == pager.currentPage)
        }
    }
}

@Composable
private fun IndicatorDot(
    modifier: Modifier = Modifier,
    active: Boolean = false
) {
    Surface(
        modifier = modifier.size(12.dp),
        color = if (active) ColorPalette.Blue800 else ColorPalette.Grey500,
        shape = RoundedCornerShape(percent = 50)
    ) {}
}