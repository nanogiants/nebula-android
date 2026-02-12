package de.unisiegen.nebula.ui.screens.nebulaInfo

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import de.unisiegen.nebula.navigation.NavActions
import de.unisiegen.nebula.ui.components.NebScaffold
import de.unisiegen.nebula.ui.components.NebTopAppBar

@Composable
fun NebulaInfoRoute(
    actions: NavActions
) {
    NebScaffold(
        topBar = {
            NebTopAppBar(onBackClick = actions.back)
        }
    ) { innerPadding ->
        NebulaInfoScreen(
            modifier = Modifier.padding(innerPadding)
        )
    }
}
