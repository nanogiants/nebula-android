package de.unisiegen.nebula.ui.screens.fakeNewsDetection

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.res.CamColor.toColor
import de.unisiegen.nebula.R
import de.unisiegen.nebula.ui.components.*
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.toColor

/**
 * Introduction/overview screen showing a sample fact-check result
 * with call-to-action to learn more about detecting fake news.
 */
@Composable
fun FakeNewsIntroScreen(
    onBackClick: () -> Unit = {},
    onLearnMoreClick: () -> Unit = {}
) {
    NebScaffold(
        topBar = {
            NebTopAppBar(onBackClick = onBackClick)
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = 30.dp)
        ) {
            // Result Card Section
            item {
                ResultCardSection()
            }
            
            // Critical Findings Section
            item {
                Spacer(modifier = Modifier.height(32.dp))
                CriticalFindingsSection()
            }
            
            // Call to Action Section
            item {
                Spacer(modifier = Modifier.height(48.dp))
                CallToActionSection(onLearnMoreClick = onLearnMoreClick)
            }
            
            // Personal Notes Section
            item {
                Spacer(modifier = Modifier.height(32.dp))
                PersonalNotesSection()
            }
        }
    }
}

/**
 * Shows sample result card with image and summary
 */
@Composable
private fun ResultCardSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 28.dp)
            .padding(top = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Screenshot/Image placeholder
            Box(
                modifier = Modifier
                    .width(70.dp)
                    .height(119.dp)
                    .background(
                        color = AppTheme.colors.surfaceBackgroundColorSecondary.toColor(),
                        shape = RoundedCornerShape(16.dp)
                    )
            ) {
                // Image badge overlay
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(4.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = AppTheme.colors.logoColorBlue.toColor()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Icon placeholder
                        Box(
                            modifier = Modifier.size(14.dp)
                        )
                        TextCaptionRegular(
                            text = stringResource(R.string.fake_news_intro_badge),
                            color = AppTheme.colors.surfaceBackgroundColorPrimary.toColor()
                        )
                    }
                }
            }
            
            // Text content
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                TextH2Bold(
                    text = stringResource(R.string.fake_news_intro_card_title)
                )
            }
        }
        
        // Summary text
        TextBodyRegular(
            text = stringResource(R.string.fake_news_intro_summary)
        )
    }
}

/**
 * Shows list of critical findings in the example
 */
@Composable
private fun CriticalFindingsSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Section title
        TextBodyRegular(
            text = stringResource(R.string.fake_news_intro_findings_title)
        )
        
        // Finding cards
        FindingCard(
            title = stringResource(R.string.fake_news_intro_finding_1)
        )
        
        FindingCard(
            title = stringResource(R.string.fake_news_intro_finding_2)
        )
        
        FindingCard(
            title = stringResource(R.string.fake_news_intro_finding_3)
        )
    }
}

/**
 * Individual finding card
 */
@Composable
private fun FindingCard(title: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppTheme.colors.surfaceBackgroundColorPrimary.toColor()
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon placeholder
            Box(
                modifier = Modifier.size(24.dp)
            )
            
            TextBodyRegular(
                text = title,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

/**
 * Call to action section with button to learn more
 */
@Composable
private fun CallToActionSection(onLearnMoreClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TextBodyRegular(
            text = stringResource(R.string.fake_news_intro_cta_question)
        )
        
        TextBodyRegular(
            text = stringResource(R.string.fake_news_intro_cta_prompt)
        )
        
        // Learn more button
        Button(
            onClick = onLearnMoreClick,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AppTheme.colors.surfaceBackgroundColorPrimary.toColor()
            )
        ) {
            TextBodyRegular(
                text = stringResource(R.string.fake_news_intro_button),
                color = AppTheme.colors.surfaceBackgroundColorPrimary.toColor(),
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }
    }
}

/**
 * Personal notes input section
 */
@Composable
private fun PersonalNotesSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 28.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = AppTheme.colors.surfaceBackgroundColorPrimary.toColor()
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TextBodyBold(
                    text = stringResource(R.string.fake_news_intro_notes_title)
                )
                
                TextBodyRegular(
                    text = stringResource(R.string.fake_news_intro_notes_placeholder),
                    color = AppTheme.colors.textFillColorPrimary.toColor()
                )
            }
        }
    }
}
