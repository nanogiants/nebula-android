package de.unisiegen.nebula.controller

import kotlinx.coroutines.flow.Flow

interface PreferenceController {
    fun get(flag: String, default: String): Flow<String>

    fun get(flag: String, default: Boolean): Flow<Boolean>

    fun set(flag: String, data: String)

    fun set(flag: String, data: Boolean)
}