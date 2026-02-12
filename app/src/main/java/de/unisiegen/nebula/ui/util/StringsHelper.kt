package de.unisiegen.nebula.ui.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import de.nanogiants.nebula.shared.util.StringResourceFormatterImpl
import dev.icerock.moko.resources.StringResource
import dev.icerock.moko.resources.desc.ResourceFormattedStringDesc

@Composable
fun stringResource(id: StringResource): String {
    return StringResourceFormatterImpl(LocalContext.current).getString(id)
}

@Composable
fun stringResource(id: StringResource, vararg args: String): String {
    return StringResourceFormatterImpl(LocalContext.current).getString(id, args.toList())
}

@Composable
fun stringResource(formattedDesc: ResourceFormattedStringDesc): String {
    return StringResourceFormatterImpl(LocalContext.current).getString(
        formattedDesc.stringRes,
        formattedDesc.args.map { it.toString() }
    )
}