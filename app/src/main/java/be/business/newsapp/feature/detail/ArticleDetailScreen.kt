package be.business.newsapp.feature.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import be.business.newsapp.feature.common.EmptyStateCard
import be.business.ui.theme.articleGradient

@Composable
fun ArticleDetailRoute(
    articleId: String,
    modifier: Modifier = Modifier,
    viewModel: be.business.newsapp.feature.detail.ArticleDetailViewModel = viewModel(),
) {
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(articleId) {
        viewModel.load(articleId)
    }

    _root_ide_package_.be.business.newsapp.feature.detail.ArticleDetailScreen(
        state = state,
        modifier = modifier
    )
}

@Composable
fun ArticleDetailScreen(
    state: be.business.newsapp.feature.detail.ArticleDetailUiState,
    modifier: Modifier = Modifier,
) {
    when {
        state.isLoading -> {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator()
            }
        }

        state.article == null -> {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center
            ) {
                _root_ide_package_.be.business.newsapp.feature.common.EmptyStateCard(
                    title = "Article unavailable",
                    body = "The selected article could not be found in the current feed."
                )
            }
        }

        else -> {
            val article = state.article
            LazyColumn(
                modifier = modifier.fillMaxSize(),
                contentPadding = PaddingValues(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(240.dp)
                                .background(
                                    brush = articleGradient(article.category),
                                    shape = RoundedCornerShape(32.dp)
                                )
                                .padding(24.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = article.category,
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White
                            )
                            Text(
                                text = article.title,
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                        Text(
                            text = article.summary,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Written by ${article.author} • ${article.publishedLabel}",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "This detail screen is intentionally editorial in tone so the app reads like a premium portfolio piece. The article card on home now drills into a focused page, which makes the home feed feel like a real product instead of a static gallery.",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Text(
                            text = "You can extend this screen later with related stories, comments, share actions, and image loading once a remote data source is added.",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }
    }
}
