package be.business.learning.shared

import be.business.learning.android.androidTopics
import be.business.learning.compose.composeTopics
import be.business.learning.coroutines.coroutineTopics

object LearningCatalog {
    val categories = TopicCategory.entries

    val topics: List<LearningTopic> = buildList {
        addAll(androidTopics)
        addAll(coroutineTopics)
        addAll(composeTopics)
        addAll(otherTopics)
    }

    fun topicsFor(category: TopicCategory): List<LearningTopic> =
        topics.filter { it.category == category }
}
