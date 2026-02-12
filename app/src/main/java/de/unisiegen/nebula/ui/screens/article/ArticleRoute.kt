package de.unisiegen.nebula.ui.screens.article

import androidx.compose.runtime.Composable
import de.unisiegen.nebula.navigation.Destination
import de.unisiegen.nebula.navigation.NavActions
import de.unisiegen.nebula.ui.util.stringResource

@Composable
fun ArticleRoute(
    destination: Destination.Article,
    actions: NavActions
) {
    val article = destination.article

    ArticleScreen(
        title = stringResource(article.title),
        items = article.items,
        onBackClick = actions.back
    )
}