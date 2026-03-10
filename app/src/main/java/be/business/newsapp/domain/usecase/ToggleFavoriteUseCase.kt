package be.business.newsapp.domain.usecase

import be.business.newsapp.domain.repository.NewsRepository

class ToggleFavoriteUseCase(
    private val repository: be.business.newsapp.domain.repository.NewsRepository,
) {
    suspend operator fun invoke(articleId: String) = repository.toggleFavorite(articleId)
}
