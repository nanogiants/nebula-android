package de.unisiegen.nebula.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import de.nanogiants.nebula.shared.SharedRes
import de.nanogiants.nebula.shared.util.StringResourceFormatter
import de.nanogiants.nebula.shared.util.StringResourceFormatterImpl
import org.koin.compose.KoinApplication
import org.koin.dsl.module
import org.koin.mp.KoinPlatformTools

object AppTheme {
    val colors: SharedRes.colors
        get() = SharedRes.colors

    val shapes: Shapes
        @Composable
        get() = MaterialTheme.shapes

    val typography: Typography
        @Composable
        get() = MaterialTheme.typography
}

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    WrapWithKoinForPreview {
        MaterialTheme(content = content)
    }
}

@Composable
private fun WrapWithKoinForPreview(content: @Composable () -> Unit) {
    val isPreview = LocalInspectionMode.current
    if (isPreview && KoinPlatformTools.defaultContext().getOrNull() == null) {
        val context = LocalContext.current

        KoinApplication(
            application = {
                modules(
                    module {
                        single<StringResourceFormatter> { StringResourceFormatterImpl(context) }
                    }
                )
            },
            content = content
        )
    } else {
        content()
    }
}