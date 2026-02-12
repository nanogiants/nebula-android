package de.unisiegen.nebula.ui.settings

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForwardIos
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.nanogiants.nebula.shared.SharedRes
import de.unisiegen.nebula.R
import de.unisiegen.nebula.ui.components.NebScaffold
import de.unisiegen.nebula.ui.components.NebTopAppBar
import de.unisiegen.nebula.ui.components.TextBodyRegular
import de.unisiegen.nebula.ui.components.TextCaptionRegular
import de.unisiegen.nebula.ui.components.TextH2Bold
import de.unisiegen.nebula.ui.screens.article.Article
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.toColor
import de.unisiegen.nebula.ui.util.stringResource

@Composable
fun SettingsScreen(
    onBackClick: () -> Unit = {},
    onToScreenshotTutorial: () -> Unit = {},
    onToFAQ: () -> Unit = {},
    onToTrustedSources: () -> Unit = {},
    onToTermsOfUse: () -> Unit = {},
    onToPrivacyPolicy: () -> Unit = {},
    onToImprint: () -> Unit = {},
    onClearAllCheckRequests: () -> Unit = {}
) {
    NebScaffold(
        topBar = {
            NebTopAppBar(onBackClick = onBackClick)
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 32.dp),
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            TextH2Bold(
                text = stringResource(SharedRes.strings.settings_title),
            )

            Column {
                SettingsItem(
                    title = stringResource(R.string.settings_screenshot_tutorial),
                    onClick = onToScreenshotTutorial,
                )
                SettingsItem(
                    title = stringResource(R.string.settings_faq),
                    onClick = onToFAQ,
                )
                SettingsItem(
                    title = stringResource(R.string.settings_fake_news_detection),
                    onClick = onToTrustedSources,
                )
                SettingsItem(
                    title = stringResource(R.string.settings_terms_of_use),
                    onClick = onToTermsOfUse,
                )
                SettingsItem(
                    title = stringResource(R.string.settings_privacy_policy),
                    onClick = onToPrivacyPolicy,
                )
                SettingsItem(
                    title = stringResource(R.string.settings_imprint),
                    onClick = onToImprint,
                    showDivider = false
                )
            }

            // Dev Menu Section
            Column {
                TextH2Bold(
                    text = "Developer",
                )
                SettingsItem(
                    title = "Clear All Check Requests",
                    onClick = onClearAllCheckRequests,
                    showDivider = false
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            SettingsFooter()
        }
    }
}

@Composable
private fun SettingsItem(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    showDivider: Boolean = true
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 24.dp)
            .clickable { onClick() },
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            TextBodyRegular(
                modifier = Modifier.weight(1f),
                text = title,
            )

            Icon(
                imageVector = Icons.AutoMirrored.Outlined.ArrowForwardIos,
                contentDescription = null,
                modifier = Modifier.size(16.dp)
            )
        }

        if (showDivider) {
            HorizontalDivider(
                thickness = 0.5.dp,
                color = SharedRes.colors.accordionSeperatorColor.toColor()
            )
        }
    }
}

@Composable
private fun SettingsFooter() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 32.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
    ) {
        TextCaptionRegular(
            text = stringResource(R.string.settings_funded_by),
            textAlign = TextAlign.Center
        )
        
        Image(
            painter = painterResource(id = SharedRes.images.bmftr_logo.drawableResId),
            contentDescription = null,
            modifier = Modifier.height(48.dp)
        )

        TextCaptionRegular(
            text = stringResource(R.string.settings_funded_by_prefix),
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun SettingsScreenPreview() {
    AppTheme {
        SettingsScreen()
    }
}

@Composable
@Preview(showBackground = true)
private fun SettingsItemPreview() {
    SettingsItem(
        title = "FAQ",
        onClick = {}
    )
}