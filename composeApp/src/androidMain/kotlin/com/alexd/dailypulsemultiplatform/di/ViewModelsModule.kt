package com.alexd.dailypulsemultiplatform.di

import com.alexd.dailypulsemultiplatform.acticles.ArticlesViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelsModule = module {
    viewModel {
        ArticlesViewModel(get())
    }
}