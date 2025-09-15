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

    public fun getArticles(forceFetch: Boolean = false) {
        scope.launch {
            articlesState.emit(ArticlesState(loading = true, articles = articlesState.value.articles))
            val fetchedArticles = articlesUseCase.getArticles(forceFetch)

            articlesState.emit(ArticlesState(articles = fetchedArticles))
        }
    }
}