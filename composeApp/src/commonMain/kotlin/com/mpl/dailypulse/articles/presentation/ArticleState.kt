package com.mpl.dailypulse.articles.presentation

import com.mpl.dailypulse.articles.domain.Article

data class ArticleState (
    val loading: Boolean = false,
    val articles: List<Article> = listOf(),
    val error: String? = null
)