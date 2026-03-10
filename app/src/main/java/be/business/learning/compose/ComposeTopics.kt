package be.business.learning.compose

import be.business.learning.shared.LearningTopic
import be.business.learning.shared.TopicCategory
import be.business.learning.shared.TopicDemo
import be.business.learning.shared.TopicSection

val composeTopics = listOf(
    LearningTopic(
        id = "compose-basics",
        title = "Compose Basics and Layout Thinking",
        category = TopicCategory.COMPOSE,
        summary = "Compose builds UI by calling functions that describe what should be on screen right now.",
        beginnerExplanation = "Instead of mutating views one by one, you describe the UI from current state. When state changes, Compose redraws the relevant parts.",
        whyItMatters = "This changes how you reason about UI. Screen code becomes data-driven and easier to test when state is modeled clearly.",
        keyPoints = listOf(
            "Composable functions describe UI, they do not imperatively build it step by step.",
            "Layouts like `Column`, `Row`, `Box`, and `LazyColumn` are your core building blocks.",
            "Modifiers express layout, style, gesture, and semantics concerns in a chain.",
            "Stable state inputs make UI predictable."
        ),
        sections = listOf(
            TopicSection("Declarative mindset", "You tell Compose what the UI should look like for the current state instead of manually changing view properties."),
            TopicSection("Composition", "Compose tracks which composables depend on which state so it can update only affected pieces."),
            TopicSection("Layout first", "The easiest way to learn Compose is to master layout primitives and modifier ordering.")
        ),
        codeExample = """
            @Composable
            fun GreetingCard(name: String) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Hello ${'$'}name")
                    Text("Welcome to Compose")
                }
            }
        """.trimIndent(),
        practiceIdeas = listOf(
            "Build the same small card with `Column`, then with `Box` and alignment.",
            "Swap modifier order and inspect the layout difference.",
            "Move hard-coded text into parameters."
        ),
        relatedFiles = listOf(
            "MainActivity.kt",
            "ui/components/AppBar.kt",
            "ui/components/Buttons.kt"
        )
    ),
    LearningTopic(
        id = "compose-state",
        title = "State, Recomposition, and Hoisting",
        category = TopicCategory.COMPOSE,
        summary = "State drives Compose UI. Recomposition happens when observed state changes.",
        beginnerExplanation = "If a composable reads a state value and that value changes, Compose re-runs that composable so the UI stays in sync.",
        whyItMatters = "Most Compose bugs come from putting state in the wrong place or mutating something Compose is not observing.",
        keyPoints = listOf(
            "Use `remember` for local UI state that should survive recomposition.",
            "Use `rememberSaveable` for small state that should survive recreation.",
            "Hoist state upward when multiple composables need to read or update it.",
            "Prefer immutable state models and event callbacks."
        ),
        sections = listOf(
            TopicSection("State hoisting", "Keep state in the lowest common owner and pass value plus callback down to children."),
            TopicSection("Recomposition", "Compose only re-runs functions that read changed state, not the whole app."),
            TopicSection("Common trap", "Changing a plain Kotlin variable will not update the UI unless Compose is observing it.")
        ),
        codeExample = """
            @Composable
            fun Counter() {
                var count by rememberSaveable { mutableIntStateOf(0) }
                ElevatedButton(onClick = { count++ }) {
                    Text("Count: ${'$'}count")
                }
            }
        """.trimIndent(),
        practiceIdeas = listOf(
            "Refactor local text field state into a parent composable.",
            "Replace `remember` with `rememberSaveable` and rotate the device.",
            "Use `derivedStateOf` for a computed label."
        ),
        relatedFiles = listOf(
            "activities/HomeActivity.kt"
        ),
        demo = TopicDemo.COMPOSE_STATE
    ),
    LearningTopic(
        id = "compose-effects",
        title = "Side Effects and Lifecycle-Aware Compose",
        category = TopicCategory.COMPOSE,
        summary = "Side-effect APIs connect declarative UI with timers, collectors, callbacks, and lifecycle events.",
        beginnerExplanation = "UI description should stay pure, but apps still need to collect flows, start timers, and register listeners. Side-effect APIs tell Compose when that work should start and stop.",
        whyItMatters = "Using the wrong side-effect API causes duplicate collectors, stale lambdas, and work that survives longer than the screen.",
        keyPoints = listOf(
            "Use `LaunchedEffect` for suspend work tied to keys.",
            "Use `DisposableEffect` for registration and cleanup pairs.",
            "Use `rememberUpdatedState` to avoid capturing stale lambdas.",
            "Collect lifecycle-sensitive data from a proper scope."
        ),
        sections = listOf(
            TopicSection("LaunchedEffect", "Starts a coroutine when the composable enters composition and restarts when its keys change."),
            TopicSection("DisposableEffect", "Useful for listeners or observers that require explicit cleanup."),
            TopicSection("This app", "The project already includes a lifecycle observer composable that wraps callbacks carefully.")
        ),
        codeExample = """
            val latestOnTimeout by rememberUpdatedState(onTimeout)
            LaunchedEffect(key1 = userId) {
                delay(1000)
                latestOnTimeout()
            }
        """.trimIndent(),
        practiceIdeas = listOf(
            "Write a timer with `LaunchedEffect` and restart it when a key changes.",
            "Use `DisposableEffect` to register and unregister a listener.",
            "Compare stale callback behavior with and without `rememberUpdatedState`."
        ),
        relatedFiles = listOf(
            "composables/Effects.kt",
            "ui/viewutils/LifeCycleObserver.kt"
        ),
        demo = TopicDemo.EFFECTS
    ),
    LearningTopic(
        id = "compose-lists-and-uistate",
        title = "Lists, UI State, and Screen Modeling",
        category = TopicCategory.COMPOSE,
        summary = "Real screens are usually a list of state-driven sections, not isolated widgets.",
        beginnerExplanation = "For an actual app screen, think in terms of screen state: loading, success, empty, and error. Then let `LazyColumn` or other layouts render the right branch.",
        whyItMatters = "This is the bridge from toy Compose examples to production screen design.",
        keyPoints = listOf(
            "Model the screen with one state object when possible.",
            "Use `LazyColumn` for long lists and sections.",
            "Keep presentation models simple and immutable.",
            "Represent loading, content, and error explicitly."
        ),
        sections = listOf(
            TopicSection("State modeling", "One state object is easier to reason about than many loosely related booleans."),
            TopicSection("Lazy layouts", "Lazy lists only compose visible items, which is important for performance."),
            TopicSection("UI flow", "A good screen has obvious transitions between loading, content, and recovery states.")
        ),
        codeExample = """
            when (uiState) {
                is TopicUiState.Loading -> CircularProgressIndicator()
                is TopicUiState.Error -> ErrorCard(uiState.message)
                is TopicUiState.Success -> LazyColumn { ... }
            }
        """.trimIndent(),
        practiceIdeas = listOf(
            "Take one screen with several booleans and model it as a sealed UI state.",
            "Add stable item keys to a lazy list.",
            "Introduce a retry action for the error branch."
        ),
        relatedFiles = listOf(
            "learning/ui/LearningCatalogScreen.kt"
        )
    ),
    LearningTopic(
        id = "compose-animations",
        title = "Compose Animations in Detail",
        category = TopicCategory.COMPOSE,
        summary = "Compose animation APIs interpolate state changes over time so UI transitions feel continuous instead of abrupt.",
        beginnerExplanation = "Animation in Compose usually starts with a value change. Compose calculates the in-between values and redraws the UI until it reaches the target state.",
        whyItMatters = "Animations help users understand cause and effect, focus changes, hierarchy, and continuity between states.",
        keyPoints = listOf(
            "Use `animate*AsState` for one animated value such as size, color, alpha, or offset.",
            "Use `AnimatedVisibility` when content enters or leaves the layout.",
            "Use `AnimatedContent` when the whole content block changes.",
            "Use `rememberInfiniteTransition` for decorative or repeating motion.",
            "Prefer purposeful motion over animation for its own sake."
        ),
        sections = listOf(
            TopicSection("How it works", "You change a target value in state. The animation system produces intermediate values on each frame until the target is reached."),
            TopicSection("Choosing the API", "`animate*AsState` is the easiest for a single property, while `AnimatedVisibility` and `AnimatedContent` are better for structural changes."),
            TopicSection("Good motion design", "Use motion to explain change: reveal a panel, soften a state transition, or hint that something is interactive.")
        ),
        codeExample = """
            val size by animateDpAsState(
                targetValue = if (expanded) 160.dp else 96.dp,
                label = "card-size"
            )

            AnimatedVisibility(visible = expanded) {
                Text("Extra details appear here")
            }
        """.trimIndent(),
        practiceIdeas = listOf(
            "Animate one card between compact and expanded states.",
            "Replace an abrupt show/hide with `AnimatedVisibility`.",
            "Use an infinite transition only for a subtle decorative pulse."
        ),
        relatedFiles = listOf(
            "learning/ui/LearningCatalogScreen.kt",
            "learning/compose/README.md"
        ),
        demo = TopicDemo.COMPOSE_ANIMATION
    )
)
