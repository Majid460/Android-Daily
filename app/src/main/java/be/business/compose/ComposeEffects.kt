package be.business.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

/*
* Compose Side Effects
*
* Composables should ideally describe UI only, but real apps still need to:
* - collect data
* - start coroutines
* - register listeners
* - react to lifecycle or state changes
*
* Compose provides side-effect APIs for that work.
*
* Common effect APIs:
* 1. LaunchedEffect
*    - Launches a coroutine tied to the composable lifecycle.
*    - Restarts when the key changes.
*
* 2. DisposableEffect
*    - Good for register/unregister patterns.
*
* 3. rememberUpdatedState
*    - Helps effects use the latest lambda/value without restarting unnecessarily.
*
* Beginner explanation:
* - Use normal composables for UI.
* - Use effect APIs when UI needs to interact with something outside the pure drawing logic.
* */

@Composable
fun ComposeEffectsExample() {
    var isRunning by rememberSaveable { mutableStateOf(false) }
    var seconds by rememberSaveable { mutableIntStateOf(0) }
    val latestRunning by rememberUpdatedState(isRunning)

    LaunchedEffect(isRunning) {
        if (isRunning) {
            while (latestRunning) {
                delay(1000)
                seconds += 1
            }
        }
    }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Compose Effects", style = MaterialTheme.typography.headlineSmall)
            Text("Seconds: $seconds", style = MaterialTheme.typography.titleLarge)
            Text(
                text = "This timer exists because LaunchedEffect started a coroutine tied to the composable.",
                style = MaterialTheme.typography.bodyLarge
            )
            Button(onClick = { isRunning = !isRunning }) {
                Text(if (isRunning) "Stop Timer" else "Start Timer")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ComposeEffectsPreview() {
    ComposeEffectsExample()
}
