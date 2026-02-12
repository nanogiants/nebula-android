package de.unisiegen.nebula.ui.screens.veracityDetails

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import de.nanogiants.nebula.shared.SharedRes
import de.unisiegen.nebula.R
import de.unisiegen.nebula.ui.theme.ColorPalette
import de.unisiegen.nebula.ui.theme.NebDimens
import de.unisiegen.nebula.ui.theme.NebTypography
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.component.BlueGradientTopCard
import de.unisiegen.nebula.ui.theme.component.DetailsInfoCard
import de.unisiegen.nebula.ui.components.NebScaffold
import de.unisiegen.nebula.ui.theme.component.NavTopBar
import de.unisiegen.nebula.ui.theme.component.PagerIndicator
import de.unisiegen.nebula.utils.DemoModeDataUtil
import kotlinx.coroutines.launch

@Composable
fun VeracityDetailsScreen(
    uiState: VeracityDetailsUiState,
    onBackClick: () -> Unit = {}
) {
    NebScaffold { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            when (uiState) {
                is VeracityDetailsUiState.Loading -> LoadingContent()
                is VeracityDetailsUiState.Success -> SuccessContent(uiState, onBackClick)
                is VeracityDetailsUiState.Error -> ErrorContent(uiState.message)
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun SuccessContent(
    uiState: VeracityDetailsUiState.Success,
    onBackClick: () -> Unit = {}
) {
    ConstraintLayout(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
    ) {
        val (blueTopCard, navTop, title, pager, indicators, navBottom) = createRefs()
        val pagerState = rememberPagerState(pageCount = { uiState.details.size })

        LaunchedEffect(Unit) {
            launch {
                pagerState.animateScrollToPage(page = uiState.position)
            }
        }

        BlueGradientTopCard(modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1.1f)
            .constrainAs(blueTopCard) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }) {}

        NavTopBar(
            modifier = Modifier
                .constrainAs(navTop) {
                    top.linkTo(blueTopCard.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
                .padding(horizontal = NebDimens.containerPadding),
            onBackClick = onBackClick,
            title = stringResource(id = R.string.nav_back_button_text),
            subtitle = stringResource(R.string.back_button_subtitle_to_overview),
            color = ColorPalette.White
        )

        Text(
            modifier = Modifier
                .padding(horizontal = NebDimens.containerPadding)
                .constrainAs(title) {
                    top.linkTo(navTop.bottom)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                },
            text = uiState.checkRequest.cleanedText ?: "",
            maxLines = 2,
            style = NebTypography.titleLarge,
            color = ColorPalette.White
        )

        HorizontalPager(
            modifier = Modifier
                .constrainAs(pager) {
                    height = Dimension.fillToConstraints
                    top.linkTo(title.bottom)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    bottom.linkTo(navBottom.top)
                },
            state = pagerState
        ) { page ->
            val data = uiState.details[page]

            DetailsInfoCard(
                modifier = Modifier
                    .padding(NebDimens.containerPadding)
                    .fillMaxWidth(),
                painter = painterResource(id = SharedRes.images.logo_nebula.drawableResId),
                icon = Icons.Outlined.Info,
                title = data.title,
                description = data.text,
                onDetailsClick = null
            )
        }

        PagerIndicator(
            modifier = Modifier
                .constrainAs(indicators) {
                    top.linkTo(pager.bottom)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    bottom.linkTo(parent.bottom)
                },
            pager = pagerState
        )
    }
}

@Composable
private fun LoadingContent() {
    // TODO: create loading content
    Text(text = "Loading", style = NebTypography.bodyMedium)
}

@Composable
private fun ErrorContent(message: String) {
    // TODO: create error content
    Text(text = message, style = NebTypography.bodyMedium)
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun VeracityDetailsScreenPreview() {
    AppTheme {
        VeracityDetailsScreen(
            uiState = VeracityDetailsUiState.Success(
                checkRequest = DemoModeDataUtil.checkRequestItems.first(),
                details = DemoModeDataUtil.veracityItems,
                position = 0
            )
        )
    }
}