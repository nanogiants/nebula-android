package de.unisiegen.nebula.ui.screens.checkRequestsList

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.nanogiants.nebula.shared.model.CheckRequest
import de.unisiegen.nebula.R
import de.unisiegen.nebula.ui.components.NebScaffold
import de.unisiegen.nebula.ui.theme.ColorPalette
import de.unisiegen.nebula.ui.theme.NebDimens
import de.unisiegen.nebula.ui.theme.NebTypography
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.component.ElevatedCard
import de.unisiegen.nebula.ui.theme.component.LoadingContent
import de.unisiegen.nebula.ui.theme.component.NavTopBar
import de.unisiegen.nebula.ui.theme.component.SearchBar
import de.unisiegen.nebula.utils.DemoModeDataUtil

@Composable
fun CheckRequestsListScreen(
    uiState: CheckRequestsUiState,
    onBackClick: () -> Unit = {},
    onListItemClick: (id: Long) -> Unit = {},
    onItemFavoriteClick: (checkRequest: CheckRequest) -> Unit = {},
    onFilterClick: (CheckRequestsUiState.Filter) -> Unit = {},
    onDeleteClick: (id: Long) -> Unit = {}
) {
    NebScaffold { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            NavTopBar(
                modifier = Modifier.padding(20.dp, 8.dp),
                onBackClick = onBackClick,
                title = stringResource(R.string.nav_back_button_text),
                subtitle = stringResource(R.string.back_button_subtitle_to_start_screen)
            )
            when (uiState) {
                is CheckRequestsUiState.Loading -> LoadingContent()

                is CheckRequestsUiState.Success -> {
                    SearchBar()
                    FilterBar(
                        uiState.filter,
                        onFilterClick
                    )
                    if (uiState.checkRequests.isEmpty() && uiState.filter == CheckRequestsUiState.Filter.Favorite) {
                        EmptyFavoritesContent()
                    } else {
                        ListContent(
                            uiState.checkRequests,
                            onListItemClick,
                            onItemFavoriteClick,
                            onDeleteClick
                        )
                    }
                }

                is CheckRequestsUiState.Error -> {
                    //TODO: add error view
                    Text(text = "Error")
                }
            }
        }
    }
}

@Composable
fun EmptyFavoritesContent() {
    ElevatedCard(
        modifier = Modifier
            .padding(NebDimens.containerPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(NebDimens.contentSpacing, Alignment.CenterVertically)
    ) {
        Text(
            text = stringResource(R.string.check_requests_list_no_favorites_title),
            style = NebTypography.bodyLargeBold,
            color = ColorPalette.DarkText
        )
        Icon(
            modifier = Modifier
                .fillMaxWidth(0.5f)
                .aspectRatio(1f),
            painter = painterResource(id = R.drawable.bookmark_off_outline),
            contentDescription = null,
            tint = ColorPalette.Violet600
        )
        Text(
            text = stringResource(R.string.check_requests_list_no_favorites_text),
            style = NebTypography.bodySmallBold,
            color = ColorPalette.Grey500
        )
    }
}

@Composable
private fun ListContent(
    checkRequests: List<CheckRequest>,
    onListItemClick: (id: Long) -> Unit = {},
    onItemFavoriteClick: (checkRequest: CheckRequest) -> Unit = {},
    onDeleteClick: (id: Long) -> Unit = {}
) {
    LazyColumn(
        Modifier
            .fillMaxSize()
            .padding(horizontal = NebDimens.containerPadding)
    ) {
        items(checkRequests) { CheckRequestListItem(it, onListItemClick, onItemFavoriteClick, onDeleteClick) }
    }
}

@Composable
private fun FilterBar(
    filter: CheckRequestsUiState.Filter,
    onFilterClick: (CheckRequestsUiState.Filter) -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(NebDimens.containerPadding)
            .background(ColorPalette.Grey400, shape = RoundedCornerShape(16.dp))
            .padding(6.dp, 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        val buttonDefaultsSelected = ButtonDefaults.buttonColors(
            containerColor = Color.White,
            contentColor = Color.Black
        )
        val buttonDefaultsUnselected = ButtonDefaults.buttonColors(
            containerColor = ColorPalette.Grey400,
            contentColor = Color.Black
        )
        Button(
            modifier = Modifier
                .weight(1f)
                .padding(0.dp, 0.dp),
            shape = RoundedCornerShape(12.dp),
            colors = when (filter) {
                CheckRequestsUiState.Filter.All -> buttonDefaultsSelected
                else -> buttonDefaultsUnselected
            },
            onClick = { onFilterClick(CheckRequestsUiState.Filter.All) }
        ) {
            Text(text = stringResource(R.string.button_filter_all), style = NebTypography.bodyMedium)
        }
        Button(
            modifier = Modifier
                .weight(1f)
                .padding(0.dp, 0.dp),
            shape = RoundedCornerShape(12.dp),
            colors = when (filter) {
                CheckRequestsUiState.Filter.Favorite -> buttonDefaultsSelected
                else -> buttonDefaultsUnselected
            },
            onClick = { onFilterClick(CheckRequestsUiState.Filter.Favorite) }
        ) {
            Text(text = stringResource(R.string.button_filter_favorites), style = NebTypography.bodyMedium)
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun CheckRequestsListScreenPreview() {
    AppTheme {
        CheckRequestsListScreen(
            CheckRequestsUiState.Success(DemoModeDataUtil.checkRequestItems, CheckRequestsUiState.Filter.All)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun CheckRequestsListNoFavsIdlePreview() {
    AppTheme {
        CheckRequestsListScreen(
            CheckRequestsUiState.Success(
                listOf(),
                CheckRequestsUiState.Filter.Favorite
            )
        )
    }
}