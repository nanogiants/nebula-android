package de.unisiegen.nebula.ui.components.article

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.nanogiants.nebula.shared.SharedRes
import de.unisiegen.nebula.ui.components.TextBodyRegular

@Composable
fun ArticleImage(
    resourceId: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    headline: String? = null,
    alignment: Alignment = Alignment.CenterStart

) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        headline?.let {
            TextBodyRegular(text = headline)
        }

        Image(
            painter = painterResource(id = resourceId),
            contentDescription = contentDescription,
            modifier = Modifier.fillMaxWidth(),
            alignment = alignment
        )
    }
}

@Preview
@Composable
private fun ArticleImagePreview() {
    ArticleImage(
        resourceId = SharedRes.images.uni_paderborn.drawableResId,
        contentDescription = "Image"
    )
}

@Preview
@Composable
private fun ArticleImagePreviewWithHeadline() {
    ArticleImage(
        resourceId = SharedRes.images.bmbf_logo.drawableResId,
        contentDescription = "Image",
        headline = "Gefördert durch"
    )
}

