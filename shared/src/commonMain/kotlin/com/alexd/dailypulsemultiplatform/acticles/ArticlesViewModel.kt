package com.alexd.dailypulsemultiplatform.acticles

import com.alexd.dailypulsemultiplatform.BaseViewModel
import com.alexd.dailypulsemultiplatform.service.ArticlesService
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

class ArticlesViewModel: BaseViewModel() {

    private val articlesState: MutableStateFlow<ArticlesState> = MutableStateFlow(ArticlesState(loading = true))

    private val articlesUseCase: ArticlesUseCase

    val articlesStateFlow: StateFlow<ArticlesState> get() = articlesState

    init {
        var httpClient = HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                })
            }
        }
        var service = ArticlesService(httpClient)
        articlesUseCase = ArticlesUseCase(service)
        getArticles()
    }

    private fun getArticles() {
        scope.launch {
            val fetchedArticles = articlesUseCase.getArticles()

            articlesState.emit(ArticlesState(articles = fetchedArticles))
        }
    }
}