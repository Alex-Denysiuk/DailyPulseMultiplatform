package com.alexd.dailypulsemultiplatform.acticles

import com.alexd.dailypulsemultiplatform.BaseViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ArticlesViewModel(
    private val articlesUseCase: ArticlesUseCase
): BaseViewModel() {

    private val articlesState: MutableStateFlow<ArticlesState> = MutableStateFlow(ArticlesState(loading = true))

    val articlesStateFlow: StateFlow<ArticlesState> get() = articlesState

    init {
        getArticles()
    }

    private fun getArticles() {
        scope.launch {
            val fetchedArticles = articlesUseCase.getArticles()

            articlesState.emit(ArticlesState(articles = fetchedArticles))
        }
    }
}