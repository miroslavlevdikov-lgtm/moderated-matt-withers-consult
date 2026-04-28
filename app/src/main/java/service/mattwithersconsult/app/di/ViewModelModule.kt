package service.mattwithersconsult.app.di

import service.mattwithersconsult.app.ui.viewmodel.BookingViewModel
import service.mattwithersconsult.app.ui.viewmodel.CheckoutViewModel
import service.mattwithersconsult.app.ui.viewmodel.TMWRSOnboardingVM
import service.mattwithersconsult.app.ui.viewmodel.ServiceDetailsViewModel
import service.mattwithersconsult.app.ui.viewmodel.ServiceViewModel
import service.mattwithersconsult.app.ui.viewmodel.TMWRSSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        TMWRSSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        TMWRSOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        ServiceViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        ServiceDetailsViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        BookingViewModel(
            bookingRepository = get(),
            serviceRepository = get(),
        )
    }

    viewModel {
        CheckoutViewModel(
            bookingRepository = get(),
        )
    }
}