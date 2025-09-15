package com.alexd.dailypulsemultiplatform

import kotlinx.coroutines.*

actual open class BaseViewModel {
    // Create a CoroutineScope in the JVM target with a SupervisorJob
    actual val scope: CoroutineScope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    // Optionally, you can add lifecycle management here, e.g., on clearing the job.
    fun onCleared() {
        scope.coroutineContext[Job]?.cancel()
    }
}