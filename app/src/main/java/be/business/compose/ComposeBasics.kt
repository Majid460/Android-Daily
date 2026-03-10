package be.business.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/*
* Compose Basics
*
* Jetpack Compose is Android's modern UI toolkit for building native UI with Kotlin.
* Instead of creating XML layouts and then finding views by id, you write functions
* that describe what the UI should look like for the current state.
*
* Important idea:
* - In the old View system, you often mutate UI objects directly.
* - In Compose, you describe the screen from data and state.
* - When the state changes, Compose redraws the parts of the UI that depend on it.
*
* Compose layout building blocks:
* 1. Column -> places children vertically.
* 2. Row -> places children horizontally.
* 3. Box -> stacks children on top of each other or aligns them within one space.
*
* Modifier:
* - A Modifier is how you decorate or position a composable.
* - Example uses: padding, size, background, click handling, fillMaxWidth, test tags.
*
* Mental model for a beginner:
* - A composable function is like a blueprint for a piece of UI.
* - You call small composables to build bigger composables.
* - The UI should be a result of data, not a place where you manually keep changing views.
* */

@Composable
fun ComposeBasicsExample(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFFF8EFE4), Color(0xFFDDECF4))
                )
            )
            .padding(20.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Compose Basics",
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = "This screen is built only from composable functions and modifiers.",
                style = MaterialTheme.typography.bodyLarge
            )
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ConceptCard(title = "Column", description = "Stacks UI from top to bottom.")
                ConceptCard(title = "Row", description = "Places UI side by side.")
            }
            ConceptCard(
                title = "Box",
                description = "Good for alignment, overlays, badges, and layered designs."
            )
        }
    }
}

@Composable
private fun ConceptCard(title: String, description: String) {
    Card(
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(
                        color = Color(0xFF145374),
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(text = title.take(1), color = Color.White)
            }
            Text(text = title, style = MaterialTheme.typography.titleMedium)
            Text(text = description, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ComposeBasicsPreview() {
    ComposeBasicsExample()
}
