package de.unisiegen.nebula.ui.screens.tutorial

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import de.unisiegen.nebula.ui.theme.ColorPalette

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TutorialBottomSheet(
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )
    
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = ColorPalette.GreyBackground,
        modifier = modifier.windowInsetsPadding(WindowInsets.statusBars)
    ) {
        TutorialScreen(
            onBackToHome = onDismiss
        )
    }
}
