package de.unisiegen.nebula.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import de.nanogiants.nebula.shared.model.AnimationAsset
import de.nanogiants.nebula.shared.model.GeneralAnimation
import de.unisiegen.nebula.extension.resId
import de.unisiegen.nebula.ui.theme.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NebLottieAnimation(asset: AnimationAsset, modifier: Modifier = Modifier) {
    var isPlaying by remember { mutableStateOf(true) }
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(asset.resId(isSystemInDarkTheme())))

    CompositionLocalProvider(LocalRippleConfiguration provides null) {
        LottieAnimation(
            modifier = modifier.clickable { isPlaying = !isPlaying },
            isPlaying = isPlaying,
            composition = composition,
            iterations = LottieConstants.IterateForever,
        )
    }
}

@Preview
@Composable
private fun NebLottieAnimationPreview() {
    AppTheme {
        Surface {
            NebLottieAnimation(GeneralAnimation.Search)
        }
    }
}