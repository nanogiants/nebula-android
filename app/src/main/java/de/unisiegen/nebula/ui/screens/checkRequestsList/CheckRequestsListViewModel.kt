package de.unisiegen.nebula.ui.screens.checkRequestsList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.nanogiants.nebula.shared.database.CheckRepository
import de.unisiegen.nebula.Constants.IS_DEMO
import de.unisiegen.nebula.controller.PreferenceController
import de.unisiegen.nebula.utils.CheckRepoController
import de.unisiegen.nebula.utils.DemoModeDataUtil
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CheckRequestsListViewModel(
    private val checkRepository: CheckRepoController
) : ViewModel() {
    private val _uiState = MutableStateFlow<CheckRequestsUiState>(CheckRequestsUiState.Loading)
    val uiState = _uiState.asStateFlow()

    private val _filter = MutableStateFlow(CheckRequestsUiState.Filter.All)

    init {
        viewModelScope.launch {
            combine(
                checkRepository.getChecks(),
                _filter
            ) { checkRequests, filter ->
                checkRequests to filter
            }.collect { (checkRequests, filter) ->
                val filteredCheckRequests = when (filter) {
                    CheckRequestsUiState.Filter.All -> checkRequests
                    CheckRequestsUiState.Filter.Favorite -> checkRequests.filter { it.isFavorite }
                }
                _uiState.update {
                    when {
                        checkRequests.isEmpty() -> CheckRequestsUiState.Loading
                        else -> CheckRequestsUiState.Success(filteredCheckRequests.reversed(), _filter.value)
                    }
                }
            }
        }
    }

    fun setFiler(filter: CheckRequestsUiState.Filter) {
        _filter.update { filter }
    }

    fun toggleFavorite(dbId: Long, value: Boolean) {
        viewModelScope.launch {
            checkRepository.setCheckRequestFavoriteStatus(dbId, value)
        }
    }

    fun deleteCheckRequest(dbId: Long) {
        viewModelScope.launch {
            checkRepository.deleteCheckRequest(dbId)
        }
    }
}