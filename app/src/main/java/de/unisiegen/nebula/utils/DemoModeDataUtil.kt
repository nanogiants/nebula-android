package de.unisiegen.nebula.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.ui.graphics.vector.ImageVector
import de.nanogiants.nebula.shared.model.CheckRequest
import de.nanogiants.nebula.shared.model.CheckResult
import de.nanogiants.nebula.shared.model.CheckState


class DemoModeDataUtil {
    private var _isDemo = false
    val isDemo: Boolean
        get() = _isDemo

    fun setDemoMode(isDemo: Boolean) {
        _isDemo = isDemo
    }

    data class VeracityEntity(val title: String, val text: String, val icon: ImageVector = Icons.Outlined.Info)

    companion object {
        val veracityItems = listOf(
            VeracityEntity(
                "Aufmerksamkeitserregendes Layout",
                "Durch Farben, Großschreibung oder Emojis soll Aufmerksamkeit erreicht werden. Es wirkt unseriös"
            ),
            VeracityEntity(
                "Inhalt und Thema",
                "Durch Farben, Großschreibung oder Emojis soll Aufmerksamkeit erreicht werden. Es wirkt unseriös"
            ),
            VeracityEntity(
                "Verwendung von Emojis",
                "Verwendung von Emojis desselben Typs in einer Reihe; traurige, hoffnungsvolle oder aggressive Emoticons"
            )
        )

        val checkRequestItems = mutableListOf(
            CheckRequest(
                dbId = 0,
                requestId = "0",
                rawText = "Die Sonne scheint am Himmel, während die Vögel fröhlich singen und die Blumen im Wind tanzen.",
                cleanedText = "Die Sonne scheint am Himmel, während die Vögel fröhlich singen und die Blumen im Wind tanzen.",
                state = CheckState.Done,
                isFavorite = false,
                result = CheckResult(
                    dbId = 0,
                    requestDbId = 0,
                    veracityLabel = "Echt",
                    veracityScore = 0.85,
                    explanation = "Die vorliegenden Informationen sind authentisch und zuverlässig.",
                    checkTimestamp = "2023-11-22#10:17:17.032124"
                )
            ),
            CheckRequest(
                dbId = 1,
                requestId = "1",
                rawText = "In einem kleinen Dorf lebte ein kluger Schäfer, der für seine Weisheit bekannt war.",
                cleanedText = "In einem kleinen Dorf lebte ein kluger Schäfer, der für seine Weisheit bekannt war.",
                state = CheckState.CheckingID,
                isFavorite = false,
                result = CheckResult(
                    dbId = 1,
                    requestDbId = 1,
                    veracityLabel = "Echt",
                    veracityScore = 0.55,
                    explanation = "Die geprüften Informationen entsprechen der Realität und sind glaubwürdig.",
                    checkTimestamp = "2023-11-22#10:17:17.032124"
                )
            ),
            CheckRequest(
                dbId = 2,
                requestId = "2",
                rawText = "Im tiefen Wald verborgen, entdeckte der Abenteurer einen magischen Brunnen mit heilendem Wasser.",
                cleanedText = "Im tiefen Wald verborgen, entdeckte der Abenteurer einen magischen Brunnen mit heilendem Wasser.",
                state = CheckState.Done,
                isFavorite = false,
                result = CheckResult(
                    dbId = 2,
                    requestDbId = 2,
                    veracityLabel = "Fake",
                    veracityScore = 0.12,
                    explanation = "Die überprüften Angaben sind nicht wahrheitsgemäß.",
                    checkTimestamp = "2023-11-22#10:17:17.032124"
                )
            ),
            CheckRequest(
                dbId = 3,
                requestId = "3",
                rawText = "In der Stadtmitte fand ein buntes Festival statt, bei dem Menschen aus verschiedenen Kulturen zusammenkamen.",
                cleanedText = "In der Stadtmitte fand ein buntes Festival statt, bei dem Menschen aus verschiedenen Kulturen zusammenkamen.",
                state = CheckState.Done,
                isFavorite = false,
                result = CheckResult(
                    dbId = 3,
                    requestDbId = 3,
                    veracityLabel = "Echt",
                    veracityScore = 0.92,
                    explanation = "Die vorliegenden Informationen sind authentisch und zuverlässig.",
                    checkTimestamp = "2023-11-22#10:17:17.032124"
                )
            )
        )
    }
}