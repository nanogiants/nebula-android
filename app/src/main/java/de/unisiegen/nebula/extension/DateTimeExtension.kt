package de.unisiegen.nebula.extension

import android.annotation.SuppressLint
import android.util.Log
import java.text.SimpleDateFormat
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter

val String.toDate: String?
    @SuppressLint("SimpleDateFormat")
    get() {
        return try {
            // Try ISO 8601 format first (e.g., 2025-11-13T16:54:54.645926Z)
            try {
                OffsetDateTime.parse(this, DateTimeFormatter.ISO_DATE_TIME)
                    .format(DateTimeFormatter.ofPattern("dd.MM.yy"))
            } catch (e: Exception) {
                // Fallback to legacy format (yyyy-MM-dd#HH:mm:ss.SSS)
                SimpleDateFormat("yyyy-MM-dd'#'HH:mm:ss.SSS").parse(this)?.let {
                    OffsetDateTime.ofInstant(it.toInstant(), OffsetDateTime.now().offset)
                        .format(DateTimeFormatter.ofPattern("dd.MM.yy"))
                }
            }
        } catch (e: Exception) {
            Log.e("DateTimeExtension", "Could not parse date: $this", e)
            null
        }
    }