package de.unisiegen.nebula.ui.screens.fakeNewsDetection

import androidx.annotation.StringRes
import de.unisiegen.nebula.R

/**
 * Represents a fact-checking resource (network, tool, chatbot, etc.)
 */
data class FactCheckResource(
    @StringRes val name: Int,
    @StringRes val description: Int,
    val url: String? = null,
    val whatsappNumber: String? = null,
    val languages: List<Int> = emptyList(), // Changed to List<Int> for @StringRes
    val buttons: List<ResourceButton> = emptyList()
)

/**
 * Represents a button/link within a resource card
 */
data class ResourceButton(
    @StringRes val label: Int,
    val url: String
)

/**
 * Fact-checking networks
 */
val factCheckingNetworks = listOf(
    FactCheckResource(
        name = R.string.resource_factcheck_name,
        description = R.string.resource_factcheck_description,
        url = "https://www.factcheck.org",
        languages = listOf(R.string.language_english_with_flag)
    ),
    FactCheckResource(
        name = R.string.resource_politifact_name,
        description = R.string.resource_politifact_description,
        url = "https://www.politifact.com",
        languages = listOf(R.string.language_english_with_flag, R.string.language_spanish_with_flag)
    ),
    FactCheckResource(
        name = R.string.resource_snopes_name,
        description = R.string.resource_snopes_description,
        url = "https://www.snopes.com",
        languages = listOf(R.string.language_english_with_flag)
    ),
    FactCheckResource(
        name = R.string.resource_africa_check_name,
        description = R.string.resource_africa_check_description,
        url = "https://africacheck.org",
        languages = listOf(R.string.language_english_with_flag)
    ),
    FactCheckResource(
        name = R.string.resource_pesa_check_name,
        description = R.string.resource_pesa_check_description,
        url = "https://pesacheck.org",
        languages = listOf(R.string.language_english_with_flag, R.string.language_french_with_flag)
    )
)

/**
 * Fact-checking tools
 */
val factCheckingTools = listOf(
    FactCheckResource(
        name = R.string.resource_claimreview_name,
        description = R.string.resource_claimreview_description,
        url = "https://toolbox.google.com/factcheck/explorer",
        languages = listOf(R.string.language_english_with_flag, R.string.language_spanish_with_flag, R.string.language_french_with_flag)
    )
)

/**
 * WhatsApp chatbots for fact-checking
 */
val whatsappChatbots = listOf(
    FactCheckResource(
        name = R.string.resource_correctiv_whatsapp_name,
        description = R.string.resource_correctiv_whatsapp_description,
        whatsappNumber = "+49 160 3476409",
        languages = listOf(R.string.language_german_with_flag)
    )
)

/**
 * Saferinternet resources
 */
val saferinternetResources = listOf(
    FactCheckResource(
        name = R.string.resource_saferinternet_quiz_name,
        description = R.string.resource_saferinternet_quiz_description,
        languages = listOf(R.string.language_german_with_flag),
        buttons = listOf(
            ResourceButton(R.string.resource_saferinternet_quiz_quellenkritik, "https://www.saferinternet.at/quiz-quellenkritik/"),
            ResourceButton(R.string.resource_saferinternet_quiz_fakenews, "https://www.saferinternet.at/quiz-fake-news/"),
            ResourceButton(R.string.resource_saferinternet_schnitzeljagd, "https://www.saferinternet.at/schnitzeljagd-fake-news/")
        )
    )
)

/**
 * Digital seniors resources  
 */
val digitalSeniorsResources = listOf(
    FactCheckResource(
        name = R.string.resource_digitalseniors_name,
        description = R.string.resource_digitalseniors_description,
        languages = listOf(R.string.language_german_with_flag),
        buttons = listOf(
            ResourceButton(R.string.resource_digitalseniors_website, "https://digitale-senioren.com")
        )
    )
)
