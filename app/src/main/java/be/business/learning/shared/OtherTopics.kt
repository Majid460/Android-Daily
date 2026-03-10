package be.business.learning.shared

val otherTopics = listOf(
    LearningTopic(
        id = "architecture",
        title = "App Architecture and Separation of Concerns",
        category = TopicCategory.OTHER,
        summary = "A maintainable Android app separates UI, state, domain logic, and data sources.",
        beginnerExplanation = "Instead of putting everything in an activity, split responsibilities so each layer has one reason to change.",
        whyItMatters = "This keeps features understandable as the project grows and makes testing much easier.",
        keyPoints = listOf(
            "UI renders state and raises user events.",
            "View models or presenters hold screen state and coordinate work.",
            "Repositories hide data source details from the UI.",
            "Workers and services handle background execution concerns."
        ),
        sections = listOf(
            TopicSection("Layering", "Good layering reduces coupling and lets you swap implementations without rewriting the screen."),
            TopicSection("Practical rule", "If a composable knows about networking or SQL, the architecture boundary is probably in the wrong place."),
            TopicSection("Small app habit", "Even in learning projects, naming files by responsibility builds better instincts.")
        ),
        codeExample = """
            UI -> ViewModel -> Repository -> Data Source

            // The UI should say:
            viewModel.onRefreshClicked()

            // not:
            networkClient.fetchAndParseEverything()
        """.trimIndent(),
        practiceIdeas = listOf(
            "List the responsibilities currently sitting inside HomeActivity.",
            "Move one data-producing function into a repository object.",
            "Create a small UI state data class for one screen."
        ),
        relatedFiles = listOf(
            "README.md"
        )
    ),
    LearningTopic(
        id = "testing",
        title = "Testing Basics for Android and Compose",
        category = TopicCategory.OTHER,
        summary = "Tests are most effective when business logic, UI state, and background work have clear boundaries.",
        beginnerExplanation = "A test checks one behavior at a time. The easier it is to isolate that behavior, the easier the test becomes.",
        whyItMatters = "Without tests, refactoring educational examples into production patterns becomes risky.",
        keyPoints = listOf(
            "Unit tests are best for pure functions, workers, and small state reducers.",
            "UI tests are best for visible interactions and screen-level behavior.",
            "Compose testing relies on semantics and test tags.",
            "Fake repositories make async logic far easier to test."
        ),
        sections = listOf(
            TopicSection("What to test first", "Start with code that transforms inputs into outputs. That gives the fastest and most stable tests."),
            TopicSection("Compose", "Give important nodes labels or tags so tests can find them reliably."),
            TopicSection("Background work", "Workers and repositories become much easier to test when dependencies are injected.")
        ),
        codeExample = """
            composeTestRule
                .onNodeWithTag("email")
                .performTextInput("hello@example.com")
        """.trimIndent(),
        practiceIdeas = listOf(
            "Add a unit test for a simple repository helper.",
            "Add a Compose test for a text field and button click.",
            "Identify one area that is hard to test and ask which dependency should be extracted."
        ),
        relatedFiles = listOf(
            "activities/HomeActivity.kt"
        )
    )
)
