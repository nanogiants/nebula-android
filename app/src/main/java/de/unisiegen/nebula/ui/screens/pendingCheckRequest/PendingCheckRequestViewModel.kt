package de.unisiegen.nebula.ui.screens.pendingCheckRequest

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.nanogiants.nebula.shared.database.CheckRepository
import de.unisiegen.nebula.utils.CheckRepoController
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PendingCheckRequestViewModel(
    private val checkRepository: CheckRepoController
) : ViewModel() {

    private val _uiState = MutableStateFlow<PendingCheckRequestUiState>(
        PendingCheckRequestUiState.Empty
    )
    val uiState = _uiState.asStateFlow()

    fun loadCheckRequest(checkRequestId: Long) {
        viewModelScope.launch {
            checkRepository.getCheckById(checkRequestId).collect { check ->
                _uiState.value = PendingCheckRequestUiState.Success(check)
            }
        }
    }
}