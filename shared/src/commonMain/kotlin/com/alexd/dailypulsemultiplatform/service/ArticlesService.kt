package com.alexd.dailypulsemultiplatform.service

import com.alexd.dailypulsemultiplatform.acticles.Article
import com.alexd.dailypulsemultiplatform.acticles.ArticleRaw
import com.alexd.dailypulsemultiplatform.acticles.ArticlesResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class ArticlesService(private val httpClient: HttpClient) {

    private val country = "us"
    private val category = "business"
    private val apiKey= "129b0de6050a462eb8c3cac97222bf5d"

    suspend fun fetchArticles(): List<ArticleRaw> {
        val response: ArticlesResponse =
            httpClient
                .get("https://newsapi.org/v2/top-headlines?country=$country&category=$category&apiKey=$apiKey")
                .body()
        return response.articles
    }
}