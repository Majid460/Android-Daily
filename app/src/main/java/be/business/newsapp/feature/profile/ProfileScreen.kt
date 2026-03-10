package be.business.newsapp.feature.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import be.business.newsapp.feature.common.EmptyStateCard

@Composable
fun ProfileScreen(
    onOpenPracticeLab: () -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("Profile", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text(
                        "This portfolio shell focuses on modern Android UI, feature-based structure, clean state handling, and Compose-first navigation.",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Button(onClick = onOpenPracticeLab) {
                        Text("Open legacy practice screen")
                    }
                }
            }
        }

        item {
            Card {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("Tech Focus", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    AssistChip(onClick = {}, label = { Text("Kotlin") })
                    AssistChip(onClick = {}, label = { Text("Jetpack Compose") })
                    AssistChip(onClick = {}, label = { Text("Coroutines + Flow") })
                    AssistChip(onClick = {}, label = { Text("WorkManager") })
                }
            }
        }

        item {
            EmptyStateCard(
                title = "Portfolio direction",
                body = "This screen can later become a real profile area with saved preferences, theme switching, and persistent user settings."
            )
        }
    }
}
