package com.mpl.dailypulse.sources.domain

import kotlinx.serialization.SerialName

data class SourceData(
    val id: String,
    val name: String,
    val description: String,
    val url: String,
)