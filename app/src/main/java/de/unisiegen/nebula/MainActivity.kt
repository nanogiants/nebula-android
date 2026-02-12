package de.unisiegen.nebula

import android.app.UiModeManager
import android.content.Context
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.remember
import androidx.navigation.compose.rememberNavController
import de.nanogiants.nebula.shared.settings.SettingsRepository
import de.unisiegen.nebula.navigation.Destination
import de.unisiegen.nebula.navigation.NavActions
import de.unisiegen.nebula.navigation.NavGraph
import de.unisiegen.nebula.ui.theme.AppTheme
import org.koin.android.ext.android.inject

class MainActivity : AppCompatActivity() {
    private val settingsRepository by inject<SettingsRepository>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //This should be removed when dark mode colors are added
        val uiModeManager = applicationContext.getSystemService(Context.UI_MODE_SERVICE) as UiModeManager
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            uiModeManager.setApplicationNightMode(UiModeManager.MODE_NIGHT_NO)
        }

        setContent {
            val navController = rememberNavController()
            val actions = remember(navController) {
                NavActions(navController)
            }

            enableEdgeToEdge(
                statusBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.BLACK),
                navigationBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT)
            )

            AppTheme {
                // Refactor into viewModel to get startDestination dynamically
                val startDestination = if (settingsRepository.getHasSeenOnboarding()) {
                    Destination.Home
                } else {
                    Destination.Onboarding
                }

                NavGraph(navController, actions, startDestination)
            }
        }
    }
}