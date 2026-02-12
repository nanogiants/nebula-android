package de.unisiegen.nebula.ui.screens.start

import android.content.Context
import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.nanogiants.nebula.shared.model.CheckState
import de.nanogiants.nebula.shared.process.CheckPipeline
import de.nanogiants.nebula.shared.process.TextRecognizer
import de.nanogiants.nebula.shared.settings.SettingsRepository
import de.unisiegen.nebula.Constants.ONBOARDING_COMPLETED
import de.unisiegen.nebula.controller.PreferenceController
import de.unisiegen.nebula.util.copyImageToAppStorage
import de.unisiegen.nebula.utils.CheckRepoController
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class StartScreenViewModel(
    private val checkRepository: CheckRepoController,
    private val checkPipeline: CheckPipeline,
    private val appScope: CoroutineScope
) : ViewModel() {
    private val _uiState = MutableStateFlow<StartScreenUiState>(StartScreenUiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            checkRepository.getChecks().collect { checkRequests ->
                Log.d("StartScreenViewModel", "Loaded ${checkRequests.size} check requests")
                checkRequests.forEachIndexed { index, checkRequest ->
                    Log.d("StartScreenViewModel", "CheckRequest[$index]: dbId=${checkRequest.dbId}, state=${checkRequest.state}, " +
                            "hasResult=${checkRequest.result != null}, " +
                            "veracityLabel=${checkRequest.result?.veracityLabel}, " +
                            "veracityScore=${checkRequest.result?.veracityScore}, " +
                            "cleanedText=${checkRequest.cleanedText?.take(50)}, " +
                            "imageUri=${checkRequest.imageUri}")
                }
                _uiState.update {
                    when {
                        checkRequests.isEmpty() -> StartScreenUiState.Empty
                        else -> StartScreenUiState.Success(checkRequests.reversed())
                    }
                }
            }
        }
    }

    fun startCheckPipeline(context: Context, uri: Uri, onStarted: (Long) -> Unit) {
        // launching in appScope will ensure that the pipeline will continue even if this viewmodel is destroyed
        appScope.launch {
            // Copy image to permanent storage first
            val permanentUri = copyImageToAppStorage(context, uri)
            
            val textRecognizer = TextRecognizer(context, uri)
            checkPipeline.startNewCheck(textRecognizer, permanentUri?.toString())
                .catch {
                    // Only log error here, UI will be notified by change of CheckRequest.state
                    Log.e("CheckPipeline", "Error: $it")
                }
                .collect {
                    onStarted(it)
                }
        }
    }

    fun getCheckState(dbId: Long): Boolean {
        return if (uiState.value is StartScreenUiState.Success) {
            (uiState.value as StartScreenUiState.Success)
                .checksRequests
                .first { it.dbId == dbId }
                .state == CheckState.Done
        } else {
            false
        }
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