package de.unisiegen.nebula.ui.screens.checkDetails

import de.nanogiants.nebula.shared.model.CheckRequest
import de.unisiegen.nebula.utils.DemoModeDataUtil

sealed interface CheckDetailsUiState {
    data object Loading : CheckDetailsUiState

    data class Success(
        val checkDetails: CheckRequest, val details: List<DemoModeDataUtil.VeracityEntity>
    ) : CheckDetailsUiState

    data class Error(val message: String) : CheckDetailsUiState
}