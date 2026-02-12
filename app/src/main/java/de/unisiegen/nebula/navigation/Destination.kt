package de.unisiegen.nebula.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Destination {
    @Serializable
    data object Onboarding : Destination

    @Serializable
    data object Home : Destination

    @Serializable
    data object CheckRequestsList : Destination

    @Serializable
    data class PendingCheckRequest(val customerId: Long) : Destination

    @Serializable
    data class CheckDetails(val checkId: Long) : Destination

    @Serializable
    data class VeracityDetails(val checkId: Long, val position: Int) : Destination

    @Serializable
    data object Settings : Destination

    @Serializable
    data class Article(val article: de.unisiegen.nebula.ui.screens.article.Article) : Destination

    @Serializable
    data object FAQ : Destination

    @Serializable
    data object FakeNewsIntro : Destination

    @Serializable
    data object FakeNewsDetection : Destination

    @Serializable
    data object NebulaInfo : Destination
}