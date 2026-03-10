package be.business.newsapp.feature.favorites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import be.business.newsapp.feature.common.ArticleCard
import be.business.newsapp.feature.common.EmptyStateCard
import be.business.newsapp.feature.common.SectionHeader

@Composable
fun FavoritesRoute(
    modifier: Modifier = Modifier,
    viewModel: be.business.newsapp.feature.favorites.FavoritesViewModel = viewModel(),
    onOpenArticle: (String) -> Unit = {},
) {
    val state by viewModel.uiState.collectAsState()
    _root_ide_package_.be.business.newsapp.feature.favorites.FavoritesScreen(
        state = state,
        onToggleFavorite = { id ->
            viewModel.onIntent(
                _root_ide_package_.be.business.newsapp.feature.favorites.FavoritesIntent.RemoveFavorite(
                    id
                )
            )
        },
        onOpenArticle = onOpenArticle,
        modifier = modifier
    )
}

@Composable
fun FavoritesScreen(
    state: be.business.newsapp.feature.favorites.FavoritesUiState,
    onToggleFavorite: (String) -> Unit,
    onOpenArticle: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            _root_ide_package_.be.business.newsapp.feature.common.SectionHeader(
                title = "Favorites",
                subtitle = "Articles saved for quick reference while you explore the app."
            )
        }

        when {
            state.isLoading -> {
                item { CircularProgressIndicator() }
            }

            state.favorites.isEmpty() -> {
                item {
                    _root_ide_package_.be.business.newsapp.feature.common.EmptyStateCard(
                        title = "No favorites yet",
                        body = "Tap the heart icon on any article from Home to save it here."
                    )
                }
            }

            else -> {
                items(state.favorites, key = { it.id }) { article ->
                    _root_ide_package_.be.business.newsapp.feature.common.ArticleCard(
                        article = article,
                        onToggleFavorite = { onToggleFavorite(article.id) },
                        onOpenArticle = { onOpenArticle(article.id) }
                    )
                }
            }
        }
    }
}
