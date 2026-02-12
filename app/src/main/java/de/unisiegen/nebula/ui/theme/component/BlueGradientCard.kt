package de.unisiegen.nebula.ui.theme.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.unisiegen.nebula.ui.theme.GradientPalette
import de.unisiegen.nebula.ui.theme.NebDimens
import de.unisiegen.nebula.ui.theme.AppTheme


@Composable
fun BlueGradientTopCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = NebDimens.containerPadding),
        color = Color.White,
        shape = RoundedCornerShape(0.dp, 0.dp, 24.dp, 24.dp),
        shadowElevation = 16.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(GradientPalette.BlueGradient)
                .padding(24.dp, 0.dp, 24.dp, 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            content()
        }
    }
}

@Composable
fun BlueGradientBottomCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = Color.White,
        shape = RoundedCornerShape(24.dp, 24.dp, 0.dp, 0.dp),
        shadowElevation = 25.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(GradientPalette.BlueGradient)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            content()
        }
    }
}

@Composable
@Preview(showSystemUi = false, showBackground = false)
private fun BlueGradientTopCardPreview() {
    AppTheme {
        BlueGradientTopCard {
            Spacer(modifier = Modifier
                .fillMaxWidth(1f)
                .aspectRatio(1f))
        }
    }
}

@Composable
@Preview(showSystemUi = false, showBackground = false)
private fun BlueGradientBottomCardPreview() {
    AppTheme {
        BlueGradientBottomCard {
            Spacer(modifier = Modifier
                .fillMaxWidth(1f)
                .aspectRatio(1f))
        }
    }
}