package de.unisiegen.nebula.ui.screens.pendingCheckRequest

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import de.nanogiants.nebula.shared.model.CheckState
import de.unisiegen.nebula.navigation.NavActions
import org.koin.androidx.compose.koinViewModel

@Composable
fun PendingCheckRequestRoute(
    actions: NavActions,
    viewModel: PendingCheckRequestViewModel = koinViewModel(),
    checkRequestId: Long = 0L,
    toCheckDetails: (Long) -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(checkRequestId) {
        viewModel.loadCheckRequest(checkRequestId)
    }

    if (uiState is PendingCheckRequestUiState.Success) {
        val state = uiState as PendingCheckRequestUiState.Success
        if (state.check.state == CheckState.Done) {
            LaunchedEffect(Unit) {
                toCheckDetails(checkRequestId)
            }
        }
    }

    PendingCheckRequestScreen(
        uiState = uiState,
        onBackClick = actions.back
    )
}