package com.techarena.hub.di

import com.techarena.hub.data.repository.TCHARCartRepository
import com.techarena.hub.data.repository.TCHAROnboardingRepository
import com.techarena.hub.data.repository.TCHAROrderRepository
import com.techarena.hub.data.repository.TCHARProductRepository

import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        TCHAROnboardingRepository(
            onboardingDataStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { TCHARProductRepository() }

    single {
        TCHARCartRepository(
            cartItemDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single {
        TCHAROrderRepository(
            orderDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}