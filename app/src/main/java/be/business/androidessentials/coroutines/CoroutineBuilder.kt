package be.business.androidessentials.coroutines

import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import kotlin.time.Duration.Companion.milliseconds

/**
 * Coroutine builder examples.
 *
 * Builders define how a coroutine starts and how callers interact with it:
 * - `launch`: fire-and-forget work, returns `Job`
 * - `async`: concurrent work that returns a `Deferred<T>`
 * - `withContext`: switch dispatcher and return a value
 * - `coroutineScope`: create a structured child scope
 * - `runBlocking`: bridge blocking code to suspending code
 *
 * In Android, prefer lifecycle-aware scopes (`lifecycleScope`, `viewModelScope`)
 * for UI work. Use `runBlocking` only in tests or when adapting APIs that cannot
 * be marked as `suspend`.
 */

/**
 * `launch` starts background work and returns immediately to the caller.
 */
suspend fun CoroutineScope.launchAsBuilder() {
    launch {
        delay(100.milliseconds)
        Log.d("CoroutineBuilders", "launch completed background notification work")
    }
    Log.d("CoroutineBuilders", "Scope continues immediately after launch")
}

/**
 * `async` is useful when a concurrent task produces a result.
 */
suspend fun CoroutineScope.asyncAsBuilder() = withContext(Dispatchers.Default) {
    val firstPage = async {
        delay(50.milliseconds)
        "First page"
    }
    val secondPage = async {
        delay(100.milliseconds)
        "Second page"
    }

    val first = firstPage.await()
    val second = secondPage.await()

    Log.d("CoroutineBuilders", first)
    Log.d("CoroutineBuilders", "Pages are equal: ${first == second}")
}

/**
 * Runs two computations in parallel and waits for both results.
 */
suspend fun parallelProcessing() = withContext(Dispatchers.Default) {
    val firstPage = async {
        delay(500.milliseconds)
        "First page"
    }
    val secondPage = async {
        delay(600.milliseconds)
        "Second page"
    }

    val pages = awaitAll(firstPage, secondPage)
    Log.d("CoroutineBuilders", "Parallel results: $pages")
}

/**
 * `coroutineScope` creates a child scope and waits for all its children.
 */
suspend fun coroutineScopeBuilder() {
    coroutineScope {
        launch {
            delay(100.milliseconds)
            Log.d("CoroutineBuilders", "coroutineScope child 1 finished")
        }
        launch {
            delay(150.milliseconds)
            Log.d("CoroutineBuilders", "coroutineScope child 2 finished")
        }
    }

    Log.d("CoroutineBuilders", "coroutineScopeBuilder completed")
}

/**
 * Small runnable demo that exercises every builder example in one place.
 */
fun main() {
    runBlocking {
        launchAsBuilder()
        asyncAsBuilder()
        coroutineScopeBuilder()
        parallelProcessing()
    }
}

/**
 * Example showing where `runBlocking` is acceptable: adapting a blocking API
 * you cannot redesign.
 */
interface Repository {
    fun readItem(): Int
}

object MyRepository : Repository {
    override fun readItem(): Int = runBlocking {
        myReadItem()
    }
}

suspend fun myReadItem(): Int {
    delay(100.milliseconds)
    return 4
}
