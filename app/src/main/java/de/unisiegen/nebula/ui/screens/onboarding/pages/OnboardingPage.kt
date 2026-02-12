package de.unisiegen.nebula.ui.screens.onboarding.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.nanogiants.nebula.shared.SharedRes
import de.nanogiants.nebula.shared.model.AnimationAsset
import de.nanogiants.nebula.shared.model.OnboardingAnimation
import de.unisiegen.nebula.ui.components.NebLottieAnimation
import de.unisiegen.nebula.ui.components.NebPagerIndicator
import de.unisiegen.nebula.ui.components.TextBodyRegular
import de.unisiegen.nebula.ui.components.TextCaptionRegular
import de.unisiegen.nebula.ui.components.TextH2Bold
import de.unisiegen.nebula.ui.components.buttons.NebIconButton
import de.unisiegen.nebula.ui.components.buttons.OutlinedPrimaryButton
import de.unisiegen.nebula.ui.components.buttons.PrimaryButton
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.util.stringResource


@Composable
fun OnboardingPage(
    title: String,
    onClosePressed: () -> Unit,
    innerPadding: PaddingValues,
    modifier: Modifier = Modifier,
    animationAsset: AnimationAsset? = null,
    imageResId: Int? = null,
    cardContent: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(top = innerPadding.calculateTopPadding()),
        contentAlignment = Alignment.TopCenter
    ) {
        animationAsset?.let { animationAsset ->
            NebLottieAnimation(animationAsset)
        }

        Column(
            modifier = modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                TextCaptionRegular(title)

                NebIconButton(onClick = onClosePressed) {
                    Icon(Icons.Rounded.Close, contentDescription = null)
                }
            }

            imageResId?.let { redId ->
                Image(
                    painter = painterResource(redId),
                    contentDescription = null,
                )
            }

            Box(
                modifier = Modifier
                    .background(color = Color.White, shape = RoundedCornerShape(topEnd = 24.dp))
                    .padding(horizontal = 32.dp)
                    .padding(top = 32.dp, bottom = 8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = innerPadding.calculateBottomPadding()),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    cardContent()
                }
            }
        }
    }
}

@Preview
@Composable
private fun OnboardingPagePreviewWithAnimation() {
    val pagerState = rememberPagerState { 5 }
    AppTheme {
        OnboardingPage(
            title = stringResource(SharedRes.strings.onboarding_language_selection_title),
            onClosePressed = { },
            animationAsset = OnboardingAnimation.Onboarding1,
            cardContent = {
                NebPagerIndicator(pager = pagerState)

                TextH2Bold("Wofür ist die NEBULA App gedacht?")
                TextBodyRegular(
                    "Du hast einen Text / Artikel gelesen und" +
                            " willst jetzt prüfen, ob der Text wahr ist oder womöglich falsch?"
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    OutlinedPrimaryButton(onClick = {}) {
                        Icon(imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft, contentDescription = null)
                    }

                    PrimaryButton(
                        onClick = {},
                        modifier = Modifier.fillMaxWidth(),
                        content = {
                            Text("Weiter")
                        }
                    )
                }
            },
            innerPadding = PaddingValues(0.dp)
        )
    }
}

@Preview
@Composable
private fun OnboardingPagePreviewWithImage() {
    val pagerState = rememberPagerState { 5 }
    AppTheme {
        OnboardingPage(
            title = stringResource(SharedRes.strings.onboarding_language_selection_title),
            onClosePressed = { },
            imageResId = SharedRes.images.partners.drawableResId,
            cardContent = {
                NebPagerIndicator(pager = pagerState)

                TextH2Bold("Wofür ist die NEBULA App gedacht?")
                TextBodyRegular(
                    "Du hast einen Text / Artikel gelesen und" +
                            " willst jetzt prüfen, ob der Text wahr ist oder womöglich falsch?"
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    OutlinedPrimaryButton(onClick = {}) {
                        Icon(imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft, contentDescription = null)
                    }

                    PrimaryButton(
                        onClick = {},
                        modifier = Modifier.fillMaxWidth(),
                        content = {
                            Text("Weiter")
                        }
                    )
                }
            },
            innerPadding = PaddingValues(0.dp)
        )
    }
}