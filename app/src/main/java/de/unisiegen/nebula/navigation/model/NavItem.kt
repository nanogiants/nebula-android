package de.unisiegen.nebula.navigation.model

import de.unisiegen.nebula.navigation.Destination


data class NavItem(val destination: Destination, val action: () -> Unit)