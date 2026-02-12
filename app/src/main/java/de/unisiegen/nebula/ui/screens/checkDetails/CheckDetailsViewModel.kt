package de.unisiegen.nebula.ui.screens.checkDetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.unisiegen.nebula.controller.PreferenceController
import de.unisiegen.nebula.utils.CheckRepoController
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CheckDetailsViewModel(
    private val checkRepository: CheckRepoController
) : ViewModel() {
    private val _uiState = MutableStateFlow<CheckDetailsUiState>(CheckDetailsUiState.Loading)
    val uiState = _uiState.asStateFlow()

    fun getCheckDetails(checkRequestId: Long) {
        viewModelScope.launch {
            combine(
                checkRepository.getCheckById(checkRequestId),
                checkRepository.getCheckDetails(checkRequestId)
            ) { checkRequest, details ->
                checkRequest to details
            }.collect { (checkRequest, details) ->
                _uiState.update { CheckDetailsUiState.Success(checkRequest, details) }
            }
        }
    }
}