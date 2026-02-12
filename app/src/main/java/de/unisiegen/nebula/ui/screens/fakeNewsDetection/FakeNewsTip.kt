package de.unisiegen.nebula.ui.screens.fakeNewsDetection

import androidx.annotation.StringRes
import de.unisiegen.nebula.R

/**
 * Represents a tip for detecting fake news.
 */
data class FakeNewsTip(
    val number: Int,
    @StringRes val title: Int,
    @StringRes val description: Int
)

/**
 * List of tips for detecting fake news
 */
val fakeNewsTips = listOf(
    FakeNewsTip(
        number = 1,
        title = R.string.fake_news_tip_1_title,
        description = R.string.fake_news_tip_1_description
    ),
    FakeNewsTip(
        number = 2,
        title = R.string.fake_news_tip_2_title,
        description = R.string.fake_news_tip_2_description
    ),
    FakeNewsTip(
        number = 3,
        title = R.string.fake_news_tip_3_title,
        description = R.string.fake_news_tip_3_description
    ),
    FakeNewsTip(
        number = 4,
        title = R.string.fake_news_tip_4_title,
        description = R.string.fake_news_tip_4_description
    )
)
