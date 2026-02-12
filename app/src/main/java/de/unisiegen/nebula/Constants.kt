package de.unisiegen.nebula

object Constants {
    const val PREFERENCES = "nebula_prefs"
    const val IS_DEMO = "is_demo"
    const val ONBOARDING_COMPLETED = "onboarding_completed"

    object ChatGPT {
        const val PROMPT = "prompt"

        const val PROMPT_DEFAULT = "Remove meta data, like symbols, links, copyrights, misplaced letters etc. " +
                    "Extract the article text from following String only do not add any extra Information, " +
                    "also return the text 1 to 1 in the given order and not modify the text also keep " +
                    "the text blocks separated. String: "
    }

    object Destination {
        const val ONBOARDING = "onboarding"
        const val HOME = "home"
        const val CHECK_REQUESTS_LIST = "check_requests_list"
        const val PENDING_CHECK_REQUEST = "pending_check_request"
        const val CHECK_DETAILS = "check_details"
        const val VERACITY_DETAILS = "veracity_details"
        const val SETTINGS = "settings"
    }
}