package de.unisiegen.nebula.ui.screens.checkRequestsList

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import de.unisiegen.nebula.navigation.NavActions
import org.koin.androidx.compose.koinViewModel

@Composable
fun CheckRequestsListRoute(
    actions: NavActions,
    viewModel: CheckRequestsListViewModel = koinViewModel(),
    toPendingCheckRequest: (Long) -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CheckRequestsListScreen(
        uiState,
        onBackClick = actions.back,
        onListItemClick = toPendingCheckRequest,
        onFilterClick = { viewModel.setFiler(it) },
        onItemFavoriteClick = { viewModel.toggleFavorite(it.dbId, !it.isFavorite) },
        onDeleteClick = { viewModel.deleteCheckRequest(it) }
    )
}