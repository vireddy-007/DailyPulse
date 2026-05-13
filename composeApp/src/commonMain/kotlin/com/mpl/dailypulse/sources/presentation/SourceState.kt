package com.mpl.dailypulse.sources.presentation

import com.mpl.dailypulse.sources.domain.SourceData

data class SourceState(
    val loading: Boolean = false,
    val sourceList: List<SourceData> = listOf(),
    val error: String? = null
)