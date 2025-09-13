package com.alexd.dailypulsemultiplatform.di

import com.alexd.dailypulsemultiplatform.acticles.ArticlesUseCase
import com.alexd.dailypulsemultiplatform.acticles.ArticlesViewModel
import com.alexd.dailypulsemultiplatform.acticles.ArticlesDataSource
import com.alexd.dailypulsemultiplatform.service.ArticlesService
import com.alexd.dailypulsemultiplatform.ArticlesRepository
import org.koin.dsl.module

val articleModule = module {

    single<ArticlesService> {
        ArticlesService(get())
    }

    single<ArticlesUseCase> {
        ArticlesUseCase(get())
    }

    single<ArticlesViewModel> {
        ArticlesViewModel(get())
    }

    single<ArticlesDataSource> {
        ArticlesDataSource(get())
    }

    single<ArticlesRepository> {
        ArticlesRepository(get(), get())
    }
}