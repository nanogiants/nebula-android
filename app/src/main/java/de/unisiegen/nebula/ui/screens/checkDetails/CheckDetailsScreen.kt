package de.unisiegen.nebula.ui.screens.checkDetails

import android.net.Uri
import android.text.Html
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import de.nanogiants.nebula.shared.model.CheckRequest
import de.nanogiants.nebula.shared.model.CheckResult
import de.nanogiants.nebula.shared.model.CheckState
import de.unisiegen.nebula.R
import de.unisiegen.nebula.extension.extractFirstSentence
import de.unisiegen.nebula.ui.components.NebScaffold
import de.unisiegen.nebula.ui.theme.ColorPalette
import de.unisiegen.nebula.ui.theme.NebDimens
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.NebTypography
import de.unisiegen.nebula.ui.theme.component.DetailsInfoCard
import de.unisiegen.nebula.ui.theme.component.NavTopBar
import de.unisiegen.nebula.utils.DemoModeDataUtil

@Composable
fun CheckDetailsScreen(
    uiState: CheckDetailsUiState,
    onBackClick: () -> Unit,
    onDetailsClick: (Long) -> Unit = {},
    onLearnMoreClick: () -> Unit = {}
) {
    NebScaffold(containerColor = Color.White) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).background(Color.White)) {
            when (uiState) {
                is CheckDetailsUiState.Loading -> LoadingContent()
                is CheckDetailsUiState.Success -> SuccessContent(uiState, onBackClick, onDetailsClick, onLearnMoreClick)
                is CheckDetailsUiState.Error -> ErrorContent()
            }
        }
    }
}

@Composable
private fun LoadingContent() {
    //TODO: add loading view
    Text(text = "Loading")
}

@Composable
private fun SuccessContent(
    uiState: CheckDetailsUiState.Success,
    onBackClick: () -> Unit = {},
    onDetailsClick: (Long) -> Unit = {},
    onLearnMoreClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
    ) {
        // White card with rounded bottom corners
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = ColorPalette.White,
            shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp)
            ) {
                // Back navigation
                NavTopBar(
                    onBackClick = onBackClick,
                    title = "Zurück",
                    subtitle = "zur Übersicht",
                    color = ColorPalette.DarkText
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Card-like content: Image + Badge + Title
                TopCardContent(uiState.checkDetails)
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Description text based on veracity
                DescriptionText(uiState.checkDetails)
                
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Bottom content with details and learn more button
        BottomContent(uiState.details, onDetailsClick, onLearnMoreClick)
    }
}

@Composable
private fun ErrorContent() {
    //TODO: add error view
    Text(text = "Error")
}

@Composable
fun TopCardContent(checkDetails: CheckRequest) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Screenshot thumbnail
        Box(
            modifier = Modifier
                .width(70.dp)
                .height(119.dp)
                .shadow(4.dp, shape = RoundedCornerShape(16.dp))
                .clip(RoundedCornerShape(16.dp))
                .background(ColorPalette.Grey200),
            contentAlignment = Alignment.Center
        ) {
            checkDetails.imageUri?.let { uri ->
                SubcomposeAsyncImage(
                    model = Uri.parse(uri),
                    contentDescription = null,
                    modifier = Modifier.matchParentSize(),
                    contentScale = ContentScale.Crop,
                    error = {
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = null,
                            tint = ColorPalette.Grey500,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                )
            } ?: run {
                Icon(
                    imageVector = Icons.Filled.Info,
                    contentDescription = null,
                    tint = ColorPalette.Grey500,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        // Badge and title
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Veracity badge
            val (badgeText, badgeColor, badgeIcon) = getVeracityBadgeInfo(checkDetails)
            Surface(
                color = badgeColor,
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = badgeIcon,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = ColorPalette.GreyBackground
                    )
                    Text(
                        text = badgeText,
                        style = NebTypography.bodySmall.copy(
                            fontSize = 14.sp,
                            lineHeight = 21.sp
                        ),
                        color = ColorPalette.GreyBackground
                    )
                }
            }

            // Title (first sentence)
            Text(
                text = checkDetails.cleanedText?.extractFirstSentence() ?: "",
                style = NebTypography.bodyLargeBold.copy(
                    fontSize = 20.sp,
                    lineHeight = 30.sp
                ),
                color = ColorPalette.DarkText,
                maxLines = 3
            )
        }
    }
}

@Composable
private fun DescriptionText(checkDetails: CheckRequest) {
    val result = checkDetails.result
    val veracityLabel = result?.veracityLabel?.uppercase() ?: "UNCERTAIN"
    
    val descriptionResId = when (veracityLabel) {
        "RELIABLE" -> R.string.check_details_description_reliable
        "UNCERTAIN" -> R.string.check_details_description_uncertain
        "MIXED" -> R.string.check_details_description_mixed
        else -> R.string.check_details_description_uncertain
    }
    
    val htmlText = stringResource(descriptionResId)
    val annotatedString = buildAnnotatedString {
        // Parse HTML bold tags
        val parts = htmlText.split("<b>", "</b>")
        var isBold = false
        parts.forEach { part ->
            if (part.isNotEmpty()) {
                if (isBold) {
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                        append(part)
                    }
                } else {
                    append(part)
                }
                isBold = !isBold
            }
        }
    }
    
    Text(
        text = annotatedString,
        style = NebTypography.bodyMedium.copy(
            fontSize = 17.sp,
            lineHeight = 25.5.sp
        ),
        color = ColorPalette.DarkText
    )
}

@Composable
private fun AIAssessmentCard(checkDetails: CheckRequest) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = ColorPalette.Blue700,
        shape = RoundedCornerShape(16.dp),
        shadowElevation = 4.dp
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 20.dp)
        ) {
            Text(
                text = stringResource(R.string.check_details_ai_assessment_title),
                style = NebTypography.bodyMedium.copy(
                    fontSize = 17.sp,
                    lineHeight = 25.5.sp,
                    fontWeight = FontWeight.Bold
                ),
                color = ColorPalette.GreyBackground
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = checkDetails.result?.explanation ?: "",
                style = NebTypography.bodyMedium.copy(
                    fontSize = 17.sp,
                    lineHeight = 25.5.sp
                ),
                color = ColorPalette.GreyBackground
            )
        }
    }
}

@Composable
private fun getVeracityBadgeInfo(checkRequest: CheckRequest): Triple<String, Color, ImageVector> {
    val result = checkRequest.result
    
    return if (result == null || checkRequest.state != CheckState.Done) {
        Triple(
            "Einordnung nicht möglich",
            ColorPalette.Blue700,
            Icons.Filled.Info
        )
    } else {
        when (result.veracityLabel.uppercase()) {
            "RELIABLE" -> Triple(
                "In Ordnung",
                ColorPalette.Green500,
                Icons.Filled.CheckCircle
            )
            "UNCERTAIN" -> Triple(
                "Einordnung nicht möglich",
                ColorPalette.Blue700,
                Icons.Filled.Info
            )
            "MIXED" -> Triple(
                "Auffällige Inhalte",
                ColorPalette.Orange500,
                Icons.Filled.Warning
            )
            else -> Triple(
                "Einordnung nicht möglich",
                ColorPalette.Blue700,
                Icons.Filled.Info
            )
        }
    }
}


@Composable
fun BottomContent(
    checkDetails: List<DemoModeDataUtil.VeracityEntity>,
    onDetailsClick: (Long) -> Unit = {},
    onLearnMoreClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = NebDimens.containerPadding)
    ) {
        /*Text(
            modifier = Modifier.padding(bottom = 20.dp),
            text = stringResource(R.string.check_details_content_title),
            style = NebTypography.bodyMedium.copy(
                fontSize = 17.sp,
                lineHeight = 25.5.sp,
                fontWeight = FontWeight.Bold
            ),
            color = ColorPalette.DarkText
        )
        
        checkDetails.forEachIndexed { index, veracity ->
            DetailsInfoCard(
                title = veracity.title,
                description = veracity.text,
                icon = veracity.icon,
                onDetailsClick = { onDetailsClick(index.toLong()) },
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))*/
        
        // Learn more section
        LearnMoreSection(onLearnMoreClick = onLearnMoreClick)
        
        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
private fun LearnMoreSection(onLearnMoreClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(R.string.check_details_learn_more_title),
                style = NebTypography.bodyMedium,
                color = ColorPalette.DarkText
            )
            
            Text(
                text = stringResource(R.string.check_details_learn_more_description),
                style = NebTypography.bodyMedium,
                color = ColorPalette.DarkText
            )
            
            Button(
                onClick = onLearnMoreClick,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ColorPalette.Blue800
                )
            ) {
                Text(
                    text = stringResource(R.string.check_details_learn_more_button),
                    style = NebTypography.bodyMedium,
                    color = Color.White
                )
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun CheckDetailsLoadingScreenPreview() {
    AppTheme {
        CheckDetailsScreen(uiState = CheckDetailsUiState.Loading, onBackClick = {})
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun CheckDetailsSuccessScreenPreview() {
    AppTheme {
        CheckDetailsScreen(
            CheckDetailsUiState.Success(
                DemoModeDataUtil.checkRequestItems.first(),
                DemoModeDataUtil.veracityItems
            ),
            onBackClick = {},
            onDetailsClick = {}
        )
    }
}