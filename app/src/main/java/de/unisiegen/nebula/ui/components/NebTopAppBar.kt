package de.unisiegen.nebula.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import de.nanogiants.nebula.shared.SharedRes
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.toColor
import de.unisiegen.nebula.ui.util.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NebTopAppBar(
    title: @Composable () -> Unit = {},
    onBackClick: () -> Unit,
    navigationIcon: @Composable () -> Unit = {
        IconButton(onClick = onBackClick) {
            Icon(
                Icons.AutoMirrored.Rounded.ArrowBack,
                contentDescription = stringResource(SharedRes.strings.action_back)
            )
        }
    },
) {
    CenterAlignedTopAppBar(
        title = title,
        navigationIcon = navigationIcon,
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors().copy(
            containerColor = AppTheme.colors.surfaceBackgroundColorPrimary.toColor(),
        )
    )
}
