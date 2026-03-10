package be.business.newsapp.feature.composebasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import be.business.compose.ComposeAnimationExample
import be.business.compose.ComposeBasicsExample
import be.business.compose.ComposeEffectsExample
import be.business.compose.ComposeStateExample
import be.business.newsapp.feature.common.SectionHeader

@Composable
fun ComposeBasicsDemoScreen(
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            _root_ide_package_.be.business.newsapp.feature.common.SectionHeader(
                title = "Compose Basics Demo",
                subtitle = "A learning screen that showcases buttons, cards, lazy layouts, text styling, material components, and animation samples."
            )
        }
        item {
            Text(
                text = "This demo is accessible from the drawer and acts as an in-app component gallery.",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
        }
        item { ComposeBasicsExample() }
        item { ComposeStateExample() }
        item { ComposeEffectsExample() }
        item { ComposeAnimationExample() }
    }
}
