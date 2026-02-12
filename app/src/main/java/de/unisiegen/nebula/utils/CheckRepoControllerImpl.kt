package de.unisiegen.nebula.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import de.nanogiants.nebula.shared.database.CheckRepository
import de.nanogiants.nebula.shared.model.CheckRequest
import de.unisiegen.nebula.Constants
import de.unisiegen.nebula.controller.PreferenceController
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class CheckRepoControllerImpl(
    private val preferenceController: PreferenceController,
    private val checkRepository: CheckRepository,
    private val demoModeDataUtil: DemoModeDataUtil
) : CheckRepoController {
    init {
        CoroutineScope(Dispatchers.IO).launch {
            preferenceController.get(Constants.IS_DEMO, false).collect {
                demoModeDataUtil.setDemoMode(it)
            }
        }
    }

    override suspend fun getChecks(): Flow<List<CheckRequest>> {
        return when {
            demoModeDataUtil.isDemo -> flow { emit(DemoModeDataUtil.checkRequestItems) }
            else -> checkRepository.getChecks()
        }
    }

    override suspend fun getCheckById(checkId: Long): Flow<CheckRequest> {
        return when {
            demoModeDataUtil.isDemo -> flow { emit(DemoModeDataUtil.checkRequestItems[checkId.toInt()]) }

            else -> checkRepository.getCheckById(checkId)
        }
    }

    override suspend fun getCheckDetails(checkId: Long): Flow<List<DemoModeDataUtil.VeracityEntity>> {
        return when {
            demoModeDataUtil.isDemo -> flow { emit(DemoModeDataUtil.veracityItems) }
            else -> checkRepository.getCheckById(checkId).map {
                listOf(
                    DemoModeDataUtil.VeracityEntity(
                        it.result?.veracityLabel ?: "",
                        it.result?.explanation ?: "",
                        Icons.Default.Info
                    )
                )
            }
        }
    }

    override suspend fun setCheckRequestFavoriteStatus(dbId: Long, value: Boolean) {
        when {
            demoModeDataUtil.isDemo -> DemoModeDataUtil.checkRequestItems[dbId.toInt()] =
                DemoModeDataUtil.checkRequestItems[dbId.toInt()].copy(isFavorite = value)
            else -> checkRepository.setCheckRequestFavoriteStatus(dbId, value)
        }
    }

    override suspend fun deleteCheckRequest(dbId: Long) {
        when {
            demoModeDataUtil.isDemo -> DemoModeDataUtil.checkRequestItems.removeAt(dbId.toInt())
            else -> checkRepository.deleteCheckRequest(dbId)
        }
    }

    override suspend fun clearAllCheckRequests() {
        when {
            demoModeDataUtil.isDemo -> DemoModeDataUtil.checkRequestItems.clear()
            else -> checkRepository.clearAllCheckRequests()
        }
    }
}