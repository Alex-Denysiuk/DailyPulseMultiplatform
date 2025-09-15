package com.alexd.dailypulsemultiplatform.di

import app.cash.sqldelight.db.SqlDriver
import com.alexd.dailypulsemultiplatform.db.DatabaseDriverFactory
import org.koin.dsl.module
import alexd.dailypulsemultiplatform.db.DailyPulseDatabase

val databaseModule = module {

    single<SqlDriver> { DatabaseDriverFactory().createDriver() }

    single<DailyPulseDatabase> { DailyPulseDatabase(get()) }
}