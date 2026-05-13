package com.mpl.dailypulse.di

import com.mpl.dailypulse.articles.presentation.ArticlesViewmodel
import com.mpl.dailypulse.sources.presentation.SourceViewmodel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewmodelsModule = module {
    viewModel { ArticlesViewmodel(get()) }
    viewModel { SourceViewmodel(get()) }
}