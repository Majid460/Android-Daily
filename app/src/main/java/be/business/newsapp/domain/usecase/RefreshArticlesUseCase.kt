package be.business.newsapp.domain.usecase

import be.business.newsapp.domain.repository.NewsRepository

class RefreshArticlesUseCase(
    private val repository: be.business.newsapp.domain.repository.NewsRepository,
) {
    suspend operator fun invoke() = repository.refresh()
}
