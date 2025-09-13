package com.alexd.dailypulsemultiplatform

import android.app.Application
import com.alexd.dailypulsemultiplatform.di.sharedKoinModule
import com.alexd.dailypulsemultiplatform.di.viewModelsModule
import com.alexd.dailypulsemultiplatform.di.databaseModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class DailyPulseApp: Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin()
    }

    private fun initKoin() {
        val modules = sharedKoinModule + viewModelsModule + databaseModule

        startKoin {
            androidContext(this@DailyPulseApp)
            modules(modules)
        }
    }
}