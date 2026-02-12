package de.unisiegen.nebula.ui.components.article

import dev.icerock.moko.resources.StringResource

sealed class ArticleItem {
    data class Header(val resource: StringResource) : ArticleItem()
    data class Paragraph(val resource: StringResource) : ArticleItem()
    data class Image(
        val resourceId: Int,
        val contentDescription: String = "",
        val headline: StringResource? = null,
    ) : ArticleItem()
    data class InfoBox(
        val titleResource: StringResource?,
        val textResource: StringResource,
        val imageResId: Int,
        val contentDescription: String = ""
    ) : ArticleItem()
}