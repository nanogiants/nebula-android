package de.unisiegen.nebula.ui.settings

import androidx.compose.runtime.Composable
import de.unisiegen.nebula.navigation.NavActions
import de.unisiegen.nebula.ui.screens.article.Article
import org.koin.androidx.compose.koinViewModel

@Composable
fun SettingsRoute(
    actions: NavActions,
    onToArticle: (Article) -> Unit,
    onToFAQ: () -> Unit,
    onToTrustedSources: () -> Unit,
    viewModel: SettingsViewModel = koinViewModel()
) {
    SettingsScreen(
        onBackClick = { actions.back() },
        onToScreenshotTutorial = { onToArticle(Article.ScreenshotTutorial) },
        onToFAQ = onToFAQ,
        onToTrustedSources = onToTrustedSources,
        onToTermsOfUse = { onToArticle(Article.TermsOfUse) },
        onToPrivacyPolicy = { onToArticle(Article.PrivacyPolicy) },
        onToImprint = { onToArticle(Article.Imprint) },
        onClearAllCheckRequests = { viewModel.clearAllCheckRequests() }
    )
}