package be.business.newsapp.navigation

import androidx.navigation3.runtime.NavKey
import be.business.learning.shared.TopicCategory
import kotlinx.serialization.Serializable

sealed interface AppDestination : NavKey {
    val label: String
}

@Serializable
data object HomeRoute : AppDestination {
    override val label: String = "Home"
}

@Serializable
data object FavoritesRoute : AppDestination {
    override val label: String = "Favorites"
}

@Serializable
data object ProfileRoute : AppDestination {
    override val label: String = "Profile"
}

@Serializable
data object ComposeBasicsRoute : AppDestination {
    override val label: String = "Compose Basics Demo"
}

@Serializable
data class ConceptsRoute(
    val categoryName: String,
) : AppDestination {
    override val label: String
        get() = when (categoryName) {
            TopicCategory.COROUTINES.name -> "Coroutines Concepts"
            TopicCategory.COMPOSE.name -> "Compose Concepts"
            else -> "Android Concepts"
        }
}

@Serializable
data object PracticeLabRoute : AppDestination {
    override val label: String = "Practice Lab"
}

@Serializable
data class ArticleDetailRoute(
    val articleId: String,
) : AppDestination {
    override val label: String = "Article Details"
}

val drawerDestinations = listOf<AppDestination>(
    HomeRoute,
    FavoritesRoute,
    ProfileRoute,
    ComposeBasicsRoute,
    ConceptsRoute(TopicCategory.ANDROID.name),
    ConceptsRoute(TopicCategory.COROUTINES.name),
    ConceptsRoute(TopicCategory.COMPOSE.name),
    PracticeLabRoute,
)
