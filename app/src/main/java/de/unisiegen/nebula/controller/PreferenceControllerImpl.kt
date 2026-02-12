package de.unisiegen.nebula.controller

import android.content.SharedPreferences
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow

class PreferenceControllerImpl(
    private val prefs: SharedPreferences
) : PreferenceController {
    override fun get(flag: String, default: String): Flow<String> = flow {
        val value = prefs.getString(flag, default) ?: default
        emit(value)
    }

    override fun get(flag: String, default: Boolean): Flow<Boolean> = callbackFlow {
        trySend(prefs.getBoolean(flag, default))

        val callback = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
            if (key == flag) {
                val value = prefs.getBoolean(flag, default)
                trySend(value)
            }
        }

        prefs.registerOnSharedPreferenceChangeListener(callback)

        awaitClose {
            prefs.unregisterOnSharedPreferenceChangeListener(callback)
        }
    }

    override fun set(flag: String, data: String) {
        prefs.edit().putString(flag, data).apply()
    }

    override fun set(flag: String, data: Boolean) {
        prefs.edit().putBoolean(flag, data).apply()
    }
}