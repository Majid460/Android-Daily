package be.business.newsapp.feature.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import be.business.newsapp.core.model.NewsArticle
import be.business.newsapp.data.news.InMemoryNewsRepository
import be.business.newsapp.domain.usecase.ObserveArticlesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ArticleDetailUiState(
    val article: be.business.newsapp.core.model.NewsArticle? = null,
    val isLoading: Boolean = true,
)

class ArticleDetailViewModel(
    private val observeArticles: be.business.newsapp.domain.usecase.ObserveArticlesUseCase = _root_ide_package_.be.business.newsapp.domain.usecase.ObserveArticlesUseCase(
        _root_ide_package_.be.business.newsapp.data.news.InMemoryNewsRepository
    ),
) : ViewModel() {

    private val _uiState = MutableStateFlow(_root_ide_package_.be.business.newsapp.feature.detail.ArticleDetailUiState())
    val uiState: StateFlow<be.business.newsapp.feature.detail.ArticleDetailUiState> = _uiState.asStateFlow()

    fun load(articleId: String) {
        viewModelScope.launch {
            observeArticles().collect { articles ->
                _uiState.update {
                    it.copy(
                        article = articles.firstOrNull { article -> article.id == articleId },
                        isLoading = false
                    )
                }
            }
        }
    }
}
