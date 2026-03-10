package be.business.newsapp.domain.repository

import be.business.newsapp.core.model.NewsArticle
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    fun observeArticles(): Flow<List<be.business.newsapp.core.model.NewsArticle>>
    suspend fun refresh()
    suspend fun toggleFavorite(articleId: String)
}
