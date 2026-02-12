package de.unisiegen.nebula.ui.components.article

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.nanogiants.nebula.shared.SharedRes
import de.unisiegen.nebula.ui.components.TextBodyBold
import de.unisiegen.nebula.ui.components.TextBodyRegular
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.toColor

@Composable
fun ArticleInfoBox(
    text: String,
    icon: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    title: String? = null,
) {
    val height = 256.dp
    val offset = height * 0.33f
    val overlapSpacing = -offset

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(overlapSpacing)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(height),
            color = AppTheme.colors.illustrationBackgroundColorBrandLightblue.toColor()
        ) {
            icon()
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            colors = CardDefaults.cardColors().copy(
                containerColor = AppTheme.colors.infoboxBackgroundColor.toColor()
            ),
            shape = AppTheme.shapes.large,
            elevation = CardDefaults.cardElevation(0.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                title?.let {
                    TextBodyBold(
                        text = it,
                        color = AppTheme.colors.infoboxTextColor.toColor()
                    )
                }

                TextBodyRegular(
                    text = text,
                    color = AppTheme.colors.infoboxTextColor.toColor()
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ArticleInfoBoxPreview() {
    AppTheme {
        ArticleInfoBox(
            title = "Starke Gefühle",
            text = "Durch übertriebene oder dramatische Wörter sollen starke Gefühle, wie etwa Wut oder Angst, " +
                    "beim Lesen hervorgerufen werden.",
            icon = {
                Icon(
                    painter = painterResource(id = SharedRes.images.infobox_1_suspicious_source.drawableResId),
                    contentDescription = null,
                    tint = Color.White
                )
            },
        )
    }
}

