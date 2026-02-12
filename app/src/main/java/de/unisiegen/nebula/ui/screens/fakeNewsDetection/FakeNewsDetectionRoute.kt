package de.unisiegen.nebula.ui.screens.fakeNewsDetection

import androidx.compose.runtime.Composable
import androidx.navigation.NavBackStackEntry

@Composable
fun FakeNewsIntroRoute(
    navBackStackEntry: NavBackStackEntry,
    onBack: () -> Unit,
    onLearnMore: () -> Unit
) {
    FakeNewsIntroScreen(
        onBackClick = onBack,
        onLearnMoreClick = onLearnMore
    )
}

@Composable
fun FakeNewsDetectionRoute(
    navBackStackEntry: NavBackStackEntry,
    onBack: () -> Unit
) {
    FakeNewsDetectionScreen(
        onBackClick = onBack
    )
}
