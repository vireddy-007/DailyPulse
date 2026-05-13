package com.mpl.dailypulse.articles.presentation

import com.mpl.dailypulse.BaseViewmodel
import com.mpl.dailypulse.articles.domain.ArticlesUsecase
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ArticlesViewmodel(
    private val useCase: ArticlesUsecase
): BaseViewmodel() {

    private val _articlesState: MutableStateFlow<ArticleState> = MutableStateFlow(
        ArticleState(
            loading = true
        )
    )

    val articleState: StateFlow<ArticleState> get() = _articlesState

    init {
        getArticles()
    }

    fun getArticles(fetchArticles: Boolean = false) {
        scope.launch {
            _articlesState.emit(
                ArticleState(
                    loading = true,
                    articles = _articlesState.value.articles
                )
            )

            delay(2000)

            val fetchArticles = useCase.getArticles(fetchArticles)

            _articlesState.emit(ArticleState(articles = fetchArticles))
        }
    }

    /*suspend fun fetchArticles() : List<Article> = mockArticles

    private val mockArticles = listOf(
        Article(
            title = "Exploring Android 15 Features",
            description = "A deep dive into the latest features introduced in Android 15 and how developers can leverage them.",
            date = "2026-04-01",
            imageUrl = "https://picsum.photos/800/400?random=1"
        ),
        Article(
            title = "Mastering RecyclerView in Android",
            description = "Learn advanced techniques to optimize RecyclerView performance and UI rendering.",
            date = "2026-03-28",
            imageUrl = "https://picsum.photos/800/400?random=2"
        ),
        Article(
            title = "Kotlin Coroutines Simplified",
            description = "Understand how to use coroutines for asynchronous programming in Android apps.",
            date = "2026-03-25",
            imageUrl = "https://picsum.photos/800/400?random=3"
        ),
        Article(
            title = "Jetpack Compose Basics",
            description = "An introduction to building modern UI using Jetpack Compose.",
            date = "2026-03-20",
            imageUrl = "https://picsum.photos/800/400?random=4"
        ),
        Article(
            title = "Dependency Injection with Dagger",
            description = "A guide to implementing dependency injection in Android using Dagger.",
            date = "2026-03-18",
            imageUrl = "https://picsum.photos/800/400?random=5"
        ),
    )*/
}