package com.mpl.dailypulse.sources.data

import com.mpl.dailypulse.articles.data.ArticleRaw

class SourcesRepository(
    private val sourceService: SourceService,
    private val sourcesDataSource: SourcesDataSource
) {
    suspend fun getSources(forcefetch: Boolean): List<Sources> {
        if(forcefetch) {
            sourcesDataSource.clearAllSources()
            return fetchSources()
        }

        val sourcesDb = sourcesDataSource.getAllSources()

        println("Got ${sourcesDb.size} from the database!!")

        if(sourcesDb.isEmpty()) {
            return fetchSources()
        }

        return sourcesDb
    }

    private suspend fun fetchSources(): List<Sources> {
        val fetchedSources = sourceService.getSources()
        sourcesDataSource.insertSources(fetchedSources)
        return fetchedSources
    }
}