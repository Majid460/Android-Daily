package be.business.newsapp.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import be.business.newsapp.data.news.InMemoryNewsRepository
import be.business.newsapp.domain.usecase.ObserveArticlesUseCase
import be.business.newsapp.domain.usecase.RefreshArticlesUseCase
import be.business.newsapp.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val observeArticles: ObserveArticlesUseCase = ObserveArticlesUseCase(
        InMemoryNewsRepository
    ),
    private val refreshArticles: RefreshArticlesUseCase = RefreshArticlesUseCase(InMemoryNewsRepository),
    private val toggleFavorite: ToggleFavoriteUseCase = ToggleFavoriteUseCase(InMemoryNewsRepository),
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        observeFeed()
        onIntent(HomeIntent.Refresh)
    }

    fun onIntent(intent: HomeIntent) {
        when (intent) {
            HomeIntent.Refresh -> refresh()
            is HomeIntent.ToggleFavorite -> {
                viewModelScope.launch {
                    toggleFavorite(intent.articleId)
                }
            }
        }
    }

    private fun observeFeed() {
        viewModelScope.launch {
            observeArticles()
                .catch { throwable ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = throwable.message ?: "Unable to load feed"
                        )
                    }
                }
                .collect { articles ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            articles = articles,
                            errorMessage = null
                        )
                    }
                }
        }
    }

    private fun refresh() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            runCatching { refreshArticles() }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = throwable.message ?: "Refresh failed"
                        )
                    }
                }
        }
    }
}
