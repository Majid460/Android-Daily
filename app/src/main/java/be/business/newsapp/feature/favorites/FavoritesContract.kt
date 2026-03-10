package be.business.newsapp.feature.favorites

import be.business.newsapp.core.model.NewsArticle

data class FavoritesUiState(
    val isLoading: Boolean = true,
    val favorites: List<be.business.newsapp.core.model.NewsArticle> = emptyList(),
)

sealed interface FavoritesIntent {
    data class RemoveFavorite(val articleId: String) : FavoritesIntent
}
