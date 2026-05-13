package com.mpl.dailypulse.articles.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class ArticleService(private val httpClient: HttpClient) {
    private val country = "us"
    private val category = "business"
    private val apiKey = "28214d67c7124e9aa99f5e6b04f33708"

    suspend fun getRawArticles(): List<ArticleRaw> {
        val response: ArticlesResponse = httpClient.get(
            "https://newsapi.org/v2/top-headlines" +
                    "?country=$country&category=$category&apiKey=$apiKey"
        ).body()

        return response.articles
    }
}