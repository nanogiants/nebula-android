package de.unisiegen.nebula.ui.screens.fakeNewsDetection

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import de.unisiegen.nebula.R
import de.unisiegen.nebula.ui.components.*
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.toColor

/**
 * Main screen for fake news detection with educational content.
 * Follows the Figma design exactly with multiple sections.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FakeNewsDetectionScreen(
    onBackClick: () -> Unit = {}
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
            verticalArrangement = Arrangement.spacedBy(32.dp),
            contentPadding = PaddingValues(bottom = 30.dp)
        ) {
            // Header section
            item {
                HeaderSection()
            }
            
            // Tips carousel section
            item {
                TipsCarouselSection()
            }
            
            // Fact-checking Networks section
            item {
                FactCheckNetworksSection()
            }
            
            // Fact-checking Tools section
            item {
                FactCheckToolsSection()
            }
            
            // WhatsApp Chatbots section
            item {
                WhatsAppChatbotsSection()
            }
            
            // Saferinternet section
            item {
                SaferinternetSection()
            }
            
            // DigitaleSenior:innen section
            item {
                DigitalSeniorsSection()
            }
            
            // Accordion section
            item {
                AccordionSection()
            }
        }
    }
}

/**
 * Header with title and intro text
 */
@Composable
private fun HeaderSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TextH2Bold(
            text = stringResource(R.string.fake_news_detection_title)
        )
        
        TextBodyRegular(
            text = stringResource(R.string.fake_news_detection_intro)
        )
    }
}

/**
 * Carousel with 4 tips for detecting fake news
 */
@Composable
private fun TipsCarouselSection() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Section title
        TextH2Bold(
            text = stringResource(R.string.fake_news_tips_title),
            modifier = Modifier.padding(horizontal = 32.dp)
        )
        
        // Horizontal pager with tips
        val pagerState = rememberPagerState(pageCount = { fakeNewsTips.size })
        
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 32.dp),
            pageSpacing = 8.dp
        ) { page ->
            TipCard(tip = fakeNewsTips[page])
        }
        
        // Pager indicator
        NebPagerIndicator(
            pager = pagerState,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

/**
 * Individual tip card
 */
@Composable
private fun TipCard(tip: FakeNewsTip) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppTheme.colors.surfaceBackgroundColorPrimary.toColor()
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Numbered circle and title
            Row(
                horizontalArrangement = Arrangement.spacedBy(23.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(
                            color = AppTheme.colors.generalFillColorInteractionActive.toColor(),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = tip.number.toString(),
                        style = MaterialTheme.typography.headlineMedium,
                        color = AppTheme.colors.buttonTextColorPrimaryActive.toColor()
                    )
                    

                }
                
                TextH2Bold(
                    text = stringResource(tip.title),
                    modifier = Modifier.weight(1f)
                )
            }
            
            // Description
            TextBodyRegular(
                text = stringResource(tip.description)
            )
        }
    }
}

/**
 * Fact-checking Networks section with horizontal scroll
 */
@Composable
private fun FactCheckNetworksSection() {
    ResourceSection(
        title = stringResource(R.string.section_factcheck_networks),
        resources = factCheckingNetworks,
        icon = "🔍" // Magnifying glass icon
    )
}

/**
 * Fact-checking Tools section with horizontal scroll
 */
@Composable
private fun FactCheckToolsSection() {
    ResourceSection(
        title = stringResource(R.string.section_factcheck_tools),
        resources = factCheckingTools,
        icon = "􁅁" // Tools icon
    )
}

/**
 * WhatsApp Chatbots section
 */
@Composable
private fun WhatsAppChatbotsSection() {
    ResourceSection(
        title = stringResource(R.string.section_whatsapp_chatbots),
        resources = whatsappChatbots,
        icon = "􂄹" // Chat icon
    )
}

/**
 * Saferinternet section
 */
@Composable
private fun SaferinternetSection() {
    ResourceSection(
        title = stringResource(R.string.section_saferinternet),
        resources = saferinternetResources,
        icon = "􀉣" // Link icon
    )
}

/**
 * DigitaleSenior:innen section
 */
@Composable
private fun DigitalSeniorsSection() {
    ResourceSection(
        title = stringResource(R.string.section_digital_seniors),
        resources = digitalSeniorsResources,
        icon = "􀖆" // Person icon
    )
}

/**
 * Generic resource section with horizontal scroll
 */
@Composable
private fun ResourceSection(
    title: String,
    resources: List<FactCheckResource>,
    icon: String
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Section header
        Row(
            modifier = Modifier.padding(horizontal = 32.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon placeholder
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .background(
                        color = AppTheme.colors.surfaceBackgroundColorPrimary.toColor(),
                        shape = RoundedCornerShape(4.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = icon,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            
            TextH2Bold(text = title)
        }
        
        // Horizontal scrolling cards
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .height(IntrinsicSize.Max)
                .padding(start = 32.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            resources.forEach { resource ->
                ResourceCard(resource = resource)
            }
            // Add spacing at the end for better scrolling UX
            Spacer(modifier = Modifier.width(32.dp))
        }
    }
}

/**
 * Individual resource card - matches Figma design
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ResourceCard(resource: FactCheckResource) {
    val context = LocalContext.current
    
    Card(
        modifier = Modifier
            .width(289.dp)
            .fillMaxHeight(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppTheme.colors.surfaceBackgroundColorPrimary.toColor()
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header image - blue rounded rectangle with logo
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        color = androidx.compose.ui.graphics.Color(0xFFEBF8FF)
                    ),
                contentAlignment = Alignment.Center
            ) {
                // Placeholder for logo - you can replace this with actual logo images
                TextH2Bold(
                    text = stringResource(resource.name),
                    color = AppTheme.colors.textFillColorBrand.toColor()
                )
            }
            
            // Language badges - right aligned with wrapping
            if (resource.languages.isNotEmpty()) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(space = 8.dp, alignment = Alignment.End),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    resource.languages.forEach { languageResId ->
                        LanguageBadge(languageResId = languageResId)
                    }
                }
            }
            
            // Title - center aligned
            TextH2Bold(
                text = stringResource(resource.name),
                modifier = Modifier.fillMaxWidth(),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            
            // Description - center aligned
            TextBodyRegular(
                text = stringResource(resource.description),
                modifier = Modifier.fillMaxWidth(),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Link button - center aligned
            if (resource.buttons.isNotEmpty()) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    resource.buttons.forEach { button ->
                        Button(
                            onClick = {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(button.url))
                                context.startActivity(intent)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = androidx.compose.ui.graphics.Color.Transparent
                            )
                        ) {
                            TextCaptionRegular(
                                text = stringResource(button.label),
                                color = AppTheme.colors.textFillColorBrand.toColor(),
                                textDecoration = androidx.compose.ui.text.style.TextDecoration.Underline
                            )
                        }
                    }
                }
            } else if (resource.url != null) {
                Button(
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(resource.url))
                        context.startActivity(intent)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = androidx.compose.ui.graphics.Color.Transparent
                    )
                ) {
                    val buttonText = when {
                        resource.name == R.string.resource_factcheck_name -> stringResource(R.string.resource_factcheck_button)
                        resource.name == R.string.resource_politifact_name -> stringResource(R.string.resource_politifact_button)
                        resource.name == R.string.resource_claimreview_name -> stringResource(R.string.resource_claimreview_button)
                        else -> "Visit Website"
                    }
                    TextCaptionRegular(
                        text = buttonText,
                        color = AppTheme.colors.textFillColorBrand.toColor(),
                        textDecoration = androidx.compose.ui.text.style.TextDecoration.Underline
                    )
                }
            } else if (resource.whatsappNumber != null) {
                Button(
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/${resource.whatsappNumber.replace("+", "").replace(" ", "")}"))
                        context.startActivity(intent)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = androidx.compose.ui.graphics.Color.Transparent
                    )
                ) {
                    TextCaptionRegular(
                        text = stringResource(R.string.resource_correctiv_whatsapp_button),
                        color = AppTheme.colors.textFillColorBrand.toColor(),
                        textDecoration = androidx.compose.ui.text.style.TextDecoration.Underline
                    )
                }
            }
        }
    }
}

/**
 * Language badge component
 */
@Composable
private fun LanguageBadge(@androidx.annotation.StringRes languageResId: Int) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = AppTheme.colors.surfaceBackgroundColorSecondary.toColor()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Flag icon placeholder (simplified)
            Box(
                modifier = Modifier
                    .size(16.dp, 12.dp)
                    .background(
                        color = AppTheme.colors.surfaceBackgroundColorSecondary.toColor(),
                        shape = RoundedCornerShape(2.dp)
                    )
            )
            
            TextBodyRegular(
                text = stringResource(languageResId),
                color = AppTheme.colors.textFillColorPrimary.toColor()
            )
        }
    }
}

/**
 * Accordion section with expandable content
 */
@Composable
private fun AccordionSection() {
    var expandedGames by remember { mutableStateOf(false) }
    var expandedVideos by remember { mutableStateOf(false) }
    
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Section title
        TextH2Bold(
            text = stringResource(R.string.section_more_links)
        )
        
        // Accordion items
        Column(
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Games accordion
            AccordionItem(
                title = stringResource(R.string.accordion_games_title),
                content = stringResource(R.string.accordion_games_content),
                isExpanded = expandedGames,
                onToggle = { expandedGames = !expandedGames }
            )
            
            HorizontalDivider(
                color = AppTheme.colors.accordionSeperatorColor.toColor(),
                thickness = 0.2.dp
            )
            
            // Videos accordion
            AccordionItem(
                title = stringResource(R.string.accordion_videos_title),
                content = "",
                isExpanded = expandedVideos,
                onToggle = { expandedVideos = !expandedVideos }
            )
        }
    }
}

/**
 * Accordion item component
 */
@Composable
private fun AccordionItem(
    title: String,
    content: String,
    isExpanded: Boolean,
    onToggle: () -> Unit
) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .then(
                    if (content.isNotEmpty()) {
                        Modifier.padding(vertical = 8.dp)
                    } else {
                        Modifier
                    }
                ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextBodyRegular(text = title)
            
            IconButton(onClick = onToggle) {
                Text(
                    text = if (isExpanded) "−" else "+",
                    style = MaterialTheme.typography.headlineSmall
                )
            }
        }
        
        if (isExpanded && content.isNotEmpty()) {
            TextCaptionRegular(
                text = content,
                color = AppTheme.colors.textFillColorBrand.toColor(),
                modifier = Modifier.padding(top = 8.dp),
                textDecoration = androidx.compose.ui.text.style.TextDecoration.Underline
            )
        }
    }
}

/**
 * Preview for FakeNewsDetectionScreen
 */
@androidx.compose.ui.tooling.preview.Preview(showSystemUi = true, showBackground = true)
@Composable
private fun FakeNewsDetectionScreenPreview() {
    AppTheme {
        FakeNewsDetectionScreen()
    }
}
