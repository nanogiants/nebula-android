package de.unisiegen.nebula.utils

import de.nanogiants.nebula.shared.model.CheckRequest
import kotlinx.coroutines.flow.Flow

interface CheckRepoController {

    suspend fun getChecks(): Flow<List<CheckRequest>>

    suspend fun getCheckById(checkId: Long): Flow<CheckRequest>

    suspend fun getCheckDetails(checkId: Long): Flow<List<DemoModeDataUtil.VeracityEntity>>

    suspend fun setCheckRequestFavoriteStatus(dbId: Long, value: Boolean)

    suspend fun deleteCheckRequest(dbId: Long)

    suspend fun clearAllCheckRequests()
}