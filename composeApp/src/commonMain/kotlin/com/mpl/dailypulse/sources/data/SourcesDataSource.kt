package com.mpl.dailypulse.sources.data

import com.mpl.dailypulse.db.DailyPulseDatabase

class SourcesDataSource (
    private val database: DailyPulseDatabase
) {
    fun getAllSources(): List<Sources> =
        database.dailyPulseDatabaseQueries.selectAllSources(::mapToSource).executeAsList()

    fun insertSources(sources: List<Sources>) {
        database.dailyPulseDatabaseQueries.transaction {
            sources.forEach { source ->
                database.dailyPulseDatabaseQueries.insertSource(
                    source.id,
                    source.name,
                    source.description,
                    source.url
                )
            }
        }
    }

    fun clearAllSources() =
        database.dailyPulseDatabaseQueries.removeAllSources()

    private fun mapToSource(id: String, name: String, desc: String, url: String): Sources =
        Sources(id, name, desc, url)
}