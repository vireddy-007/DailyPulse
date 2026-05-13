package com.mpl.dailypulse.articles.di

import com.mpl.dailypulse.articles.data.ArticleRespository
import com.mpl.dailypulse.articles.data.ArticleService
import com.mpl.dailypulse.articles.data.ArticlesDataSource
import com.mpl.dailypulse.articles.domain.ArticlesUsecase
import com.mpl.dailypulse.articles.presentation.ArticlesViewmodel
import org.koin.dsl.module

val articlesModule = module {

    single<ArticleService> { ArticleService(get()) }
    single<ArticlesUsecase> { ArticlesUsecase(get()) }
    single<ArticlesViewmodel> { ArticlesViewmodel(get()) }
    single<ArticlesDataSource> { ArticlesDataSource(get()) }
    single<ArticleRespository> { ArticleRespository(get(), get()) }
}