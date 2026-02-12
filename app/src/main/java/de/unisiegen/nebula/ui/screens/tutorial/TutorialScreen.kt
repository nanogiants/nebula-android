package de.unisiegen.nebula.ui.screens.tutorial

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.nanogiants.nebula.shared.SharedRes
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.ColorPalette
import de.unisiegen.nebula.ui.theme.NebDimens
import de.unisiegen.nebula.ui.theme.NebTypography
import de.unisiegen.nebula.ui.util.stringResource

@Composable
fun TutorialScreen(
    onBackToHome: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ColorPalette.GreyBackground)
            .verticalScroll(rememberScrollState())
            .padding(top = 56.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        // Main content
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            // Title
            Text(
                text = stringResource(SharedRes.strings.tutorial_title),
                style = NebTypography.titleLargeBold,
                color = ColorPalette.DarkText,
                modifier = Modifier.fillMaxWidth()
            )
            
            // Subtitle and methods
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = stringResource(SharedRes.strings.tutorial_subtitle),
                    style = NebTypography.bodyLargeBold,
                    color = ColorPalette.DarkText,
                    modifier = Modifier.fillMaxWidth()
                )
                
                // Methods
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TutorialMethodCard(
                        icon = SharedRes.images.tutorial_icon_tutorial_keyboard_press,
                        title = stringResource(SharedRes.strings.tutorial_button_combination_title),
                        step1 = stringResource(SharedRes.strings.tutorial_button_combination_step1),
                        step2 = stringResource(SharedRes.strings.tutorial_button_combination_step2),
                        step3 = stringResource(SharedRes.strings.tutorial_button_combination_step3),
                        illustration = SharedRes.images.tutorial_illustration_android_makescreenshot
                    )
                    
                    TutorialMethodCard(
                        icon = SharedRes.images.tutorial_icon_tutorial_menu,
                        title = stringResource(SharedRes.strings.tutorial_menu_title),
                        step1 = stringResource(SharedRes.strings.tutorial_menu_step1),
                        step2 = stringResource(SharedRes.strings.tutorial_menu_step2),
                        step3 = stringResource(SharedRes.strings.tutorial_menu_step3),
                        illustration = SharedRes.images.tutorial_illustration_android_makescreenshot2
                    )
                }
            }
        }
        
        // Info banner
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            InfoBanner(
                onGoogleSearchClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/search?q=screenshot+machen+android"))
                    context.startActivity(intent)
                }
            )
        }
        
        // Divider
        HorizontalDivider(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            color = ColorPalette.Grey200,
            thickness = 1.dp
        )
        
        // Where to find section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            Text(
                text = stringResource(SharedRes.strings.tutorial_where_to_find_title),
                style = NebTypography.titleLargeBold,
                color = ColorPalette.DarkText,
                modifier = Modifier.fillMaxWidth()
            )
            
            Text(
                text = stringResource(SharedRes.strings.tutorial_where_to_find_description),
                style = NebTypography.bodyMedium,
                color = ColorPalette.DarkText,
                modifier = Modifier.fillMaxWidth()
            )
        }
        
        // Back to home button
        Button(
            onClick = onBackToHome,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .height(48.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = ColorPalette.DarkBlue700
            )
        ) {
            Text(
                text = stringResource(SharedRes.strings.tutorial_action_back_to_home),
                style = NebTypography.bodyMedium,
                color = Color.White
            )
        }
        
        // Bottom spacing
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun TutorialMethodCard(
    icon: dev.icerock.moko.resources.ImageResource,
    title: String,
    step1: String,
    step2: String,
    step3: String,
    illustration: dev.icerock.moko.resources.ImageResource
) {
    var isExpanded by remember { mutableStateOf(false) }
    val rotationAngle by animateFloatAsState(
        targetValue = if (isExpanded) 180f else 0f,
        label = "chevron rotation"
    )
    
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Header card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(24.dp))
                .clickable { isExpanded = !isExpanded }
                .padding(16.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Icon background
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .background(ColorPalette.Blue700, shape = RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(icon.drawableResId),
                            contentDescription = null,
                            modifier = Modifier.size(36.dp)
                        )
                    }
                    
                    // Title
                    Text(
                        text = title,
                        style = NebTypography.bodyMedium.copy(
                            fontWeight = NebTypography.FontWeights.Bold
                        ),
                        color = ColorPalette.DarkText
                    )
                }
                
                // Chevron
                Icon(
                    imageVector = Icons.Default.KeyboardArrowUp,
                    contentDescription = if (isExpanded) "Collapse" else "Expand",
                    tint = ColorPalette.DarkText,
                    modifier = Modifier
                        .size(24.dp)
                        .rotate(rotationAngle)
                )
            }
        }
        
        // Expandable content
        AnimatedVisibility(
            visible = isExpanded,
            enter = expandVertically(),
            exit = shrinkVertically()
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Step 1
                StepText(number = 1, text = step1)
                
                // Illustration
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(illustration.drawableResId),
                        contentDescription = null,
                        modifier = Modifier
                            .width(280.dp)
                            .height(305.dp)
                    )
                }
                
                // Steps 2 and 3
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(0.dp)
                ) {
                    StepText(number = 2, text = step2)
                    StepText(number = 3, text = step3)
                }
                
                Spacer(modifier = Modifier.height(4.dp))
            }
        }
    }
}

@Composable
private fun StepText(number: Int, text: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "$number.",
            style = NebTypography.bodyMedium,
            color = ColorPalette.DarkText,
            modifier = Modifier.width(25.5.dp)
        )
        Text(
            text = text,
            style = NebTypography.bodyMedium,
            color = ColorPalette.DarkText,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun InfoBanner(onGoogleSearchClick: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        // Info content
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFDAEDF6), RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                .padding(horizontal = 12.dp, vertical = 20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.Top
            ) {
                // Info icon
                Image(
                    painter = painterResource(SharedRes.images.tutorial_icon_chat_info.drawableResId),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
                
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = stringResource(SharedRes.strings.tutorial_info_banner_title),
                        style = NebTypography.bodyMedium.copy(
                            fontWeight = NebTypography.FontWeights.Bold
                        ),
                        color = ColorPalette.DarkBlue700
                    )
                    
                    Text(
                        text = stringResource(SharedRes.strings.tutorial_info_banner_description),
                        style = NebTypography.bodySmall,
                        color = ColorPalette.DarkBlue700
                    )
                }
            }
        }
        
        // Google Search button
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Color(0xFFDAEDF6),
                    RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp)
                )
                .clickable { onGoogleSearchClick() }
                .padding(horizontal = 31.dp, vertical = 15.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(SharedRes.strings.tutorial_info_banner_action),
                style = NebTypography.bodyMedium,
                color = ColorPalette.DarkBlue700,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF6F6F6)
@Composable
private fun TutorialScreenPreview() {
    AppTheme {
        TutorialScreen()
    }
}
