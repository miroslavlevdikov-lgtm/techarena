package com.techarena.hub.di

import com.techarena.hub.ui.viewmodel.TCHARAppViewModel
import com.techarena.hub.ui.viewmodel.TCHARCartViewModel
import com.techarena.hub.ui.viewmodel.TCHARCheckoutViewModel
import com.techarena.hub.ui.viewmodel.TCHAROnboardingViewModel
import com.techarena.hub.ui.viewmodel.TCHAROrderViewModel
import com.techarena.hub.ui.viewmodel.TCHARProductDetailsViewModel
import com.techarena.hub.ui.viewmodel.TCHARProductViewModel
import com.techarena.hub.ui.viewmodel.TCHARSplashViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        TCHARAppViewModel(
            cartRepository = get()
        )
    }

    viewModel {
        TCHARSplashViewModel(
            onboardingRepository = get()
        )
    }

    viewModel {
        TCHAROnboardingViewModel(
            onboardingRepository = get()
        )
    }

    viewModel {
        TCHARProductViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        TCHARProductDetailsViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        TCHARCheckoutViewModel(
            cartRepository = get(),
            productRepository = get(),
            orderRepository = get(),
        )
    }

    viewModel {
        TCHARCartViewModel(
            cartRepository = get(),
            productRepository = get(),
        )
    }

    viewModel {
        TCHAROrderViewModel(
            orderRepository = get(),
        )
    }
}