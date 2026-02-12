package de.unisiegen.nebula.ui.screens.veracityDetails

import de.nanogiants.nebula.shared.model.CheckRequest
import de.unisiegen.nebula.utils.DemoModeDataUtil

sealed interface VeracityDetailsUiState {
    data object Loading : VeracityDetailsUiState
    data class Success(
        val checkRequest: CheckRequest,
        val details: List<DemoModeDataUtil.VeracityEntity>,
        val position: Int
    ) : VeracityDetailsUiState

    data class Error(val message: String) : VeracityDetailsUiState
}