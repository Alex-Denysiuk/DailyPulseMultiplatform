package com.alexd.dailypulsemultiplatform.acticles

import com.alexd.dailypulsemultiplatform.service.ArticlesService

class ArticlesUseCase(private val service: ArticlesService) {

    suspend fun getArticles(): List<Article> {
        val articles = service.fetchArticles()
        return mapArticles(articles)
    }

    private fun mapArticles(articles: List<ArticleRaw>): List<Article> =  articles.map { raw ->
        Article(raw.title,
            raw.descriptionText ?: "Click to find out more",
            raw.date,
            raw.imageUrl ?: "")
    }
}