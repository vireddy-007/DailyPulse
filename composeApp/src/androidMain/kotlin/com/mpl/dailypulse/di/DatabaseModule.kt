package com.mpl.dailypulse.di

import app.cash.sqldelight.db.SqlDriver
import com.mpl.dailypulse.db.DailyPulseDatabase
import com.mpl.dailypulse.db.DatabaseDriverFactory
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val databaseModule = module {

    single<SqlDriver> { DatabaseDriverFactory(androidContext()).createDriver() }
    single<DailyPulseDatabase> { DailyPulseDatabase(get()) }
}