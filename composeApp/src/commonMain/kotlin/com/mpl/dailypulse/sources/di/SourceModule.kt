package com.mpl.dailypulse.sources.di

import com.mpl.dailypulse.sources.data.SourceService
import com.mpl.dailypulse.sources.data.SourcesDataSource
import com.mpl.dailypulse.sources.data.SourcesRepository
import com.mpl.dailypulse.sources.domain.SourceUsecase
import com.mpl.dailypulse.sources.presentation.SourceViewmodel
import org.koin.dsl.module

val sourceModule = module {

    single<SourceService> { SourceService(get()) }
    single<SourceUsecase> { SourceUsecase(get()) }
    single<SourceViewmodel> { SourceViewmodel(get()) }
    single<SourcesDataSource> { SourcesDataSource(get()) }
    single<SourcesRepository> { SourcesRepository(get(), get()) }
}