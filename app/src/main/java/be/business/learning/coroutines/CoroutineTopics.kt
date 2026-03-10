package be.business.learning.coroutines

import be.business.learning.shared.LearningTopic
import be.business.learning.shared.TopicCategory
import be.business.learning.shared.TopicDemo
import be.business.learning.shared.TopicSection

val coroutineTopics: List<LearningTopic> = listOf(
    LearningTopic(
        id = "suspend-dispatchers",
        title = "Suspend Functions and Dispatchers",
        category = TopicCategory.COROUTINES,
        summary = "Suspend functions describe asynchronous work; dispatchers choose which threads run it.",
        beginnerExplanation = "A suspend function can pause without blocking the whole thread. A dispatcher tells Kotlin where that work should happen, like main thread, IO pool, or default CPU pool.",
        whyItMatters = "This is the foundation of modern Android async code. Without it, apps easily freeze the UI or leak work.",
        keyPoints = listOf(
            "Use `Dispatchers.Main` for UI work and state updates.",
            "Use `Dispatchers.IO` for network, disk, and database operations.",
            "Use `Dispatchers.Default` for CPU-heavy calculations.",
            "A `suspend` function does not start work on its own; it must be called from a coroutine."
        ),
        sections = listOf(
            TopicSection("Mental model", "Suspension is not the same as blocking. Blocking occupies a thread; suspension frees it for other work."),
            TopicSection("Thread choice", "Dispatchers let you express intent clearly instead of manually creating threads."),
            TopicSection("In this app", "BasicCoroutines uses `withContext(Dispatchers.Default)` and small suspend functions to demonstrate these basics.")
        ),
        codeExample = """
            suspend fun greet() {
                delay(1000)
                Log.d("Coroutines", "Hello from ${'$'}{Thread.currentThread().name}")
            }

            suspend fun loadData() = withContext(Dispatchers.IO) {
                repository.fetch()
            }
        """.trimIndent(),
        practiceIdeas = listOf(
            "Move one blocking call to `Dispatchers.IO`.",
            "Log thread names before and after `withContext`.",
            "Convert a callback-based helper into a suspend function."
        ),
        relatedFiles = listOf(
            "coroutines/BasicCoroutines.kt"
        )
    ),
    LearningTopic(
        id = "scope-structured-concurrency",
        title = "Scopes and Structured Concurrency",
        category = TopicCategory.COROUTINES,
        summary = "Scopes define who owns the work and when child coroutines must stop.",
        beginnerExplanation = "A scope is like a parent task folder. When the parent is cancelled, the child tasks inside it stop too.",
        whyItMatters = "Correct scopes prevent memory leaks, zombie network calls, and updates reaching dead screens.",
        keyPoints = listOf(
            "Use `lifecycleScope` for activity work and `viewModelScope` for screen state logic.",
            "Use `coroutineScope` when child tasks must all succeed together.",
            "Use `supervisorScope` when one child may fail without cancelling siblings.",
            "Cancel custom scopes when the owning component is destroyed."
        ),
        sections = listOf(
            TopicSection("Ownership", "Every coroutine should have a clear owner such as an activity, view model, service, or repository."),
            TopicSection("Failure model", "Structured concurrency means child jobs belong to parents. This makes cancellation and failure understandable."),
            TopicSection("This app", "BatteryService owns its own service scope and cancels it in `onDestroy()`.")
        ),
        codeExample = """
            private val serviceScope = CoroutineScope(Dispatchers.IO + SupervisorJob())

            override fun onDestroy() {
                serviceScope.cancel()
                super.onDestroy()
            }
        """.trimIndent(),
        practiceIdeas = listOf(
            "Trace one coroutine from its owner to its cancellation point.",
            "Switch an example from `coroutineScope` to `supervisorScope` and observe failure behavior.",
            "Remove cancellation intentionally and inspect the leak risk."
        ),
        relatedFiles = listOf(
            "coroutines/BasicCoroutines.kt",
            "services/BatteryService.kt",
            "services/DownloadService.kt"
        ),
        demo = TopicDemo.COROUTINE_BUILDERS
    ),
    LearningTopic(
        id = "builders",
        title = "Coroutine Builders: launch, async, withContext, runBlocking",
        category = TopicCategory.COROUTINES,
        summary = "Builders answer two questions: how work starts and what comes back from it.",
        beginnerExplanation = "Use `launch` when you only care that work happens. Use `async` when you need a result. Use `withContext` to switch threads and return a value. Use `runBlocking` only when you must bridge blocking code to coroutines.",
        whyItMatters = "Picking the wrong builder creates awkward APIs, unnecessary blocking, or hard-to-reason concurrency.",
        keyPoints = listOf(
            "`launch` returns `Job` and is best for one-way work.",
            "`async` returns `Deferred<T>` and needs `await()` for its result.",
            "`withContext` is ideal for a dispatcher switch around a block of code.",
            "`runBlocking` blocks the current thread and should be rare in Android app code."
        ),
        sections = listOf(
            TopicSection("launch", "Good for notification updates, analytics fire-and-forget tasks, or child jobs in a scope."),
            TopicSection("async", "Good when several tasks can run in parallel and later combine their results."),
            TopicSection("withContext", "Most readable option when you just need to run one block on another dispatcher and come back."),
            TopicSection("runBlocking", "Mostly for tests, samples, or interfaces you cannot mark `suspend`.")
        ),
        codeExample = """
            suspend fun CoroutineScope.asyncAsBuilder() = withContext(Dispatchers.Default) {
                val first = async { "First page" }
                val second = async { "Second page" }
                val pages = awaitAll(first, second)
                Log.d("CoroutineBuilders", "Parallel results: ${'$'}pages")
            }
        """.trimIndent(),
        practiceIdeas = listOf(
            "Refactor one `launch` that should actually return data into `async`.",
            "Wrap one blocking I/O call with `withContext(Dispatchers.IO)`.",
            "Search the project for `runBlocking` and justify every usage."
        ),
        relatedFiles = listOf(
            "coroutines/CoroutineBuilder.kt"
        ),
        demo = TopicDemo.COROUTINE_BUILDERS
    ),
    LearningTopic(
        id = "channels-flows",
        title = "Channels, Flow, and StateFlow",
        category = TopicCategory.COROUTINES,
        summary = "Channels push events between coroutines, while Flow APIs model streams of values over time.",
        beginnerExplanation = "Use a channel when one coroutine actively sends events to another. Use Flow when callers want to observe values over time. Use StateFlow when you always care about the latest value.",
        whyItMatters = "Most modern Android data and UI state pipelines are built on Flow and StateFlow.",
        keyPoints = listOf(
            "Channel is a coroutine-to-coroutine mailbox.",
            "Flow is a cold stream that starts when collected.",
            "StateFlow always has a current value and fits screen state well.",
            "SharedFlow is good for one-to-many events."
        ),
        sections = listOf(
            TopicSection("Channel types", "Rendezvous, buffered, conflated, and unlimited channels differ in backpressure and memory behavior."),
            TopicSection("Cold vs hot streams", "Flow is cold by default; StateFlow and SharedFlow are hot and live independently of a collector."),
            TopicSection("This app", "Channels.kt shows message passing, and service progress is exposed as `StateFlow`.")
        ),
        codeExample = """
            val channel = Channel<Message>(Channel.BUFFERED)

            launch { channel.send(Message("Alice", "Hi")) }
            launch {
                for (message in channel) {
                    Log.d("Channels", "Display: ${'$'}{message.content}")
                }
            }
        """.trimIndent(),
        practiceIdeas = listOf(
            "Replace one callback listener with a Flow or StateFlow.",
            "Try each channel type and observe sender/receiver timing.",
            "Use `collectLatest` for a stream where old work should be cancelled."
        ),
        relatedFiles = listOf(
            "coroutines/Channels.kt",
            "services/BatteryService.kt",
            "services/DownloadService.kt"
        )
    )
)
