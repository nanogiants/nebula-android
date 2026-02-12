package de.unisiegen.nebula.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import de.unisiegen.nebula.ui.screens.article.ArticleRoute
import de.unisiegen.nebula.ui.screens.checkDetails.CheckDetailsRoute
import de.unisiegen.nebula.ui.screens.checkRequestsList.CheckRequestsListRoute
import de.unisiegen.nebula.ui.screens.fakeNewsDetection.FakeNewsDetectionRoute
import de.unisiegen.nebula.ui.screens.fakeNewsDetection.FakeNewsIntroRoute
import de.unisiegen.nebula.ui.screens.faq.FAQRoute
import de.unisiegen.nebula.ui.screens.nebulaInfo.NebulaInfoRoute
import de.unisiegen.nebula.ui.screens.onboarding.OnboardingRoute
import de.unisiegen.nebula.ui.screens.pendingCheckRequest.PendingCheckRequestRoute
import de.unisiegen.nebula.ui.screens.start.StartScreenRoute
import de.unisiegen.nebula.ui.screens.veracityDetails.VeracityDetailsRoute
import de.unisiegen.nebula.ui.settings.SettingsRoute


@Composable
fun NavGraph(
    navController: NavHostController,
    actions: NavActions,
    startDestination: Destination,
) {
    var hasSeenSplashScreen by remember { mutableStateOf(false) }

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = Modifier.fillMaxSize()
    ) {
        composable<Destination.Onboarding> {
            OnboardingRoute(
                actions = actions,
                onDonePressed = navController::toHome,
                onCloseClick = navController::toHome,
                onToArticleClick = navController::toArticle,
                hasSeenSplashScreen = hasSeenSplashScreen,
                onHasSeenSplashScreen = { hasSeenSplashScreen = it }
            )
        }

        composable<Destination.Home> {
            StartScreenRoute(
                toPendingCheckRequest = navController::toPendingCheckRequest,
                toCheckRequestsList = navController::toCheckRequestsList,
                toCheckDetails = navController::toCheckDetails,
                toSettings = navController::toSettings,
                toNebulaInfo = navController::toNebulaInfo
            )
        }

        composable<Destination.CheckRequestsList> {
            CheckRequestsListRoute(
                actions = actions,
                toPendingCheckRequest = navController::toPendingCheckRequest
            )
        }

        composable<Destination.PendingCheckRequest> { entry ->
            val destination = entry.toRoute<Destination.PendingCheckRequest>()

            PendingCheckRequestRoute(
                actions = actions,
                checkRequestId = destination.customerId,
                toCheckDetails = { id ->
                    navController.popBackStack()
                    navController.toCheckDetails(id)
                }
            )
        }

        composable<Destination.CheckDetails> { entry ->
            val destination = entry.toRoute<Destination.CheckDetails>()

            CheckDetailsRoute(
                onBackPressed = actions.back,
                onDetailsClick = navController::toCheckDetails,
                onLearnMoreClick = navController::toFakeNewsDetection,
                checkRequestId = destination.checkId
            )
        }

        composable<Destination.Settings> {
            SettingsRoute(
                actions = actions,
                onToArticle = navController::toArticle,
                onToFAQ = navController::toFAQ,
                onToTrustedSources = navController::toFakeNewsIntro
            )
        }

        composable<Destination.VeracityDetails> { entry ->
            val destination = entry.toRoute<Destination.VeracityDetails>()

            VeracityDetailsRoute(
                actions = actions,
                checkId = destination.checkId,
                position = destination.position
            )
        }

        composable<Destination.Article> { entry ->
            val destination = entry.toRoute<Destination.Article>()

            ArticleRoute(
                destination = destination,
                actions = actions
            )
        }

        composable<Destination.FAQ> {
            FAQRoute(
                actions = actions,
                onToArticleClick = navController::toArticle
            )
        }

        composable<Destination.FakeNewsIntro> { entry ->
            FakeNewsIntroRoute(
                navBackStackEntry = entry,
                onBack = actions.back,
                onLearnMore = navController::toFakeNewsDetection
            )
        }

        composable<Destination.FakeNewsDetection> { entry ->
            FakeNewsDetectionRoute(
                navBackStackEntry = entry,
                onBack = actions.back
            )
        }

        composable<Destination.NebulaInfo> {
            NebulaInfoRoute(
                actions = actions
            )
        }
    }
}