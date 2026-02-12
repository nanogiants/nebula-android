package de.unisiegen.nebula.ui.screens.faq

import androidx.compose.runtime.Composable
import de.unisiegen.nebula.navigation.Destination
import de.unisiegen.nebula.navigation.NavActions
import de.unisiegen.nebula.ui.screens.article.Article

@Composable
fun FAQRoute(
    actions: NavActions,
    onToArticleClick: (Article) -> Unit,
) {
    FAQScreen(
        onBackClick = actions.back,
        onToArticleClick = onToArticleClick,
    )
}