package be.business.androidessentials.coroutines

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope
import kotlinx.coroutines.withContext
import kotlin.time.Duration.Companion.seconds

/**
 * Introductory coroutine examples used by the app and by the concept README.
 *
 * This file focuses on:
 * - `suspend` functions as the building block for asynchronous work
 * - `withContext` for switching dispatchers and returning a value
 * - `coroutineScope` for structured concurrency
 * - `supervisorScope` when sibling failures must not cancel each other
 *
 * Typical flow:
 * 1. Write small suspending functions such as `generateNumbers()` or `greet()`.
 * 2. Call them from a coroutine scope such as `lifecycleScope`, `viewModelScope`,
 *    `coroutineScope`, or a service-owned scope.
 * 3. Select a dispatcher that matches the work type.
 */
object BasicCoroutines {

    /**
     * Example of a suspending function that emits values over time.
     *
     * A suspending function does not create a coroutine by itself. It must be
     * called from another coroutine or another suspending function.
     */
    suspend fun generateNumbers() {
        Log.d("BasicCoroutines", "Numbers:")
        for (number in 1..5) {
            Log.d("BasicCoroutines", "Number: $number")
            delay(500)
        }
    }

    /**
     * Simulates a lightweight asynchronous task.
     */
    suspend fun greet() {
        delay(1.seconds)
        Log.d("BasicCoroutines", "greet() ran on ${Thread.currentThread().name}")
    }
}

/**
 * Demonstrates the most common coroutine scope functions in one place.
 *
 * Use this from a parent scope such as `lifecycleScope.launch { coroutines() }`.
 */
suspend fun coroutines() {
    val combinedResult = withContext(Dispatchers.Default) {
        launch { BasicCoroutines.generateNumbers() }
        launch { BasicCoroutines.greet() }
        "Completed work on ${Thread.currentThread().name}"
    }
    Log.d("BasicCoroutines", combinedResult)

    coroutineScope {
        launch {
            delay(2.seconds)
            Log.d("BasicCoroutines", "Child coroutine 1 completed")
        }
        launch {
            delay(1.seconds)
            Log.d("BasicCoroutines", "Child coroutine 2 completed")
        }
    }

    Log.d("BasicCoroutines", "coroutineScope completed after all children")
}

/**
 * `supervisorScope` keeps sibling jobs independent.
 *
 * `fetchUser()` fails here, but `fetchPosts()` still runs because the failure
 * is handled locally instead of cancelling the whole scope.
 */
suspend fun supervisorScopeFetchAll() = supervisorScope {
    launch {
        runCatching { fetchUser() }
            .onFailure { Log.e("BasicCoroutines", "fetchUser failed: ${it.message}") }
    }
    launch {
        fetchPosts()
    }
    Log.d("BasicCoroutines", "supervisorScope launched both child coroutines")
}

suspend fun fetchUser() {
    delay(500)
    Log.d("BasicCoroutines", "Fetching user")
    throw RuntimeException("User fetch failed")
}

suspend fun fetchPosts() {
    delay(1.seconds)
    Log.d("BasicCoroutines", "Fetching posts succeeded")
}
