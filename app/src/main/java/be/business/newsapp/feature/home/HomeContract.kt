package be.business.newsapp.feature.home

import be.business.newsapp.core.model.NewsArticle


data class HomeUiState(
    val isLoading: Boolean = true,
    val articles: List<NewsArticle> = emptyList(),
    val errorMessage: String? = null,
)

sealed interface HomeIntent {
    data object Refresh : HomeIntent
    data class ToggleFavorite(val articleId: String) : HomeIntent
}
