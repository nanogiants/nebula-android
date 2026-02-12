package de.unisiegen.nebula.ui.screens.veracityDetails

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import de.unisiegen.nebula.navigation.NavActions
import org.koin.androidx.compose.koinViewModel

@Composable
fun VeracityDetailsRoute(
    actions: NavActions,
    viewModel: VeracityDetailsViewModel = koinViewModel(),
    checkId: Long,
    position: Int = 0
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(checkId, position) { viewModel.setPosition(checkId, position) }

    VeracityDetailsScreen(
        uiState = uiState,
        onBackClick = actions.back,
    )
}