package be.business.newsapp.domain.usecase

import be.business.newsapp.core.model.NewsArticle
import be.business.newsapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow

class ObserveArticlesUseCase(
    private val repository: be.business.newsapp.domain.repository.NewsRepository,
) {
    operator fun invoke(): Flow<List<be.business.newsapp.core.model.NewsArticle>> = repository.observeArticles()
}
