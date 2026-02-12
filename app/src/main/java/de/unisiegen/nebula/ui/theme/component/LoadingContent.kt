package de.unisiegen.nebula.ui.theme.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ChainStyle
import androidx.constraintlayout.compose.ConstraintLayout
import de.nanogiants.nebula.shared.SharedRes
import de.unisiegen.nebula.R
import de.unisiegen.nebula.ui.theme.ColorPalette
import de.unisiegen.nebula.ui.theme.GradientPalette
import de.unisiegen.nebula.ui.theme.AppTheme

@Composable
fun LoadingContent() {
    ConstraintLayout(
        modifier = Modifier
            .fillMaxSize()
            .background(GradientPalette.BlueGradientReverted)
    ) {
        val (circles, bulb, nebula) = createRefs()
        createVerticalChain(bulb, nebula, chainStyle = ChainStyle.Packed)
        val horizontalGuideline = createGuidelineFromStart(0.6f)
        val verticalGuideline = createGuidelineFromTop(0.6f)

        Image(
            modifier = Modifier
                .constrainAs(circles) {
                    start.linkTo(horizontalGuideline)
                    end.linkTo(horizontalGuideline)
                    top.linkTo(verticalGuideline)
                    bottom.linkTo(verticalGuideline)
                }
                .wrapContentSize(unbounded = true, align = Alignment.Center),
            painter = painterResource(id = R.drawable.circles),
            contentDescription = null
        )
        Icon(
            modifier = Modifier
                .constrainAs(bulb) {
                    linkTo(parent.start, parent.end)
                    linkTo(parent.top, nebula.top)
                },
            painter = painterResource(id = SharedRes.images.logo_bulb.drawableResId),
            contentDescription = "nebula",
            tint = ColorPalette.White
        )
        Icon(
            modifier = Modifier
                .constrainAs(nebula) {
                    linkTo(parent.start, parent.end)
                    linkTo(bulb.bottom, parent.bottom, topMargin = 16.dp)
                },
            painter = painterResource(id = R.drawable.nebula_big),
            contentDescription = "nebula",
            tint = ColorPalette.White
        )
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun LoadingContentPreview() {
    AppTheme {
        LoadingContent()
    }
}