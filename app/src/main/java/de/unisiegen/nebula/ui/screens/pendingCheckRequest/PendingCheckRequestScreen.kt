package de.unisiegen.nebula.ui.screens.pendingCheckRequest

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.nanogiants.nebula.shared.SharedRes
import de.nanogiants.nebula.shared.model.CheckRequest
import de.unisiegen.nebula.R
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.components.NebScaffold
import de.unisiegen.nebula.ui.theme.ColorPalette
import de.unisiegen.nebula.ui.theme.NebTypography
import de.unisiegen.nebula.ui.theme.component.BlueGradientBottomCard
import de.unisiegen.nebula.ui.theme.component.NavTopBar
import de.unisiegen.nebula.ui.theme.component.WhiteBorderButton
import de.unisiegen.nebula.utils.DemoModeDataUtil

@Composable
fun PendingCheckRequestScreen(uiState: PendingCheckRequestUiState, onBackClick: () -> Unit = {}) {
    NebScaffold { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            when (uiState) {
                is PendingCheckRequestUiState.Success -> SuccessContent(uiState, onBackClick)
                is PendingCheckRequestUiState.Empty -> LoadingContent()
                is PendingCheckRequestUiState.Error -> ErrorContent()
            }
        }
    }
}

@Composable
private fun SuccessContent(
    uiState: PendingCheckRequestUiState.Success,
    onBackClick: () -> Unit = {}
) {
    NavTopBar(
        modifier = Modifier.padding(20.dp, 8.dp),
        onBackClick = onBackClick,
        title = stringResource(id = R.string.nav_back_button_text),
        subtitle = stringResource(R.string.pending_check_button_back_subtitle),
        color = ColorPalette.Blue800
    )
    Column {
        ProgressContent(uiState.check)
        InfoContent(onBackClick)
    }
}

@Composable
fun ColumnScope.ProgressContent(checkRequest: CheckRequest) {
    Column(
        modifier = Modifier
            .weight(1f)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        val progressPercentage = checkRequest.state.toProgressPercentage()
        var progress by remember { mutableFloatStateOf(0f) }
        val progressAnimation by animateFloatAsState(
            targetValue = progress * 0.01f,
            label = "Progress",
            animationSpec = tween(durationMillis = 1500, easing = FastOutSlowInEasing)
        )

        Surface(
            modifier = Modifier
                .fillMaxWidth(0.6f)
                .aspectRatio(1f),
            shape = RoundedCornerShape(percent = 50),
            shadowElevation = 8.dp,
        ) {
            Box(
                modifier = Modifier.background(ColorPalette.White),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    progress = {
                        progressAnimation
                    },
                    modifier = Modifier.fillMaxSize(),
                    color = ColorPalette.DarkBlue700,
                    strokeWidth = 8.dp,
                    trackColor = ColorPalette.Grey200,
                )
                LaunchedEffect(progressPercentage) { progress = progressPercentage }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = stringResource(R.string.pending_check_progress_title_part_1),
                        style = NebTypography.bodyLarge,
                        textAlign = TextAlign.Center,
                        color = ColorPalette.Blue800,
                    )
                    Image(
                        painter = painterResource(id = SharedRes.images.logo_nebula.drawableResId),
                        contentDescription = null
                    )
                    Text(
                        modifier = Modifier.fillMaxWidth(0.8f),
                        text = stringResource(R.string.pending_check_progress_title_part_2),
                        style = NebTypography.bodyLarge,
                        textAlign = TextAlign.Center,
                        color = ColorPalette.Blue800,
                    )
                }
            }
        }
        Text(
            text = stringResource(R.string.pending_check_progress_info_text, progressPercentage.toInt()),
            style = NebTypography.bodyLargeBold,
            color = ColorPalette.DarkText,
        )
    }
}

@Composable
fun InfoContent(onBackClick: () -> Unit) {
    BlueGradientBottomCard {
        Text(
            text = stringResource(R.string.pending_check_info_box_title),
            style = NebTypography.titleLargeBold,
            color = ColorPalette.White,
        )
        Text(
            text = stringResource(R.string.pending_check_info_box_text),
            style = NebTypography.bodyMedium,
            color = ColorPalette.White,
        )
        WhiteBorderButton(
            text = stringResource(R.string.pending_check_info_box_button_close),
            leadingIcon = Icons.Default.Close,
            onClick = onBackClick
        )
    }
}

@Composable
private fun LoadingContent() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            modifier = Modifier
                .fillMaxSize(0.5f),
            strokeWidth = 8.dp,
            color = ColorPalette.Blue800,
            trackColor = ColorPalette.Blue100
        )
    }
}

@Composable
private fun ErrorContent() {
    //TODO: replace with UX error content
    Box {
        Text(text = "Error",)
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun PendingCheckRequestScreenPreview() {
    AppTheme {
        PendingCheckRequestScreen(
            PendingCheckRequestUiState.Success(DemoModeDataUtil.checkRequestItems.first())
        )
    }
}