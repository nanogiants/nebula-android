package de.unisiegen.nebula.ui.screens.checkDetails

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import de.unisiegen.nebula.navigation.NavActions
import org.koin.androidx.compose.koinViewModel

@Composable
fun CheckDetailsRoute(
    viewModel: CheckDetailsViewModel = koinViewModel(),
    onBackPressed: () -> Unit,
    onDetailsClick: (Long) -> Unit,
    onLearnMoreClick: () -> Unit,
    checkRequestId: Long = 0L
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(checkRequestId) { viewModel.getCheckDetails(checkRequestId) }

    CheckDetailsScreen(
        uiState = uiState,
        onBackClick = onBackPressed,
        onDetailsClick = onDetailsClick,
        onLearnMoreClick = onLearnMoreClick
    )
}