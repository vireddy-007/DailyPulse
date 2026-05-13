package com.mpl.dailypulse.di

import com.mpl.dailypulse.articles.di.articlesModule
import com.mpl.dailypulse.sources.di.sourceModule

val sharedKoinModule = listOf(
    articlesModule,
    networkModule,
    sourceModule
)