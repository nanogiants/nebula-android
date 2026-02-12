package de.unisiegen.nebula.extension

import androidx.compose.foundation.pager.PagerState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

fun PagerState.scrollForwards(coroutineScope: CoroutineScope) {
    coroutineScope.launch {
        if (currentPage < pageCount - 1) {
            animateScrollToPage(currentPage + 1)
        }
    }
}

fun PagerState.scrollBackwards(coroutineScope: CoroutineScope) {
    coroutineScope.launch {
        if (currentPage > 0) {
            animateScrollToPage(currentPage - 1)
        }
    }
}