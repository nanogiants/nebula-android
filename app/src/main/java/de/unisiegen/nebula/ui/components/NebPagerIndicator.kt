package de.unisiegen.nebula.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.toColor

@Composable
fun NebPagerIndicator(
    modifier: Modifier = Modifier,
    pager: PagerState,
    startIndex: Int = 0
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        val indicatorCount = pager.pageCount - startIndex

        repeat(indicatorCount) { iteration ->
            val actualIndex = iteration + startIndex
            val color = if (actualIndex == pager.currentPage) {
                AppTheme.colors.progressbarIndicatorColorActive.toColor()
            } else {
                AppTheme.colors.progressbarTrackColorActive.toColor()
            }

            val width = if (actualIndex == pager.currentPage) 16.dp else  8.dp

            Box(
                modifier = Modifier
                    .size(width = width, height = 8.dp)
                    .background(color, RoundedCornerShape(percent = 50))
            )
        }
    }
}

@Preview
@Composable
fun PageIndicatorPreview() {
    val pagerState = rememberPagerState {
        4
    }

    AppTheme {
        Surface(
            color = AppTheme.colors.surfaceBackgroundColorPrimary.toColor()
        ) {
            NebPagerIndicator(
                pager = pagerState
            )
        }
    }
}