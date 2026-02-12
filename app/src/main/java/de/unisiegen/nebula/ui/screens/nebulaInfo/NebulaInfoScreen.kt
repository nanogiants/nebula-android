package de.unisiegen.nebula.ui.screens.nebulaInfo

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.nanogiants.nebula.shared.SharedRes
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.ColorPalette
import de.unisiegen.nebula.ui.theme.NebDimens
import de.unisiegen.nebula.ui.theme.NebTypography

@Composable
fun NebulaInfoScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = NebDimens.xxLarge, vertical = NebDimens.xLarge),
        verticalArrangement = Arrangement.spacedBy(NebDimens.xxLarge)
    ) {
        // Header
        Text(
            text = stringResource(SharedRes.strings.onboarding_step4_title.resourceId),
            style = NebTypography.titleMediumBold,
            color = ColorPalette.DarkText
        )

        // Description and list
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(NebDimens.medium)
        ) {
            Text(
                text = "An der Entwicklung der NEBULA-App sind folgende Forschungseinrichtungen und Unternehmen beteiligt:",
                style = NebTypography.bodyMedium,
                color = ColorPalette.DarkText
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = NebDimens.large),
                verticalArrangement = Arrangement.spacedBy(NebDimens.contentSpacing)
            ) {
                Text(
                    text = "• TU Darmstadt",
                    style = NebTypography.bodyMedium,
                    color = ColorPalette.DarkText
                )
                Text(
                    text = "• Universität Siegen",
                    style = NebTypography.bodyMedium,
                    color = ColorPalette.DarkText
                )
                Text(
                    text = "• Hochschule Bonn-Rhein-Sieg",
                    style = NebTypography.bodyMedium,
                    color = ColorPalette.DarkText
                )
                Text(
                    text = "• Universität Paderborn",
                    style = NebTypography.bodyMedium,
                    color = ColorPalette.DarkText
                )
                Text(
                    text = "• NanoGiants GmbH",
                    style = NebTypography.bodyMedium,
                    color = ColorPalette.DarkText
                )
            }

            Spacer(modifier = Modifier.height(NebDimens.large))

            // Partner Logos Section
            Spacer(modifier = Modifier.height(32.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(NebDimens.xLarge)
            ) {
                // TU Darmstadt
                Image(
                    painter = painterResource(SharedRes.images.logo_tu_darmstadt.drawableResId),
                    contentDescription = "TU Darmstadt",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(76.dp)
                )

                // Uni Siegen
                Image(
                    painter = painterResource(SharedRes.images.logo_uni_siegen.drawableResId),
                    contentDescription = "Universität Siegen",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(69.dp)
                )

                // Hochschule Bonn-Rhein-Sieg
                Image(
                    painter = painterResource(SharedRes.images.logo_uni_bonn_rhein_sieg.drawableResId),
                    contentDescription = "Hochschule Bonn-Rhein-Sieg",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(51.dp)
                )

                // Uni Paderborn
                Image(
                    painter = painterResource(SharedRes.images.logo_uni_paderborn.drawableResId),
                    contentDescription = "Universität Paderborn",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(61.dp)
                )

                // NanoGiants
                Image(
                    painter = painterResource(SharedRes.images.logo_nanogiants.drawableResId),
                    contentDescription = "NanoGiants GmbH",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(61.dp)
                )
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun NebulaInfoScreenPreview() {
    AppTheme {
        NebulaInfoScreen()
    }
}
