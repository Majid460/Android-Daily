package be.business.compose

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/*
* Compose Animations
*
* Animation in Compose usually starts with state.
* You change a target value and Compose generates the in-between frames over time.
*
* Common APIs:
* 1. animate*AsState
*    - Best for animating a single value like size, color, alpha, padding, offset.
*
* 2. AnimatedVisibility
*    - Best when content is shown or hidden.
*
* 3. rememberInfiniteTransition
*    - Good for repeating decorative motion.
*
* Beginner explanation:
* - Without animation: a value jumps from old state to new state immediately.
* - With animation: Compose interpolates between those values frame by frame.
*
* Example below:
* - Button changes the `expanded` state.
* - Size and color animate with `animateDpAsState` and `animateColorAsState`.
* - Extra text appears with `AnimatedVisibility`.
* - Pulse effect repeats with `rememberInfiniteTransition`.
* */

@Composable
fun ComposeAnimationExample() {
    var expanded by rememberSaveable { mutableStateOf(false) }

    val animatedSize by animateDpAsState(
        targetValue = if (expanded) 180.dp else 96.dp,
        animationSpec = tween(durationMillis = 700, easing = FastOutSlowInEasing),
        label = "animated-size"
    )

    val animatedColor by animateColorAsState(
        targetValue = if (expanded) Color(0xFF145374) else Color(0xFFB86F52),
        animationSpec = tween(700),
        label = "animated-color"
    )

    val infiniteTransition = rememberInfiniteTransition(label = "pulse-transition")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse-scale"
    )

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text("Compose Animations", style = MaterialTheme.typography.headlineSmall)
            Text(
                text = "Tap the button to animate size, color, and visibility.",
                style = MaterialTheme.typography.bodyLarge
            )
            Button(onClick = { expanded = !expanded }) {
                Text(if (expanded) "Collapse" else "Expand")
            }
            Box(
                modifier = Modifier
                    .size(animatedSize)
                    .scale(pulseScale)
                    .background(animatedColor, RoundedCornerShape(28.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (expanded) "Animated card" else "Tap me",
                    color = Color.White
                )
            }
            AnimatedVisibility(visible = expanded) {
                Text(
                    text = "AnimatedVisibility is useful when content enters or leaves the layout.",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFD8F0EA), RoundedCornerShape(18.dp))
                        .padding(12.dp)
                )
            }
        }
    }
}

/*
* Another small animation example:
* A beginner-friendly progress indicator built from width animation.
* */
@Composable
fun AnimatedBarExample(progress: Float) {
    val safeProgress = progress.coerceIn(0f, 1f)
    val animatedHeight by animateDpAsState(
        targetValue = if (safeProgress > 0.5f) 16.dp else 10.dp,
        label = "bar-height"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(animatedHeight)
            .background(Color(0xFFE5EEF3), RoundedCornerShape(100.dp))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(safeProgress)
                .height(animatedHeight)
                .background(Color(0xFF2C7A7B), RoundedCornerShape(100.dp))
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ComposeAnimationsPreview() {
    ComposeAnimationExample()
}
