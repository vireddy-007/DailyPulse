package com.mpl.dailypulse.articles.data

import com.mpl.dailypulse.articles.data.ArticleService

class ArticleRespository(
    private val dataSource: ArticlesDataSource,
    private val service: ArticleService
) {
    suspend fun getArticles(forcefetch: Boolean): List<ArticleRaw> {
        if(forcefetch) {
            dataSource.clearArticles()
            return fetchArticles()
        }

        val articlesDb = dataSource.getAllArticles()

        println("Got ${articlesDb.size} from the database!!")

        if(articlesDb.isEmpty()) {
            return fetchArticles()
        }

        return articlesDb
    }

    private suspend fun fetchArticles(): List<ArticleRaw> {
        val fetchedArticles = service.getRawArticles()
        dataSource.insertArticles(fetchedArticles)
        return fetchedArticles
    }
}