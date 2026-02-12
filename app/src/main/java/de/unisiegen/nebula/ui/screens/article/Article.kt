package de.unisiegen.nebula.ui.screens.article

import de.nanogiants.nebula.shared.SharedRes
import de.unisiegen.nebula.ui.components.article.ArticleItem
import dev.icerock.moko.resources.StringResource

enum class Article(val title: StringResource, val items: List<ArticleItem>) {
    FakeNews(
        title = SharedRes.strings.faq_fake_news_title,
        items = listOf(
            ArticleItem.Paragraph(SharedRes.strings.faq_fake_news_text)
        )
    ),

    Financing(
        title = SharedRes.strings.faq_financing_title,
        items = listOf(
            ArticleItem.Paragraph(SharedRes.strings.faq_financing_text),
            ArticleItem.Image(
                resourceId = SharedRes.images.bmbf_logo.drawableResId,
                headline = SharedRes.strings.faq_financing_supported_by
            )
        )
    ),

    Partners(
        title = SharedRes.strings.faq_partner_title,
        items = listOf(
            ArticleItem.Paragraph(SharedRes.strings.faq_partner_text),
            ArticleItem.Image(SharedRes.images.tu_darmstadt.drawableResId),
            ArticleItem.Image(SharedRes.images.uni_siegen.drawableResId),
            ArticleItem.Image(SharedRes.images.uni_bonn_rhein_sieg.drawableResId),
            ArticleItem.Image(SharedRes.images.uni_paderborn.drawableResId),
            ArticleItem.Image(SharedRes.images.nanogiants.drawableResId),
        )
    ),

    AppFunctionality(
        title = SharedRes.strings.faq_app_functionality_title,
        items = listOf(
            ArticleItem.Paragraph(SharedRes.strings.faq_app_functionality_paragraph_1_1),
            ArticleItem.Paragraph(SharedRes.strings.faq_app_functionality_paragraph_1_2),
            ArticleItem.Header(SharedRes.strings.faq_app_functionality_headline_1),
            ArticleItem.Paragraph(SharedRes.strings.faq_app_functionality_paragraph_2),
            ArticleItem.Header(SharedRes.strings.faq_app_functionality_headline_2),
            ArticleItem.Paragraph(SharedRes.strings.faq_app_functionality_paragraph_3),
            ArticleItem.Header(SharedRes.strings.faq_app_functionality_headline_3),
            ArticleItem.Paragraph(SharedRes.strings.faq_app_functionality_paragraph_4),
            ArticleItem.Header(SharedRes.strings.faq_app_functionality_headline_4),
            ArticleItem.InfoBox(
                titleResource = SharedRes.strings.faq_app_functionality_infobox_title_1,
                textResource = SharedRes.strings.faq_app_functionality_infobox_text_1,
                imageResId = SharedRes.images.infobox_1_suspicious_source.drawableResId,
            ),
            ArticleItem.InfoBox(
                titleResource = SharedRes.strings.faq_app_functionality_infobox_title_2,
                textResource = SharedRes.strings.faq_app_functionality_infobox_text_2,
                imageResId = SharedRes.images.infobox_2_missin_source.drawableResId,
            ),
            ArticleItem.InfoBox(
                titleResource = SharedRes.strings.faq_app_functionality_infobox_title_3,
                textResource = SharedRes.strings.faq_app_functionality_infobox_text_3,
                imageResId = SharedRes.images.infobox_3_conspiracy_narrative.drawableResId,
            ),
            ArticleItem.InfoBox(
                titleResource = SharedRes.strings.faq_app_functionality_infobox_title_4,
                textResource = SharedRes.strings.faq_app_functionality_infobox_text_4,
                imageResId = SharedRes.images.infobox_4_strong_emotions.drawableResId,
            ),
            ArticleItem.InfoBox(
                titleResource = SharedRes.strings.faq_app_functionality_infobox_title_5,
                textResource = SharedRes.strings.faq_app_functionality_infobox_text_5,
                imageResId = SharedRes.images.infobox_5_wrong_context.drawableResId,
            ),
            ArticleItem.InfoBox(
                titleResource = SharedRes.strings.faq_app_functionality_infobox_title_6,
                textResource = SharedRes.strings.faq_app_functionality_infobox_text_6,
                imageResId = SharedRes.images.infobox_6_humour_or_irony.drawableResId,
            ),
            ArticleItem.InfoBox(
                titleResource = SharedRes.strings.faq_app_functionality_infobox_title_7,
                textResource = SharedRes.strings.faq_app_functionality_infobox_text_7,
                imageResId = SharedRes.images.infobox_7_conspicuous_presentation.drawableResId,
            ),
            ArticleItem.InfoBox(
                titleResource = SharedRes.strings.faq_app_functionality_infobox_title_8,
                textResource = SharedRes.strings.faq_app_functionality_infobox_text_8,
                imageResId = SharedRes.images.infobox_8_error_in_text.drawableResId,
            ),
        )
    ),

    ScreenshotTutorial(
        title = SharedRes.strings.onboarding_screenshot_page_title,
        items = listOf(
            ArticleItem.Paragraph(SharedRes.strings.onboarding_screenshot_page_text)
        )
    ),

    TermsOfUse(
        title = SharedRes.strings.terms_of_use_title,
        items = listOf(
            ArticleItem.Paragraph(SharedRes.strings.terms_of_use_text)
        )
    ),

    PrivacyPolicy(
        title = SharedRes.strings.privacy_policy_title,
        items = listOf(
            ArticleItem.Paragraph(SharedRes.strings.privacy_policy_text)
        )
    ),

    Imprint(
        title = SharedRes.strings.imprint_title,
        items = listOf(
            ArticleItem.Paragraph(SharedRes.strings.imprint_text)
        )
    )
}
