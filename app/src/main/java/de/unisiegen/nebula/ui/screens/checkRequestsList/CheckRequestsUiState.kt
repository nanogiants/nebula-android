package de.unisiegen.nebula.ui.screens.checkRequestsList

import de.nanogiants.nebula.shared.model.CheckRequest

sealed interface CheckRequestsUiState {
    enum class Filter { All, Favorite }

    data object Loading : CheckRequestsUiState

    data class Success(val checkRequests: List<CheckRequest>, val filter: Filter) : CheckRequestsUiState

    data class Error(val message: String) : CheckRequestsUiState
}