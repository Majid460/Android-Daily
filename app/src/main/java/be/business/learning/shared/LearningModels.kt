package be.business.learning.shared

enum class TopicCategory(val label: String, val description: String) {
    ANDROID("Android", "Core platform building blocks"),
    COROUTINES("Coroutines", "Async work, scopes, and structured concurrency"),
    COMPOSE("Compose", "Modern declarative UI and state"),
    OTHER("Other", "Architecture and testing foundations")
}

enum class TopicDemo {
    NONE,
    COROUTINE_BUILDERS,
    COMPOSE_STATE,
    COMPOSE_ANIMATION,
    EFFECTS
}

data class TopicSection(
    val title: String,
    val body: String,
)

data class LearningTopic(
    val id: String,
    val title: String,
    val category: TopicCategory,
    val summary: String,
    val beginnerExplanation: String,
    val whyItMatters: String,
    val keyPoints: List<String>,
    val sections: List<TopicSection>,
    val codeExample: String,
    val practiceIdeas: List<String>,
    val relatedFiles: List<String>,
    val demo: TopicDemo = TopicDemo.NONE,
)
