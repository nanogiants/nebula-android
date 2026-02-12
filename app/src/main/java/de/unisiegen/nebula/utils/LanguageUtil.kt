package de.unisiegen.nebula.utils

import android.app.LocaleManager
import android.content.Context
import android.os.Build
import android.os.LocaleList
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import de.unisiegen.nebula.R
import java.util.Locale

object LanguageUtil {
    private fun getLanguageTag(index: Int): String {
        return languages[index].locale
    }

    data class LanguageDataModel(val name: String, val locale: String, val flag: Int)

    val languages = listOf(
        LanguageDataModel(Locale.ENGLISH.displayName, "en", R.drawable.flag_en),
        LanguageDataModel(Locale.GERMANY.displayName, "de", R.drawable.flag_de),
    )

    fun localeSelection(context: Context, index: Int) = when {
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU -> context
            .getSystemService(LocaleManager::class.java)
            .applicationLocales = LocaleList.forLanguageTags(getLanguageTag(index))

        else -> AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(getLanguageTag(index)))
    }
}