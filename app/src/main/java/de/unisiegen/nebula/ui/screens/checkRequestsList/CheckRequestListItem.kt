package de.unisiegen.nebula.ui.screens.checkRequestsList

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.IosShare
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.compose.SubcomposeAsyncImage
import de.nanogiants.nebula.shared.SharedRes
import de.nanogiants.nebula.shared.model.CheckRequest
import de.nanogiants.nebula.shared.model.CheckResult
import de.nanogiants.nebula.shared.model.CheckState
import de.unisiegen.nebula.extension.extractFirstSentence
import de.unisiegen.nebula.extension.toDate
import de.unisiegen.nebula.ui.theme.ColorPalette
import de.unisiegen.nebula.ui.theme.NebTypography
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.component.ElevatedCard
import de.unisiegen.nebula.ui.util.stringResource


@Composable
fun CheckRequestListItem(
    checkRequest: CheckRequest,
    onListItemClick: (id: Long) -> Unit = {},
    onFavoriteClick: (checkRequest: CheckRequest) -> Unit = {},
    onDeleteClick: (id: Long) -> Unit = {},
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        onCardClick = { onListItemClick(checkRequest.dbId) },
        onCardLongClick = { onDeleteClick(checkRequest.dbId) }
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Screenshot thumbnail
                Box(
                    modifier = Modifier
                        .width(80.dp)
                        .height(136.dp)
                        .shadow(4.dp, shape = RoundedCornerShape(16.dp))
                        .clip(RoundedCornerShape(16.dp))
                        .background(ColorPalette.Grey200),
                    contentAlignment = Alignment.Center
                ) {
                    checkRequest.imageUri?.let { uri ->
                        SubcomposeAsyncImage(
                            model = Uri.parse(uri),
                            contentDescription = null,
                            modifier = Modifier.matchParentSize(),
                            contentScale = ContentScale.Crop,
                            error = {
                                // Show placeholder icon if image fails to load
                                Icon(
                                    imageVector = Icons.Filled.Info,
                                    contentDescription = null,
                                    tint = ColorPalette.Grey500,
                                    modifier = Modifier.size(32.dp)
                                )
                            }
                        )
                    } ?: run {
                        // Show placeholder icon if no image URI
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = null,
                            tint = ColorPalette.Grey500,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                // Content column
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .height(136.dp),
                ) {
                    // Top section: Badge and title
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Veracity badge
                        val (badgeText, badgeColor, badgeIcon) = getVeracityBadgeInfo(checkRequest)
                        Surface(
                            color = badgeColor,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = badgeIcon,
                                    contentDescription = null,
                                    modifier = Modifier.size(15.dp),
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
                            text = checkRequest.cleanedText.extractFirstSentence(),
                            style = NebTypography.bodySmallBold.copy(
                                fontSize = 17.sp,
                                lineHeight = 25.5.sp
                            ),
                            color = ColorPalette.DarkText,
                            maxLines = 3
                        )
                    }

                    // Spacer to push timestamp to bottom
                    Spacer(modifier = Modifier.weight(1f))

                    // Timestamp at bottom
                    checkRequest.result?.checkTimestamp?.toDate?.let { date ->
                        Text(
                            text = stringResource(SharedRes.strings.veracity_checked_on).replace("%1\$s", date),
                            style = NebTypography.bodySmall.copy(
                                fontSize = 14.sp,
                                lineHeight = 21.sp
                            ),
                            color = ColorPalette.DarkText
                        )
                    }
                }
            }

            // Share button in top-right corner
            Surface(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .size(48.dp),
                color = ColorPalette.White,
                shape = RoundedCornerShape(topStart = 24.dp, bottomEnd = 24.dp)
            ) {
                IconButton(
                    onClick = { /* TODO: Share functionality */ },
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.BottomEnd
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.IosShare,
                            contentDescription = "Share",
                            tint = ColorPalette.DarkText,
                            modifier = Modifier
                                .size(24.dp)
                                .padding(bottom = 4.dp, end = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun getVeracityBadgeInfo(checkRequest: CheckRequest): Triple<String, Color, ImageVector> {
    val result = checkRequest.result
    
    return if (result == null || checkRequest.state != CheckState.Done) {
        Triple(
            stringResource(SharedRes.strings.veracity_label_uncertain),
            ColorPalette.Blue700,
            Icons.Filled.Info
        )
    } else {
        // Use the actual veracity label from the API response
        when (result.veracityLabel.uppercase()) {
            "RELIABLE" -> Triple(
                stringResource(SharedRes.strings.veracity_label_ok),
                ColorPalette.Green500,
                Icons.Filled.CheckCircle
            )
            "UNCERTAIN" -> Triple(
                stringResource(SharedRes.strings.veracity_label_uncertain),
                ColorPalette.Blue700,
                Icons.Filled.Info
            )
            "MIXED" -> Triple(
                stringResource(SharedRes.strings.veracity_label_suspicious),
                ColorPalette.Orange500,
                Icons.Filled.Warning
            )
            // Fallback to score-based logic for any other labels
            else -> when {
                result.veracityScore >= 0.7 -> Triple(
                    stringResource(SharedRes.strings.veracity_label_ok),
                    ColorPalette.Green500,
                    Icons.Filled.CheckCircle
                )
                result.veracityScore >= 0.3 -> Triple(
                    stringResource(SharedRes.strings.veracity_label_uncertain),
                    ColorPalette.Blue700,
                    Icons.Filled.Info
                )
                else -> Triple(
                    stringResource(SharedRes.strings.veracity_label_suspicious),
                    ColorPalette.Orange500,
                    Icons.Filled.Warning
                )
            }
        }
    }
}

@Preview
@Composable
private fun CheckRequestListItemFavoritePreview() {
    AppTheme {
        CheckRequestListItem(
            checkRequest = CheckRequest(
                dbId = 1,
                requestId = "123",
                rawText = "Some raw text",
                cleanedText = "Kartoffel-Wirsing-Suppe ist ein traditionelles deutsches Gericht. Es wird oft im Winter gegessen.",
                state = CheckState.Done,
                isFavorite = true,
                result = CheckResult(
                    dbId = 1,
                    requestDbId = 1,
                    veracityLabel = "Uncertain",
                    veracityScore = 0.5,
                    explanation = "Some explanation",
                    checkTimestamp = "2025-11-13T16:54:54.645926Z"
                ),
                imageUri = null
            )
        )
    }
}