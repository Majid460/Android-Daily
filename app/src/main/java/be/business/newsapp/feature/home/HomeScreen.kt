package be.business.newsapp.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import be.business.newsapp.feature.common.ArticleCard
import be.business.newsapp.feature.common.EmptyStateCard
import be.business.newsapp.feature.common.SectionHeader
import be.business.ui.theme.headerGradient

@Composable
fun HomeRoute(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel(),
    onOpenArticle: (String) -> Unit = {},
) {
    val state by viewModel.uiState.collectAsState()
    HomeScreen(
        state = state,
        onRefresh = { viewModel.onIntent(HomeIntent.Refresh) },
        onToggleFavorite = { id -> viewModel.onIntent(HomeIntent.ToggleFavorite(id)) },
        onOpenArticle = onOpenArticle,
        modifier = modifier
    )
}

@Composable
fun HomeScreen(
    state: HomeUiState,
    onRefresh: () -> Unit,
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
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .background(headerGradient(), RoundedCornerShape(32.dp))
                    .padding(24.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Daily Brief",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "A polished Compose news showcase with feature navigation, MVI-style state, loading states, and favorites.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White
                    )
                    Button(onClick = onRefresh) {
                        Text("Refresh feed")
                    }
                }
            }
        }

        item {
            SectionHeader(
                title = "Top stories",
                subtitle = "Modern Android patterns, design systems, and architecture stories."
            )
        }

        when {
            state.isLoading && state.articles.isEmpty() -> {
                item {
                    LoadingState()
                }
            }

            state.errorMessage != null && state.articles.isEmpty() -> {
                item {
                    EmptyStateCard(
                        title = "Something went wrong",
                        body = state.errorMessage
                    )
                }
            }

            state.articles.isEmpty() -> {
                item {
                    EmptyStateCard(
                        title = "No articles yet",
                        body = "The feed is empty right now. Pull refresh or seed the repository with more stories."
                    )
                }
            }

            else -> {
                items(state.articles, key = { it.id }) { article ->
                    ArticleCard(
                        article = article,
                        onToggleFavorite = { onToggleFavorite(article.id) },
                        onOpenArticle = { onOpenArticle(article.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun LoadingState() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .background(
                MaterialTheme.colorScheme.surfaceVariant,
                RoundedCornerShape(24.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}
