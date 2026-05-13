package com.mpl.dailypulse.sources.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class SourceService(private val httpClient: HttpClient) {
    private val apiKey = "28214d67c7124e9aa99f5e6b04f33708"

    suspend fun getSources(): List<Sources> {
        val response: SourcesResponse = httpClient.get(
            "https://newsapi.org/v2/top-headlines/sources" +
                    "?apiKey=$apiKey"
        ).body()

        return response.sourcesList
    }
}