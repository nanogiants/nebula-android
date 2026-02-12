package de.unisiegen.nebula.ui.screens.article

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.unisiegen.nebula.ui.components.NebScaffold
import de.unisiegen.nebula.ui.components.NebTopAppBar
import de.unisiegen.nebula.ui.components.NebUnorderedListText
import de.unisiegen.nebula.ui.components.TextBodyBold
import de.unisiegen.nebula.ui.components.TextH2Bold
import de.unisiegen.nebula.ui.components.article.ArticleImage
import de.unisiegen.nebula.ui.components.article.ArticleInfoBox
import de.unisiegen.nebula.ui.components.article.ArticleItem
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.util.stringResource

@Composable
fun ArticleScreen(
    title: String,
    items: List<ArticleItem>,
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit = {},
) {
    NebScaffold(
        topBar = {
            NebTopAppBar(onBackClick = onBackClick)
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = modifier.padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                TextH2Bold(
                    modifier = Modifier.padding(horizontal = 32.dp),
                    text = title
                )
            }

            items(items) { item ->
                when (item) {
                    is ArticleItem.Header ->
                        TextBodyBold(
                            modifier = Modifier.padding(horizontal = 32.dp),
                            text = stringResource(item.resource.resourceId)
                        )

                    is ArticleItem.Paragraph -> NebUnorderedListText(
                        modifier = Modifier.padding(horizontal = 32.dp),
                        text = stringResource(item.resource.resourceId)
                    )

                    is ArticleItem.Image -> ArticleImage(
                        modifier = Modifier.padding(horizontal = 32.dp),
                        resourceId = item.resourceId,
                        contentDescription = item.contentDescription,
                        headline = item.headline?.let { stringResource(item.headline) }
                    )

                    is ArticleItem.InfoBox -> ArticleInfoBox(
                        title = item.titleResource?.let { stringResource(it.resourceId) },
                        text = stringResource(item.textResource.resourceId),
                        icon = {
                            ArticleImage(item.imageResId, item.contentDescription)
                        }
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Preview
@Composable
private fun ArticleScreenPartnersPreview() {
    val article = Article.Partners

    AppTheme {
        ArticleScreen(
            title = stringResource(article.title),
            items = article.items
        )
    }
}

@Preview
@Composable
private fun ArticleScreenAppFunctionalityPreview() {
    val article = Article.AppFunctionality

    AppTheme {
        ArticleScreen(
            title = stringResource(article.title),
            items = article.items
        )
    }
}