package de.unisiegen.nebula.ui.screens.onboarding

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import de.unisiegen.nebula.extension.scrollBackwards
import de.unisiegen.nebula.extension.scrollForwards
import de.unisiegen.nebula.navigation.NavActions
import de.unisiegen.nebula.ui.screens.article.Article
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel

@Composable
fun OnboardingRoute(
    actions: NavActions,
    onDonePressed: () -> Unit,
    onCloseClick: () -> Unit,
    onToArticleClick: (Article) -> Unit,
    hasSeenSplashScreen: Boolean,
    onHasSeenSplashScreen: (Boolean) -> Unit,
    viewModel: OnboardingViewModel = koinViewModel(),
) {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val pagerState = rememberPagerState { OnboardingPage.entries.size }
    var showSplashScreen by remember { mutableStateOf(!hasSeenSplashScreen) }

    LaunchedEffect(Unit) {
        delay(3_000)
        onHasSeenSplashScreen(true)
        showSplashScreen = false
    }

    Box(modifier = Modifier.fillMaxSize()) {
        BackHandler(true) {
            if (pagerState.currentPage == OnboardingPage.LanguageSelection.ordinal) {
                (context as? Activity)?.finish()
            } else {
                pagerState.scrollBackwards(scope)
            }
        }

        OnboardingScreen(
            pagerState = pagerState,
            onNextClick = { pagerState.scrollForwards(scope) },
            onBackClick = { pagerState.scrollBackwards(scope) },
            onDoneClick = {
                viewModel.finishOnboarding()
                onDonePressed()
            },
            onCloseClick = onCloseClick,
            onToSettingsClick = {
                actions.toSystemLocaleSettings()
            },
            onToArticleClick = onToArticleClick
        )

        AnimatedVisibility(
            visible = showSplashScreen,
            enter = EnterTransition.None,
            exit = fadeOut()
        ) {
            SplashScreen()
        }
    }
}