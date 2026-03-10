package be.business.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/*
* Compose State and Recomposition
*
* State is one of the most important parts of Compose.
* If state changes and a composable is reading that state, Compose will re-run
* that composable to keep the UI updated. This is called recomposition.
*
* Important concepts:
* 1. remember
*    - Stores a value across recompositions.
*    - Good for temporary UI state.
*
* 2. rememberSaveable
*    - Similar to remember, but also survives simple activity recreation such as rotation.
*    - Good for form inputs, counters, tabs, and simple screen values.
*
* 3. State hoisting
*    - Move state to a parent composable and pass value + callback down.
*    - This makes child composables reusable and easier to test.
*
* Beginner explanation:
* - If a composable reads a state value and that value changes, Compose redraws it.
* - You do not manually call "refresh screen".
* - State is the source of truth for the UI.
* */

@Composable
fun ComposeStateExample() {
    var count by rememberSaveable { mutableIntStateOf(0) }
    var message by remember { mutableStateOf("Tap the buttons to change the UI state.") }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = "Compose State", style = MaterialTheme.typography.headlineSmall)
            Text(text = "Counter: $count", style = MaterialTheme.typography.titleLarge)
            Text(text = message, style = MaterialTheme.typography.bodyLarge)

            Button(
                onClick = {
                    count++
                    message = "Count increased, so Compose recomposed this UI."
                }
            ) {
                Text("Increase")
            }

            OutlinedButton(
                onClick = {
                    count = 0
                    message = "State reset to the initial value."
                }
            ) {
                Text("Reset")
            }
        }
    }
}

/*
* State hoisting example
*
* Parent owns the state.
* Child only receives:
* - current value
* - event callback
*
* This pattern is preferred for reusable UI.
* */
@Composable
fun HoistedCounter(
    count: Int,
    onIncrease: () -> Unit,
    onReset: () -> Unit,
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("Hoisted count: $count")
            Button(onClick = onIncrease) {
                Text("Increase from child")
            }
            OutlinedButton(onClick = onReset) {
                Text("Reset from child")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ComposeStatePreview() {
    ComposeStateExample()
}
