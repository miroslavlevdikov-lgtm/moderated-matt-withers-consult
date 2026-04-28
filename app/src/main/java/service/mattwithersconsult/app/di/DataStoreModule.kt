package service.mattwithersconsult.app.di

import service.mattwithersconsult.app.data.datastore.TMWRSOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { TMWRSOnboardingPrefs(androidContext()) }
}