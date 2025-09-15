package com.alexd.dailypulsemultiplatform.acticles

import kotlinx.datetime.*
import kotlin.math.abs
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant
import com.alexd.dailypulsemultiplatform.ArticlesRepository

class ArticlesUseCase(private val repo: ArticlesRepository) {

    suspend fun getArticles(forceFetch: Boolean): List<Article> {
        val articles = repo.getArticles(forceFetch)
        return mapArticles(articles)
    }

    private fun mapArticles(articles: List<ArticleRaw>): List<Article> =  articles.map { raw ->
        Article(raw.title,
            raw.descriptionText ?: "Click to find out more",
            getDaysAgoString(raw.date),
            raw.imageUrl ?: "")
    }

    @OptIn(ExperimentalTime::class)
    private fun getDaysAgoString(date: String): String {
        val today = Clock.System.todayIn(TimeZone.currentSystemDefault())
        val days = today.daysUntil(
            Instant.parse(date).toLocalDateTime(TimeZone.currentSystemDefault()).date
        )
        val result = when {
            abs(days) > 1 -> "${abs(days)} days ago"
            abs(days) == 1 -> "Yesterday"
            else -> "Today"
        }

        return result
    }
}