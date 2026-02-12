package de.unisiegen.nebula.ui.settings

sealed interface SettingsUiState {
    data object Loading : SettingsUiState
    data class Success(val prompt: String, val isDemo: Boolean) : SettingsUiState
}