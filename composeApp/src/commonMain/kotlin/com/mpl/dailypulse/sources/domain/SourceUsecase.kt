package com.mpl.dailypulse.sources.domain

import com.mpl.dailypulse.sources.data.Sources
import com.mpl.dailypulse.sources.data.SourcesRepository

class SourceUsecase(
    private val sourcesRepository: SourcesRepository
) {
    suspend fun getSource(fetchSources: Boolean): List<SourceData> {
        val articleRaw = sourcesRepository.getSources(fetchSources)

        return mapSources(articleRaw)
    }

    private fun mapSources(sourceList: List<Sources>): List<SourceData> = sourceList.map {
        SourceData(
            id = it.id,
            name = it.name,
            description = it.description,
            url = it.url
        )
    }
}