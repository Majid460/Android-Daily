package be.business.androidessentials.workmanager

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import kotlinx.coroutines.delay

/**
 * Basic `WorkManager` example backed by `CoroutineWorker`.
 *
 * WorkManager is the right choice for background work that must survive process
 * death or app restarts. This sample worker demonstrates:
 * - reading input data
 * - doing suspending work in `doWork()`
 * - returning a `Result` to WorkManager
 *
 * Use cases:
 * - upload logs or analytics
 * - sync local and remote data
 * - perform guaranteed work when constraints are met
 */
class WorkBasic(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val input = inputData.keyValueMap
        Log.d("WorkManagerDemo", "Input data: $input")

        repeat(5) { step ->
            delay(1_000)
            Log.d("WorkManagerDemo", "Working... step ${step + 1}")
        }

        Log.d("WorkManagerDemo", "Work completed")
        return Result.success()
    }
}
