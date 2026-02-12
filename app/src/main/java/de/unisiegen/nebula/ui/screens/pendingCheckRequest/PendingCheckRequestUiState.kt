package de.unisiegen.nebula.ui.screens.pendingCheckRequest

import de.nanogiants.nebula.shared.model.CheckRequest

sealed interface PendingCheckRequestUiState {

    data object Empty : PendingCheckRequestUiState

    data class Success(val check: CheckRequest) : PendingCheckRequestUiState

    data class Error(val message: String) : PendingCheckRequestUiState
}