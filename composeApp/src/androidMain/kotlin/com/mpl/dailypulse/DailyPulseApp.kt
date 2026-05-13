package com.mpl.dailypulse

import android.app.Application
import com.mpl.dailypulse.di.databaseModule
import com.mpl.dailypulse.di.sharedKoinModule
import com.mpl.dailypulse.di.viewmodelsModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class DailyPulseApp: Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin()
    }

    private fun initKoin() {
        val modules = sharedKoinModule + viewmodelsModule + databaseModule

        startKoin {
            androidContext(this@DailyPulseApp)
            modules(modules)
        }
    }
}