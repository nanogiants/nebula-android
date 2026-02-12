package de.unisiegen.nebula.extension

import de.nanogiants.nebula.shared.model.AnimationAsset

fun AnimationAsset.resId(isDarkTheme: Boolean) = getResource(isDarkTheme).rawResId