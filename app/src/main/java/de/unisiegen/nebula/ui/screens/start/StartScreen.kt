package de.unisiegen.nebula.ui.screens.start

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.nanogiants.nebula.shared.SharedRes
import de.nanogiants.nebula.shared.model.CheckRequest
import de.nanogiants.nebula.shared.model.GeneralAnimation
import de.unisiegen.nebula.R
import de.unisiegen.nebula.ui.components.NebLottieAnimation
import de.unisiegen.nebula.ui.screens.checkRequestsList.CheckRequestListItem
import de.unisiegen.nebula.ui.theme.ColorPalette
import de.unisiegen.nebula.ui.theme.NebDimens
import de.unisiegen.nebula.ui.theme.NebTypography
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.component.BlueBorderButton
import de.unisiegen.nebula.ui.theme.component.BlueGradientTopCard
import de.unisiegen.nebula.ui.theme.component.ElevatedCard
import de.unisiegen.nebula.ui.theme.component.WhiteBorderButton
import de.unisiegen.nebula.ui.screens.tutorial.TutorialBottomSheet
import de.unisiegen.nebula.utils.DemoModeDataUtil
import de.unisiegen.nebula.ui.util.stringResource

@Composable
fun StartScreen(
    uiState: StartScreenUiState,
    modifier: Modifier = Modifier,
    onImageUpload: (Uri) -> Unit = {},
    onShowCheckRequestsList: () -> Unit = {},
    onMenuClick: () -> Unit = {},
    onInfoClick: () -> Unit = {},
    onListItemClick: (id: Long) -> Unit = {},
    onFavoriteClick: (checkRequest: CheckRequest) -> Unit = {},
    onDeleteClick: (id: Long) -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }
    var showTutorial by remember { mutableStateOf(false) }
    val listSize = 2
    
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        TopCard(
            onMenuClick = onMenuClick,
            searchQuery = searchQuery,
            onSearchQueryChanged = { searchQuery = it },
            onInfoClick = onInfoClick
        )
        when (uiState) {
            is StartScreenUiState.Loading -> {}
            is StartScreenUiState.Empty -> EmptyContent(
                onImageUpload = onImageUpload,
                onShowTutorial = { showTutorial = true }
            )
            is StartScreenUiState.Success -> {
                val filteredRequests = if (searchQuery.isBlank()) {
                    uiState.checksRequests
                } else {
                    uiState.checksRequests.filter { checkRequest ->
                        checkRequest.rawText?.contains(searchQuery, ignoreCase = true) == true ||
                        checkRequest.cleanedText?.contains(searchQuery, ignoreCase = true) == true
                    }
                }
                
                SuccessStateContent(
                    filteredRequests,
                    onShowCheckRequestsList = onShowCheckRequestsList,
                    onListItemClick = onListItemClick,
                    onFavoriteClick = onFavoriteClick,
                    onImageUpload = onImageUpload,
                    onDeleteClick = onDeleteClick
                )
            }

            is StartScreenUiState.Error -> ErrorStateContent(uiState.message)
        }
    }
    
    // Tutorial bottom sheet
    if (showTutorial) {
        TutorialBottomSheet(
            onDismiss = { showTutorial = false }
        )
    }
}

@Composable
private fun TopCard(
    onMenuClick: () -> Unit = {},
    searchQuery: String = "",
    onSearchQueryChanged: (String) -> Unit = {},
    onInfoClick: () -> Unit = {}
) {
    BlueGradientTopCard {
        // Settings row aligned to the right
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End
        ) {
            Text(
                text = stringResource(SharedRes.strings.settings_title),
                style = NebTypography.bodyMedium,
                color = ColorPalette.White,
            )
            IconButton(onClick = onMenuClick) {
                Icon(
                    imageVector = Icons.Outlined.Settings,
                    tint = ColorPalette.White,
                    contentDescription = null
                )
            }
        }
        
        // NEBULA logo with clickable info icon
        Row(
            modifier = Modifier.padding(vertical = NebDimens.medium),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(NebDimens.medium)
        ) {
            Image(
                painter = painterResource(SharedRes.images.nebula_logo_with_info.drawableResId),
                contentDescription = "NEBULA Logo"
            )
            
            Image(
                painter = painterResource(SharedRes.images.icon_information.drawableResId),
                contentDescription = "Information",
                modifier = Modifier
                    .size(16.dp)
                    .clickable(onClick = onInfoClick)
            )
        }
        
        // Search bar
        TopCardSearchBar(
            searchQuery = searchQuery,
            onSearchQueryChanged = onSearchQueryChanged
        )
    }
}

@Composable
private fun TopCardSearchBar(
    searchQuery: String = "",
    onSearchQueryChanged: (String) -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(ColorPalette.White, RoundedCornerShape(8.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        BasicTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChanged,
            modifier = Modifier.weight(1f),
            textStyle = NebTypography.bodyMedium.copy(color = ColorPalette.DarkText),
            cursorBrush = SolidColor(ColorPalette.DarkText),
            decorationBox = { innerTextField ->
                if (searchQuery.isEmpty()) {
                    Text(
                        text = stringResource(SharedRes.strings.home_checks_list_view_action_search),
                        style = NebTypography.bodyMedium,
                        color = ColorPalette.Grey500
                    )
                }
                innerTextField()
            }
        )
        Icon(
            imageVector = Icons.Default.Search,
            contentDescription = stringResource(SharedRes.strings.home_checks_list_view_action_search),
            tint = ColorPalette.DarkText,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
private fun ErrorStateContent(errorMessage: String) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(text = errorMessage)
    }
}

@Composable
private fun SuccessStateContent(
    checkRequests: List<CheckRequest>,
    onShowCheckRequestsList: () -> Unit = {},
    onListItemClick: (id: Long) -> Unit = {},
    onFavoriteClick: (checkRequest: CheckRequest) -> Unit = {},
    onImageUpload: (Uri) -> Unit = {},
    onDeleteClick: (id: Long) -> Unit = {}
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = NebDimens.containerPadding),
        verticalArrangement = Arrangement.spacedBy(NebDimens.small)
    ) {
        item {
            Text(
                text = stringResource(SharedRes.strings.home_checks_list_view_title),
                style = NebTypography.titleMediumBold,
                color = ColorPalette.DarkText
            )
        }
        items(checkRequests) {
            CheckRequestListItem(
                it,
                onListItemClick,
                onFavoriteClick,
                onDeleteClick,
            )
        }
        item {
            BlueSelectImageButton(
                onImageUpload,
                stringResource(SharedRes.strings.home_checks_list_view_action_check_screenshot)
            )
        }
    }
}

@Composable
private fun ColumnScope.EmptyContent(
    onImageUpload: (Uri) -> Unit,
    onShowTutorial: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .weight(1f)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = NebDimens.containerPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(NebDimens.xLarge)
    ) {
        // Empty state illustration
        Image(
            painter = painterResource(SharedRes.images.empty_state_illustration.drawableResId),
            contentDescription = null,
            modifier = Modifier.padding(top = NebDimens.xxLarge)
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(NebDimens.contentSpacing)
        ) {
            Text(
                text = stringResource(SharedRes.strings.home_empty_list_placeholder_title),
                style = NebTypography.titleMedium,
                color = ColorPalette.DarkText,
                modifier = Modifier.align(Alignment.CenterHorizontally),
                textAlign = TextAlign.Center
            )
            Text(
                text = stringResource(SharedRes.strings.home_empty_list_placeholder_subtitle),
                style = NebTypography.bodyMedium,
                color = ColorPalette.DarkText,
                textAlign = TextAlign.Center
            )
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(NebDimens.contentSpacing)
        ) {
            BlueBorderButton (
                text = stringResource(SharedRes.strings.home_empty_list_placeholder_action_tutorial),
                modifier = Modifier.fillMaxWidth()
            ) { onShowTutorial() }

            BlueSelectImageButton(
                onImageUpload,
                stringResource(SharedRes.strings.home_empty_list_placeholder_action)
            )
        }
    }
}

@Composable
private fun WhiteSelectImageButton(
    onImageUpload: (Uri) -> Unit,
    text: String = ""
) {
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri -> uri?.let { onImageUpload(it) } }

    WhiteBorderButton(
        text = text,
        leadingIcon = Icons.Default.ArrowUpward,
    ) { launcher.launch(PickVisualMediaRequest()) }
}

@Composable
private fun BlueSelectImageButton(
    onImageUpload: (Uri) -> Unit,
    text: String = ""
) {
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri -> uri?.let { onImageUpload(it) } }

    Button(
        onClick = { launcher.launch(PickVisualMediaRequest()) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = ColorPalette.Blue800
        )
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = null,
            tint = Color.White
        )

        Text(
            text = text,
            style = NebTypography.bodyMedium,
            color = Color.White
        )
    }
}

@Preview(showSystemUi = true, showBackground = true, name = "Empty State")
@Composable
private fun EmptyStartScreenPreview() {
    AppTheme {
        StartScreen(StartScreenUiState.Empty)
    }
}

@Preview(showSystemUi = true, showBackground = true, name = "With Items")
@Composable
private fun StartScreenSmallListPreview() {
    AppTheme {
        StartScreen(uiState = StartScreenUiState.Success(DemoModeDataUtil.checkRequestItems))
    }
}

@Preview(showBackground = true, name = "Empty Content Only", backgroundColor = 0xFFF6F6F6)
@Composable
private fun EmptyContentPreview() {
    AppTheme {
        Column {
            EmptyContent(onImageUpload = {}, onShowTutorial = {})
        }
    }
}

@Preview(showSystemUi = true, showBackground = true, name = "Loading State")
@Composable
private fun LoadingStartScreenPreview() {
    AppTheme {
        StartScreen(StartScreenUiState.Loading)
    }
}