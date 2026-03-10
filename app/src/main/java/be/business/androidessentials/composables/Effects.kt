package be.business.androidessentials.composables

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.delay


@Composable
fun Effects(userId: Int) {
    val context = LocalContext.current
    val connectivityManager = remember(context) {
        context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    }

    // Initialize network state with the current status
    val networkState = remember {
        val activeNetwork = connectivityManager.activeNetwork
        val capabilities = connectivityManager.getNetworkCapabilities(activeNetwork)
        val isConnected = capabilities?.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) == true
        mutableStateOf(isConnected)
    }

    SideEffect {
        println("Side Effect: runs after recomposition:: $userId")
    }

    LaunchedEffect(userId) {
        val delayTime = if (userId % 2 != 0) 2000L else 3000L
        delay(delayTime)
        println("Launched Effect: runs after recomposition with $delayTime:: $userId")
    }

    DisposableEffect(connectivityManager) {
        val networkCallback = object : ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: Network) {
                println("Network is connected")
                networkState.value = true
            }

            override fun onLost(network: Network) {
                println("Network is not connected")
                networkState.value = false
            }
        }

        connectivityManager.registerDefaultNetworkCallback(networkCallback)

        onDispose {
            println("Disposable Effect: disposed for userId:: $userId")
            connectivityManager.unregisterNetworkCallback(networkCallback)
        }
    }

    Box(modifier = Modifier.fillMaxWidth()) {
        val value = if (networkState.value) "Connected" else "Disconnected"
        Text("Network State: $value", modifier = Modifier.align(Alignment.Center))
    }
}
