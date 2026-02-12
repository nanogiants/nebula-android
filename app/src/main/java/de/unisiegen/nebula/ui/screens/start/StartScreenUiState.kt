package de.unisiegen.nebula.ui.screens.start

import de.nanogiants.nebula.shared.model.CheckRequest

sealed interface StartScreenUiState {
    data object Loading : StartScreenUiState

    data object Empty : StartScreenUiState

    data class Success(val checksRequests: List<CheckRequest>) : StartScreenUiState

    data class Error(val message: String) : StartScreenUiState
}