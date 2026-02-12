package de.unisiegen.nebula.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.nanogiants.nebula.shared.settings.SettingsRepository
import de.unisiegen.nebula.Constants
import de.unisiegen.nebula.controller.PreferenceController
import de.unisiegen.nebula.utils.CheckRepoController
import de.unisiegen.nebula.utils.DemoModeDataUtil
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

class SettingsViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository,
    private val preferenceController: PreferenceController,
    private val demoModeDataUtil: DemoModeDataUtil,
    private val checkRepository: CheckRepoController
) : ViewModel() {
    private val _uiState = MutableStateFlow<SettingsUiState>(SettingsUiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                preferenceController.get(Constants.ChatGPT.PROMPT, Constants.ChatGPT.PROMPT_DEFAULT),
                preferenceController.get(Constants.IS_DEMO, false)
            ) { prompt, isDemo ->
                prompt to isDemo
            }.collect { (prompt, isDemo) ->
                _uiState.update { SettingsUiState.Success(prompt = prompt, isDemo = isDemo) }
            }
        }
    }

    fun setPrompt(prompt: String) {
        if (_uiState.value !is SettingsUiState.Success) return

        _uiState.update { (it as SettingsUiState.Success).copy(prompt = prompt) }
    }

    fun resetOnboarding() {
        settingsRepository.setHasSeenOnboarding(false)
    }

    fun resetPrompt() {
        setPrompt(Constants.ChatGPT.PROMPT_DEFAULT)
    }

    fun setDemoMode(isDemo: Boolean) {
        if (_uiState.value !is SettingsUiState.Success) return

        _uiState.update { (it as SettingsUiState.Success).copy(isDemo = isDemo) }
        demoModeDataUtil.setDemoMode(isDemo)
        saveDemoMode((uiState.value as SettingsUiState.Success).isDemo)
    }

    private fun savePrompt() {
        viewModelScope.launch {
            if (uiState.value !is SettingsUiState.Success) return@launch

            preferenceController.set(Constants.ChatGPT.PROMPT, (uiState.value as SettingsUiState.Success).prompt)
        }
    }

    private fun saveDemoMode(isDemo: Boolean) {
        viewModelScope.launch {
            preferenceController.set(Constants.IS_DEMO, isDemo)
        }
    }

    fun saveSettings() {
        if (uiState.value !is SettingsUiState.Success) return

        savePrompt()
    }

    fun clearAllCheckRequests() {
        viewModelScope.launch {
            checkRepository.clearAllCheckRequests()
        }
    }
}