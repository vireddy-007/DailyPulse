package com.mpl.dailypulse.articles.domain

import com.mpl.dailypulse.articles.data.ArticleRaw
import com.mpl.dailypulse.articles.data.ArticleRespository
import kotlinx.datetime.TimeZone
import kotlinx.datetime.daysUntil
import kotlinx.datetime.toLocalDateTime
import kotlinx.datetime.todayIn
import kotlin.math.abs
import kotlin.time.Clock
import kotlin.time.Instant

class ArticlesUsecase(private val repo: ArticleRespository) {

    suspend fun getArticles(fetchArticles: Boolean): List<Article> {
        val articleRaw = repo.getArticles(fetchArticles)

        return mapArticles(articleRaw)
    }

    private fun mapArticles(articleRaw: List<ArticleRaw>): List<Article> = articleRaw.map {
        Article(
            title = it.title,
            description = it.description ?: "Click to find out more",
            date = daysAgoString(it.date),
            imageUrl = it.imageUrl ?: "https://picsum.photos/800/400?random=3"
        )
    }

    private fun daysAgoString(date: String): String {
        val today = Clock.System.todayIn(TimeZone.Companion.currentSystemDefault())
        val days = today.daysUntil(
            Instant.Companion.parse(date).toLocalDateTime(TimeZone.Companion.currentSystemDefault()).date
        )

        val result = when {
            abs(days) > 1 -> "${abs(days)} days ago"
            abs(days) == 1 -> "Yesterday"
            else -> "Today"
        }

        return result
    }
}