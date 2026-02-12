package de.unisiegen.nebula.ui.screens.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.nanogiants.nebula.shared.SharedRes
import de.nanogiants.nebula.shared.model.OnboardingAnimation
import de.unisiegen.nebula.ui.components.NebClickableText
import de.unisiegen.nebula.ui.components.NebPagerIndicator
import de.unisiegen.nebula.ui.components.NebScaffold
import de.unisiegen.nebula.ui.components.TextBodyRegular
import de.unisiegen.nebula.ui.components.TextH2Bold
import de.unisiegen.nebula.ui.components.buttons.OutlinedPrimaryButton
import de.unisiegen.nebula.ui.components.buttons.PrimaryButton
import de.unisiegen.nebula.ui.screens.article.Article
import de.unisiegen.nebula.ui.screens.onboarding.pages.OnboardingPage
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.toColor
import de.unisiegen.nebula.ui.util.stringResource

@Composable
fun OnboardingScreen(
    pagerState: PagerState,
    onNextClick: () -> Unit,
    onBackClick: () -> Unit,
    onDoneClick: () -> Unit,
    onCloseClick: () -> Unit,
    onToSettingsClick: () -> Unit,
    onToArticleClick: (Article) -> Unit
) {
    NebScaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            HorizontalPager(pagerState) { index ->

                when (index) {
                    OnboardingPage.LanguageSelection.ordinal -> LanguageSelectionContent(
                        onNextClick = onNextClick,
                        onCloseClick = onDoneClick,
                        onToAppSettingsClick = onToSettingsClick,
                        innerPadding = innerPadding
                    )

                    OnboardingPage.Step1.ordinal -> Step1Content(
                        pagerState = pagerState,
                        onCloseClick = onCloseClick,
                        onBackClick = onBackClick,
                        onNextClick = onNextClick,
                        innerPadding = innerPadding
                    )

                    OnboardingPage.Step2.ordinal -> Step2Content(
                        pagerState = pagerState,
                        onCloseClick = onCloseClick,
                        onBackClick = onBackClick,
                        onNextClick = onNextClick,
                        innerPadding = innerPadding
                    )

                    OnboardingPage.Step3.ordinal -> Step3Content(
                        pagerState = pagerState,
                        onCloseClick = onCloseClick,
                        onBackClick = onBackClick,
                        onNextClick = onNextClick,
                        onToArticleClick = onToArticleClick,
                        innerPadding = innerPadding
                    )

                    OnboardingPage.Step4.ordinal -> Step4Content(
                        pagerState = pagerState,
                        onCloseClick = onCloseClick,
                        onBackClick = onBackClick,
                        onDoneClick = onDoneClick,
                        onToArticleClick = onToArticleClick,
                        innerPadding = innerPadding
                    )
                }
            }
        }
    }
}

@Composable
private fun LanguageSelectionContent(
    innerPadding: PaddingValues,
    onNextClick: () -> Unit,
    onCloseClick: () -> Unit,
    onToAppSettingsClick: () -> Unit
) {
    OnboardingPage(
        title = stringResource(SharedRes.strings.onboarding_language_selection_title),
        innerPadding = innerPadding,
        onClosePressed = onCloseClick,
        animationAsset = OnboardingAnimation.LanguageSelection,
        cardContent = {
            TextH2Bold(stringResource(SharedRes.strings.onboarding_language_selection_headline))
            TextBodyRegular(stringResource(SharedRes.strings.onboarding_language_selection_description))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                OutlinedPrimaryButton(onClick = onToAppSettingsClick, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(SharedRes.strings.onboarding_language_selection_to_settings_action))
                }

                PrimaryButton(onClick = onNextClick, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(SharedRes.strings.action_next))
                }
            }
        }
    )
}

@Composable
private fun Step1Content(
    innerPadding: PaddingValues,
    pagerState: PagerState,
    onCloseClick: () -> Unit,
    onBackClick: () -> Unit,
    onNextClick: () -> Unit,
) {
    OnboardingPage(
        title = stringResource(SharedRes.strings.onboarding_introduction),
        onClosePressed = onCloseClick,
        animationAsset = OnboardingAnimation.Onboarding1,
        cardContent = {
            NebPagerIndicator(
                pager = pagerState,
                startIndex = OnboardingPage.Step1.ordinal
            )

            TextH2Bold(stringResource(SharedRes.strings.onboarding_step1_title))
            TextBodyRegular(stringResource(SharedRes.strings.onboarding_step1_description))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                OutlinedPrimaryButton(onClick = onBackClick) {
                    Icon(Icons.AutoMirrored.Rounded.KeyboardArrowLeft, contentDescription = null)
                }

                PrimaryButton(onClick = onNextClick, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(SharedRes.strings.action_next))
                }
            }
        },
        innerPadding = innerPadding,
    )
}

@Composable
private fun Step2Content(
    innerPadding: PaddingValues,
    pagerState: PagerState,
    onCloseClick: () -> Unit,
    onBackClick: () -> Unit,
    onNextClick: () -> Unit,
) {
    OnboardingPage(
        title = stringResource(SharedRes.strings.onboarding_introduction),
        onClosePressed = onCloseClick,
        animationAsset = OnboardingAnimation.Onboarding2,
        cardContent = {
            NebPagerIndicator(
                pager = pagerState,
                startIndex = OnboardingPage.Step1.ordinal
            )

            TextH2Bold(stringResource(SharedRes.strings.onboarding_step2_title))
            TextBodyRegular(stringResource(SharedRes.strings.onboarding_step2_description))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                OutlinedPrimaryButton(onClick = onBackClick) {
                    Icon(Icons.AutoMirrored.Rounded.KeyboardArrowLeft, contentDescription = null)
                }

                PrimaryButton(onClick = onNextClick, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(SharedRes.strings.action_next))
                }
            }
        },
        innerPadding = innerPadding,
    )
}

@Composable
private fun Step3Content(
    innerPadding: PaddingValues,
    pagerState: PagerState,
    onCloseClick: () -> Unit,
    onBackClick: () -> Unit,
    onNextClick: () -> Unit,
    onToArticleClick: (Article) -> Unit
) {
    val disclaimer = stringResource(SharedRes.strings.onboarding_step3_disclaimer)
    val disclaimerClickablePart = stringResource(SharedRes.strings.onboarding_step3_disclaimer_clickable_part)

    OnboardingPage(
        title = stringResource(SharedRes.strings.onboarding_introduction),
        onClosePressed = onCloseClick,
        animationAsset = OnboardingAnimation.Onboarding3,
        cardContent = {
            NebPagerIndicator(
                pager = pagerState,
                startIndex = OnboardingPage.Step1.ordinal
            )

            TextH2Bold(stringResource(SharedRes.strings.onboarding_step3_title))
            TextBodyRegular(stringResource(SharedRes.strings.onboarding_step3_description))
            NebClickableText(
                text = disclaimer,
                clickablePart = disclaimerClickablePart,
                onClick = { onToArticleClick(Article.AppFunctionality) },
                color = AppTheme.colors.buttonBackgroundColorPrimaryActive.toColor(),
                underlined = true,
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                OutlinedPrimaryButton(onClick = onBackClick) {
                    Icon(Icons.AutoMirrored.Rounded.KeyboardArrowLeft, contentDescription = null)
                }

                PrimaryButton(onClick = onNextClick, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(SharedRes.strings.action_next))
                }
            }
        },
        innerPadding = innerPadding,
    )
}

@Composable
private fun Step4Content(
    innerPadding: PaddingValues,
    pagerState: PagerState,
    onCloseClick: () -> Unit,
    onBackClick: () -> Unit,
    onDoneClick: () -> Unit,
    onToArticleClick: (Article) -> Unit,
) {
    val disclaimer = stringResource(SharedRes.strings.onboarding_step4_clickable_part)

    OnboardingPage(
        title = stringResource(SharedRes.strings.onboarding_introduction),
        onClosePressed = onCloseClick,
        imageResId = SharedRes.images.partners.drawableResId,
        cardContent = {
            NebPagerIndicator(
                pager = pagerState,
                startIndex = OnboardingPage.Step1.ordinal
            )

            TextH2Bold(stringResource(SharedRes.strings.onboarding_step4_title))
            TextBodyRegular(stringResource(SharedRes.strings.onboarding_step4_description))
            NebClickableText(
                text = disclaimer,
                clickablePart = disclaimer,
                onClick = { onToArticleClick(Article.Partners) },
                underlined = true
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                OutlinedPrimaryButton(onClick = onBackClick) {
                    Icon(Icons.AutoMirrored.Rounded.KeyboardArrowLeft, contentDescription = null)
                }

                PrimaryButton(onClick = onDoneClick, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(SharedRes.strings.action_done))
                }
            }
        },
        innerPadding = innerPadding
    )
}

@Preview
@Composable
fun OnboardingLanguageSelectionPreview() {
    AppTheme {
        LanguageSelectionContent(
            onNextClick = {},
            onCloseClick = {},
            onToAppSettingsClick = {},
            innerPadding = PaddingValues()
        )
    }
}

@Preview
@Composable
fun OnboardingStep1Preview() {
    AppTheme {
        Step1Content(
            pagerState = rememberPagerState { OnboardingPage.entries.size },
            onCloseClick = {},
            onBackClick = {},
            onNextClick = {},
            innerPadding = PaddingValues()
        )
    }
}

@Preview
@Composable
fun OnboardingStep2Preview() {
    AppTheme {
        Step2Content(
            pagerState = rememberPagerState { OnboardingPage.entries.size },
            onCloseClick = {},
            onBackClick = {},
            onNextClick = {},
            innerPadding = PaddingValues()
        )
    }
}

@Preview
@Composable
fun OnboardingStep3Preview() {
    AppTheme {
        Step3Content(
            pagerState = rememberPagerState { OnboardingPage.entries.size },
            onCloseClick = {},
            onBackClick = {},
            onNextClick = {},
            onToArticleClick = {},
            innerPadding = PaddingValues()
        )
    }
}

@Preview
@Composable
fun OnboardingStep4Preview() {
    AppTheme {
        Step4Content(
            pagerState = rememberPagerState { OnboardingPage.entries.size },
            onCloseClick = {},
            onBackClick = {},
            onDoneClick = {},
            onToArticleClick = {},
            innerPadding = PaddingValues()
        )
    }
}

@Preview
@Composable
fun OnboardingScreenPreview() {
    AppTheme {
        OnboardingScreen(
            pagerState = rememberPagerState { OnboardingPage.entries.size },
            onNextClick = {},
            onBackClick = {},
            onDoneClick = {},
            onCloseClick = {},
            onToSettingsClick = {},
            onToArticleClick = {}
        )
    }
}