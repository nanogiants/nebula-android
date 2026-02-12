package de.unisiegen.nebula

import android.app.Application
import de.nanogiants.nebula.shared.database.CheckRepository
import de.nanogiants.nebula.shared.di.appModule
import de.nanogiants.nebula.shared.process.CheckPipeline
import de.unisiegen.nebula.Constants.PREFERENCES
import de.unisiegen.nebula.controller.PreferenceController
import de.unisiegen.nebula.controller.PreferenceControllerImpl
import de.unisiegen.nebula.ui.screens.checkDetails.CheckDetailsViewModel
import de.unisiegen.nebula.ui.screens.checkRequestsList.CheckRequestsListViewModel
import de.unisiegen.nebula.ui.screens.onboarding.OnboardingViewModel
import de.unisiegen.nebula.ui.screens.pendingCheckRequest.PendingCheckRequestViewModel
import de.unisiegen.nebula.ui.screens.start.StartScreenViewModel
import de.unisiegen.nebula.ui.screens.veracityDetails.VeracityDetailsViewModel
import de.unisiegen.nebula.ui.settings.SettingsViewModel
import de.unisiegen.nebula.utils.CheckRepoController
import de.unisiegen.nebula.utils.CheckRepoControllerImpl
import de.unisiegen.nebula.utils.DemoModeDataUtil
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.MainScope
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module

class NebulaApplication : Application() {
    companion object {
        lateinit var instance: NebulaApplication
            private set

        private const val appScope = "appScope"
    }

    private val androidModule = module {
        // Android-specific dependencies
        single { getSharedPreferences(PREFERENCES, MODE_PRIVATE) }
        single<PreferenceController> { PreferenceControllerImpl(get()) }
        single { DemoModeDataUtil() }
        single<CheckRepoController> { CheckRepoControllerImpl(get(), get<CheckRepository>(), get<DemoModeDataUtil>()) }
        single(named(appScope)) { MainScope() } // scope that runs as long as this application

        viewModel { OnboardingViewModel(get()) }
        viewModel {
            StartScreenViewModel(
                get<CheckRepoController>(),
                get<CheckPipeline>(),
                get<CoroutineScope>(named(appScope))
            )
        }
        viewModel { CheckRequestsListViewModel(get<CheckRepoController>()) }
        viewModel { PendingCheckRequestViewModel(get<CheckRepoController>()) }
        viewModel { CheckDetailsViewModel(get<CheckRepoController>()) }
        viewModel { VeracityDetailsViewModel(get<CheckRepoController>()) }
        viewModel {
            SettingsViewModel(
                get(),
                get<PreferenceController>(),
                get<DemoModeDataUtil>(),
                get<CheckRepoController>()
            )
        }
    }

    override fun onCreate() {
        super.onCreate()

        instance = this

        startKoin {
            androidContext(this@NebulaApplication)
            modules(appModule() + androidModule)
        }
    }
}