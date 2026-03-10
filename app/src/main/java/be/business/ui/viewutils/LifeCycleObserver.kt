package be.business.ui.viewutils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.rememberUpdatedState
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner

@Composable
fun LifecycleObserver(
    onStart: () -> Unit = {},
    onResume: () -> Unit = {},
    onPause: () -> Unit = {},
    onStop: () -> Unit = {},
    onDestroy: () -> Unit = {},
    onAny: () -> Unit = {},
) {
    val lifecycleOwner = LocalLifecycleOwner.current

    // wrap in rememberUpdatedState so lambdas always use latest version
    val onStartState    = rememberUpdatedState(onStart)
    val onResumeState   = rememberUpdatedState(onResume)
    val onPauseState    = rememberUpdatedState(onPause)
    val onStopState     = rememberUpdatedState(onStop)
    val onDestroyState  = rememberUpdatedState(onDestroy)
    val onAnyState      = rememberUpdatedState(onAny)

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_START -> onStartState.value()
                Lifecycle.Event.ON_RESUME -> onResumeState.value()
                Lifecycle.Event.ON_PAUSE -> onPauseState.value()
                Lifecycle.Event.ON_STOP -> onStopState.value()
                Lifecycle.Event.ON_DESTROY -> onDestroyState.value()
                else -> onAnyState.value()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }
}