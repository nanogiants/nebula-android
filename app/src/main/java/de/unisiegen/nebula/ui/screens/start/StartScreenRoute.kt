package de.unisiegen.nebula.ui.screens.start

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import de.unisiegen.nebula.ui.components.NebScaffold
import de.unisiegen.nebula.ui.theme.component.LoadingContent
import org.koin.androidx.compose.koinViewModel

@Composable
fun StartScreenRoute(
    viewModel: StartScreenViewModel = koinViewModel(),
    toPendingCheckRequest: (Long) -> Unit,
    toCheckRequestsList: () -> Unit,
    toCheckDetails: (Long) -> Unit,
    toSettings: () -> Unit,
    toNebulaInfo: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    if (uiState is StartScreenUiState.Loading) {
        LoadingContent()
    } else {
        NebScaffold { innerPadding ->
            StartScreen(
                uiState = uiState,
                modifier = Modifier.padding(innerPadding),
                onImageUpload = {
                    viewModel.startCheckPipeline(
                        context,
                        it,
                        onStarted = toPendingCheckRequest,
                    )
                },
                onShowCheckRequestsList = toCheckRequestsList,
                onMenuClick = toSettings,
                onInfoClick = toNebulaInfo,
                onListItemClick = { dbId ->
                    when {
                        viewModel.getCheckState(dbId) -> toCheckDetails(dbId)
                        else -> toPendingCheckRequest(dbId)
                    }
                },
                onFavoriteClick = { checkRequest ->
                    viewModel.toggleFavorite(checkRequest.dbId, !checkRequest.isFavorite)
                },
                onDeleteClick = { dbId ->
                    viewModel.deleteCheckRequest(dbId)
                }
            )
        }
    }
}