package be.business.newsapp.core.model

data class NewsArticle(
    val id: String,
    val title: String,
    val summary: String,
    val category: String,
    val readTimeMinutes: Int,
    val author: String,
    val publishedLabel: String,
    val isFeatured: Boolean,
    val isFavorite: Boolean = false,
)
