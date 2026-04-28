package service.mattwithersconsult.app.di

import service.mattwithersconsult.app.data.repository.BookingRepository
import service.mattwithersconsult.app.data.repository.TMWRSOnboardingRepo
import service.mattwithersconsult.app.data.repository.ServiceRepository
import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        TMWRSOnboardingRepo(
            tmwrsOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { ServiceRepository() }

    single{
        BookingRepository(
            bookingDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}