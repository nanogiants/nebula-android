package de.unisiegen.nebula.ui.screens.faq

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForwardIos
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.res.CamColor.toColor
import de.nanogiants.nebula.shared.SharedRes
import de.unisiegen.nebula.ui.components.NebScaffold
import de.unisiegen.nebula.ui.components.NebTopAppBar
import de.unisiegen.nebula.ui.components.TextBodyRegular
import de.unisiegen.nebula.ui.components.TextH2Bold
import de.unisiegen.nebula.ui.screens.article.Article
import de.unisiegen.nebula.ui.theme.toColor
import de.unisiegen.nebula.ui.util.stringResource

@Composable
fun FAQScreen(
    onBackClick: () -> Unit,
    onToArticleClick: (Article) -> Unit,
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
                text = stringResource(SharedRes.strings.faq_title),
            )

            Column {
                FAQItem(
                    title = stringResource(SharedRes.strings.faq_fake_news_action_title),
                    onClick = { onToArticleClick(Article.FakeNews) },
                )
                FAQItem(
                    title = stringResource(SharedRes.strings.faq_financing_action_title),
                    onClick = { onToArticleClick(Article.Financing) },
                )
                FAQItem(
                    title = stringResource(SharedRes.strings.faq_app_functionality_action_title),
                    onClick = { onToArticleClick(Article.AppFunctionality) },
                )
                FAQItem(
                    title = stringResource(SharedRes.strings.faq_partner_action_title),
                    onClick = { onToArticleClick(Article.Partners) },
                )
            }
        }
    }
}

@Composable
private fun FAQItem(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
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

        HorizontalDivider(
            thickness = 0.5.dp,
            // TODO: Add correct color here.
            color = SharedRes.colors.logoColorBlue.toColor()
        )
    }
}

@Composable
@Preview
private fun FAQScreenPreview() {
    FAQScreen(
        onBackClick = {},
        onToArticleClick = {}
    )
}

@Composable
@Preview(showBackground = true)
private fun FAQItemPreview() {
    FAQItem(
        title = "Was sind Fehl- und Falschinformationen eigentlich und wer verbreitet sie?",
        onClick = {}
    )
}