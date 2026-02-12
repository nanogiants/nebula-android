package de.unisiegen.nebula.ui.screens.veracityDetails

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.unisiegen.nebula.utils.CheckRepoController
import de.unisiegen.nebula.utils.DemoModeDataUtil
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class VeracityDetailsViewModel(
    private val checkRepository: CheckRepoController,
) : ViewModel() {
    private val _uiState = MutableStateFlow<VeracityDetailsUiState>(VeracityDetailsUiState.Loading)
    val uiState = _uiState.asStateFlow()

    fun setPosition(checkId: Long, position: Int) {
        viewModelScope.launch {
            checkRepository.getCheckById(checkId).collect { check ->
                val dataList = listOf(
                    DemoModeDataUtil.VeracityEntity(
                        check.result?.veracityLabel ?: "",
                        check.result?.explanation ?: "",
                        Icons.Default.Info
                    )
                )

                _uiState.update {
                    VeracityDetailsUiState.Success(check, dataList, position)
                }
            }
        }
    }
}