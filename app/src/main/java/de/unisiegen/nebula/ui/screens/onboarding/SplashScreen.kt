package de.unisiegen.nebula.ui.screens.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import de.nanogiants.nebula.shared.SharedRes
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.toColor

@Composable
fun SplashScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        SharedRes.colors.generalFillGradientBrandFirst.toColor(),
                        SharedRes.colors.generalFillGradientBrandSecond.toColor()
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(SharedRes.images.splashscreen_circles.drawableResId),
            contentDescription = null,
            modifier = Modifier.fillMaxSize()
        )

        Image(
            painter = painterResource(SharedRes.images.logo_splashscreen.drawableResId),
            contentDescription = null
        )
    }
}

@Composable
@PreviewLightDark
private fun SplashScreenPreview() {
    AppTheme {
        SplashScreen()
    }
}