package de.unisiegen.nebula.util

import android.content.Context
import android.net.Uri
import java.io.File
import java.io.FileOutputStream

/**
 * Copies an image from a content:// URI to app-specific storage and returns the file URI.
 * This ensures the image remains accessible after app restart.
 */
fun copyImageToAppStorage(context: Context, sourceUri: Uri): Uri? {
    return try {
        // Create app-specific directory for screenshots
        val screenshotsDir = File(context.filesDir, "screenshots")
        if (!screenshotsDir.exists()) {
            screenshotsDir.mkdirs()
        }

        // Generate unique filename based on timestamp
        val timestamp = System.currentTimeMillis()
        val destinationFile = File(screenshotsDir, "screenshot_$timestamp.jpg")

        // Copy the file
        context.contentResolver.openInputStream(sourceUri)?.use { input ->
            FileOutputStream(destinationFile).use { output ->
                input.copyTo(output)
            }
        }

        // Return file:// URI
        Uri.fromFile(destinationFile)
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}
