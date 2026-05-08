package com.techarena.hub

import android.app.Application
import com.techarena.hub.di.dataModule
import com.techarena.hub.di.dispatcherModule
import com.techarena.hub.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class TCHARApp : Application() {
    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@TCHARApp)
            modules(appModules)
        }
    }
}