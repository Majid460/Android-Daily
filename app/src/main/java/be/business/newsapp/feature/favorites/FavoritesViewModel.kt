package be.business.newsapp.feature.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import be.business.newsapp.data.news.InMemoryNewsRepository
import be.business.newsapp.domain.usecase.ObserveArticlesUseCase
import be.business.newsapp.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FavoritesViewModel(
    private val observeArticles: be.business.newsapp.domain.usecase.ObserveArticlesUseCase = _root_ide_package_.be.business.newsapp.domain.usecase.ObserveArticlesUseCase(
        _root_ide_package_.be.business.newsapp.data.news.InMemoryNewsRepository
    ),
    private val toggleFavorite: be.business.newsapp.domain.usecase.ToggleFavoriteUseCase = _root_ide_package_.be.business.newsapp.domain.usecase.ToggleFavoriteUseCase(
        _root_ide_package_.be.business.newsapp.data.news.InMemoryNewsRepository
    ),
) : ViewModel() {

    private val _uiState = MutableStateFlow(_root_ide_package_.be.business.newsapp.feature.favorites.FavoritesUiState())
    val uiState: StateFlow<be.business.newsapp.feature.favorites.FavoritesUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            observeArticles().collect { articles ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        favorites = articles.filter { article -> article.isFavorite }
                    )
                }
            }
        }
    }

    fun onIntent(intent: be.business.newsapp.feature.favorites.FavoritesIntent) {
        when (intent) {
            is FavoritesIntent.RemoveFavorite -> {
                viewModelScope.launch {
                    toggleFavorite(intent.articleId)
                }
            }
        }
    }
}
