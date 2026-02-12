package de.unisiegen.nebula.ui.screens.onboarding

import androidx.lifecycle.ViewModel
import de.nanogiants.nebula.shared.settings.SettingsRepository

class OnboardingViewModel(
    private val settingsRepository: SettingsRepository,
) : ViewModel() {

    fun finishOnboarding() {
        settingsRepository.setHasSeenOnboarding(true)
    }
}