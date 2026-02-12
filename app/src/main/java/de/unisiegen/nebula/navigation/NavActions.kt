package de.unisiegen.nebula.navigation

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.widget.Toast
import androidx.navigation.NavController
import de.unisiegen.nebula.NebulaApplication
import de.unisiegen.nebula.ui.screens.article.Article

class NavActions(navController: NavController) {
    val back: () -> Unit = {
        navController.navigateUp()
    }

    val toSystemLocaleSettings: () -> Unit = {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val intent = Intent(Settings.ACTION_APP_LOCALE_SETTINGS)
            intent.data = Uri.fromParts("package", NebulaApplication.instance.packageName, null)
            NebulaApplication.instance.startIntentSafely(intent, "Unknown Error")
        } else {
            toSystemAppSettings()
        }
    }

    val toSystemAppSettings: () -> Unit = {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
        intent.data = Uri.fromParts("package", NebulaApplication.instance.packageName, null)
        NebulaApplication.instance.startIntentSafely(intent, "Unknown Error")
    }

    private fun Context.startIntentSafely(intent: Intent, error: String) {
        try {
            startActivity(intent.apply { flags = Intent.FLAG_ACTIVITY_NEW_TASK })
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, error, Toast.LENGTH_SHORT).show()
        }
    }
}

fun NavController.toHome() {
    navigate(Destination.Home)
}

fun NavController.toOnboarding() {
    navigate(Destination.Onboarding)
}

fun NavController.toCheckRequestsList() {
    navigate(Destination.CheckRequestsList)
}

fun NavController.toPendingCheckRequest(id: Long) {
    navigate(Destination.PendingCheckRequest(id))
}

fun NavController.toCheckDetails(id: Long) {
    navigate(Destination.CheckDetails(id))
}

fun NavController.toVeracityDetails(id: Long, position: Int) {
    navigate(Destination.VeracityDetails(checkId = id, position = position))
}

fun NavController.toSettings() {
    navigate(Destination.Settings)
}

fun NavController.toArticle(article: Article) {
    navigate(Destination.Article(article))
}

fun NavController.toFAQ() {
    navigate(Destination.FAQ)
}

fun NavController.toFakeNewsIntro() {
    navigate(Destination.FakeNewsIntro)
}

fun NavController.toFakeNewsDetection() {
    navigate(Destination.FakeNewsDetection)
}

fun NavController.toNebulaInfo() {
    navigate(Destination.NebulaInfo)
}