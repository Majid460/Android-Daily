package be.business.newsapp.data.news

import be.business.newsapp.core.model.NewsArticle
import be.business.newsapp.domain.repository.NewsRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object InMemoryNewsRepository : be.business.newsapp.domain.repository.NewsRepository {
    private val articles = MutableStateFlow(seedArticles())

    override fun observeArticles(): Flow<List<be.business.newsapp.core.model.NewsArticle>> = articles.asStateFlow()

    override suspend fun refresh() {
        delay(700)
        articles.update { current ->
            current.mapIndexed { index, article ->
                article.copy(
                    publishedLabel = if (index % 2 == 0) "Just updated" else article.publishedLabel
                )
            }
        }
    }

    override suspend fun toggleFavorite(articleId: String) {
        articles.update { current ->
            current.map { article ->
                if (article.id == articleId) {
                    article.copy(isFavorite = !article.isFavorite)
                } else {
                    article
                }
            }
        }
    }

    private fun seedArticles(): List<be.business.newsapp.core.model.NewsArticle> = listOf(
        _root_ide_package_.be.business.newsapp.core.model.NewsArticle(
            id = "1",
            title = "Compose 2026: Building calmer, faster Android UIs",
            summary = "A design-led walkthrough of how teams are using declarative UI, animation, and state to ship premium mobile experiences.",
            category = "Compose",
            readTimeMinutes = 6,
            author = "Maya Chen",
            publishedLabel = "3 min ago",
            isFeatured = true
        ),
        _root_ide_package_.be.business.newsapp.core.model.NewsArticle(
            id = "2",
            title = "Why structured concurrency still wins in large codebases",
            summary = "Coroutines, Flow, and lifecycle-aware work patterns that reduce leaks and make async code easier to reason about.",
            category = "Coroutines",
            readTimeMinutes = 8,
            author = "Daniel Park",
            publishedLabel = "12 min ago",
            isFeatured = true
        ),
        _root_ide_package_.be.business.newsapp.core.model.NewsArticle(
            id = "3",
            title = "Navigation drawer patterns that still feel modern",
            summary = "How to use drawers for app-level movement without making the interface feel heavy or outdated.",
            category = "UX",
            readTimeMinutes = 4,
            author = "Nina Costa",
            publishedLabel = "1 h ago",
            isFeatured = false
        ),
        _root_ide_package_.be.business.newsapp.core.model.NewsArticle(
            id = "4",
            title = "Material 3 gradients without visual noise",
            summary = "Practical guidance on introducing depth, polish, and motion while preserving legibility and hierarchy.",
            category = "Design",
            readTimeMinutes = 5,
            author = "Owen Reed",
            publishedLabel = "2 h ago",
            isFeatured = false
        ),
        _root_ide_package_.be.business.newsapp.core.model.NewsArticle(
            id = "5",
            title = "Feature-based architecture for portfolio Android apps",
            summary = "A simple path to cleaner modules, testable state, and sustainable UI growth without overengineering.",
            category = "Architecture",
            readTimeMinutes = 7,
            author = "Sara Vale",
            publishedLabel = "Today",
            isFeatured = false
        )
    )
}
