package be.business.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.MaterialTheme

@Composable
fun appBackgroundGradient(): Brush = Brush.verticalGradient(
    colors = listOf(
        MaterialTheme.colorScheme.background,
        MaterialTheme.colorScheme.background,
        MaterialTheme.colorScheme.primary.copy(alpha = 0.10f),
        MaterialTheme.colorScheme.secondary.copy(alpha = 0.12f),
        MaterialTheme.colorScheme.tertiary.copy(alpha = 0.10f),
    )
)

@Composable
fun headerGradient(): Brush = Brush.horizontalGradient(
    colors = listOf(
        MaterialTheme.colorScheme.primary,
        MaterialTheme.colorScheme.secondary,
        MaterialTheme.colorScheme.tertiary,
    )
)

fun articleGradient(category: String): Brush = when (category.lowercase()) {
    "compose" -> Brush.linearGradient(listOf(Color(0xFF145374), Color(0xFF2C7A7B)))
    "coroutines" -> Brush.linearGradient(listOf(Color(0xFF2D4059), Color(0xFF4F709C)))
    "design" -> Brush.linearGradient(listOf(Color(0xFFB86F52), Color(0xFFD99873)))
    "architecture" -> Brush.linearGradient(listOf(Color(0xFF284B63), Color(0xFF3C6E71)))
    else -> Brush.linearGradient(listOf(Color(0xFF486581), Color(0xFF7B8794)))
}
