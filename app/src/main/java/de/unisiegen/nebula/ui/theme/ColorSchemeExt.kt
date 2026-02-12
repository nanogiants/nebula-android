package de.unisiegen.nebula.ui.theme

import androidx.annotation.ColorRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.colorResource
import dev.icerock.moko.resources.ColorResource

@Composable
fun ColorResource.toColor() = colorResource(resourceId)