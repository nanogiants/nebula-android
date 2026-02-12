package de.unisiegen.nebula.extension

import androidx.compose.ui.text.ParagraphStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

fun String.unorderedListAnnotatedString(
    bullet: String = "\u2022",
    restLine: TextUnit = 12.sp,
) = buildAnnotatedString {
    split("\n").forEach { string ->
        val trimmed = string.trim()
        if (trimmed.isNotBlank() && trimmed.startsWith(bullet)) {
            withStyle(
                style = ParagraphStyle(
                    textIndent = TextIndent(restLine = restLine),
                    lineHeightStyle = LineHeightStyle(
                        alignment = LineHeightStyle.Alignment.Proportional,
                        trim = LineHeightStyle.Trim.None,
                    )
                )
            ) {
                append(trimmed)
            }
        } else {
            append(string)
        }
    }
}

/**
 * Extracts the first sentence from a text string.
 * A sentence is considered to end at the first occurrence of '.', '!', or '?' followed by a space or end of string.
 * If no sentence terminator is found, returns the first 100 characters or the full string if shorter.
 */
fun String?.extractFirstSentence(): String {
    if (this.isNullOrBlank()) return ""
    
    val sentenceEndings = listOf(". ", "! ", "? ", ".\n", "!\n", "?\n")
    val text = this.trim()
    
    // Find the first sentence ending
    var earliestIndex = -1
    var endingLength = 0
    
    for (ending in sentenceEndings) {
        val index = text.indexOf(ending)
        if (index != -1 && (earliestIndex == -1 || index < earliestIndex)) {
            earliestIndex = index
            endingLength = ending.length - 1 // Don't include the space or newline
        }
    }
    
    // Check if text ends with a sentence terminator without space
    val endsWithTerminator = text.endsWith(".") || text.endsWith("!") || text.endsWith("?")
    
    return when {
        earliestIndex != -1 -> text.substring(0, earliestIndex + endingLength + 1).trim()
        endsWithTerminator -> text
        text.length > 100 -> "${text.substring(0, 100).trim()}..."
        else -> text
    }
}