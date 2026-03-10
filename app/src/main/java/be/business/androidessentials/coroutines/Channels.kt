package be.business.androidessentials.coroutines

import android.util.Log
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.Channel.Factory.BUFFERED
import kotlinx.coroutines.channels.Channel.Factory.CONFLATED
import kotlinx.coroutines.channels.Channel.Factory.UNLIMITED
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout
import kotlin.time.Duration.Companion.milliseconds

/**
 * Channel examples for message passing between coroutines.
 *
 * This file covers:
 * - rendezvous channels: sender waits for receiver
 * - buffered channels: a small in-memory queue
 * - conflated channels: receiver only observes the latest value
 * - unlimited channels: sender never suspends because capacity grows
 *
 * Use channels when coroutines need to actively push events to one another.
 * For UI state, `StateFlow` is usually the better default.
 */
suspend fun createAChannel() = coroutineScope {
    demonstrateRendezvousChannel()
    demonstrateBufferedChannel()
    demonstrateConflatedChannel()
    demonstrateUnlimitedChannel()
}

private suspend fun demonstrateRendezvousChannel() = coroutineScope {
    val rendezvousChannel = Channel<String>()

    launch {
        Log.d("Channels", "Rendezvous sender waiting for receiver")
        rendezvousChannel.send("Hand-off message")
        rendezvousChannel.close()
    }

    launch {
        val value = rendezvousChannel.receive()
        Log.d("Channels", "Rendezvous receiver got: $value")
    }
}

private suspend fun demonstrateBufferedChannel() = coroutineScope {
    val bufferedChannel = Channel<String>(capacity = 2)

    launch {
        listOf("Buffered 1", "Buffered 2").forEach { value ->
            bufferedChannel.send(value)
            Log.d("Channels", "Buffered sender wrote: $value")
        }
        bufferedChannel.close()
    }

    launch {
        for (value in bufferedChannel) {
            Log.d("Channels", "Buffered receiver read: $value")
        }
    }
}

private suspend fun demonstrateConflatedChannel() = coroutineScope {
    val conflatedChannel = Channel<Int>(CONFLATED)

    launch {
        repeat(3) { index ->
            conflatedChannel.send(index)
            Log.d("Channels", "Conflated sender wrote: $index")
        }
        conflatedChannel.close()
    }

    launch {
        delay(100.milliseconds)
        for (value in conflatedChannel) {
            Log.d("Channels", "Conflated receiver observed latest value: $value")
        }
    }
}

private suspend fun demonstrateUnlimitedChannel() = coroutineScope {
    val unlimitedChannel = Channel<String>(UNLIMITED)

    launch {
        repeat(3) { index ->
            val value = "Unlimited $index"
            unlimitedChannel.send(value)
            Log.d("Channels", "Unlimited sender wrote: $value")
        }
        unlimitedChannel.close()
    }

    launch {
        for (value in unlimitedChannel) {
            Log.d("Channels", "Unlimited receiver read: $value")
        }
    }
}

private var acquired = 0

private class Resource {
    init {
        acquired++
    }

    fun close() {
        acquired--
    }
}

/**
 * Example of using a buffered channel as a simple chat/event pipeline.
 */
data class Message(val from: String, val content: String)

suspend fun passMessages() = coroutineScope {
    val channel = Channel<Message>(BUFFERED)

    launch {
        listOf(
            Message("Alice", "Hi"),
            Message("Bob", "Hello"),
            Message("Alice", "How are you?")
        ).forEach { message ->
            delay(200.milliseconds)
            channel.send(message)
        }
        channel.close()
    }

    launch {
        for (message in channel) {
            Log.d("Channels", "Display in chat: ${message.from}: ${message.content}")
        }
    }

    repeat(100) {
        launch {
            val resource = withTimeout(60.milliseconds) {
                delay(50.milliseconds)
                Resource()
            }
            resource.close()
        }
    }

    Log.d("Channels", "Resources still acquired: $acquired")
}
