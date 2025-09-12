package com.alexd.dailypulsemultiplatform.di

import com.alexd.dailypulsemultiplatform.acticles.ArticlesUseCase
import com.alexd.dailypulsemultiplatform.acticles.ArticlesViewModel
import com.alexd.dailypulsemultiplatform.service.ArticlesService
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
}