package be.business.learning.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import be.business.learning.shared.LearningCatalog
import be.business.learning.shared.LearningTopic
import be.business.learning.shared.TopicCategory
import be.business.learning.shared.TopicDemo
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearningCatalogScreen(
    onOpenPracticeLab: () -> Unit,
    initialCategory: TopicCategory = TopicCategory.ANDROID,
) {
    var selectedCategory by rememberSaveable { mutableStateOf(initialCategory) }
    val topics = remember(selectedCategory) { LearningCatalog.topicsFor(selectedCategory) }
    var selectedTopicId by rememberSaveable { mutableStateOf(topics.firstOrNull()?.id) }

    LaunchedEffect(topics) {
        if (topics.none { it.id == selectedTopicId }) {
            selectedTopicId = topics.firstOrNull()?.id
        }
    }

    LaunchedEffect(initialCategory) {
        selectedCategory = initialCategory
    }

    val selectedTopic = topics.firstOrNull { it.id == selectedTopicId } ?: topics.first()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Android Learning Lab", fontWeight = FontWeight.SemiBold)
                        Text(
                            "Browse platform topics, code references, and live demos",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.surface,
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                        )
                    )
                )
                .padding(innerPadding)
        ) {
            val wideLayout = maxWidth > 840.dp

            if (wideLayout) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .width(360.dp)
                            .fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CatalogHero(onOpenPracticeLab = onOpenPracticeLab)
                        CategoryRow(
                            selectedCategory = selectedCategory,
                            onSelect = { selectedCategory = it }
                        )
                        TopicList(
                            topics = topics,
                            selectedTopic = selectedTopic,
                            onSelect = { selectedTopicId = it.id },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    TopicDetail(
                        topic = selectedTopic,
                        modifier = Modifier.weight(1f),
                        scrollable = true
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        CatalogHero(onOpenPracticeLab = onOpenPracticeLab)
                    }
                    item {
                        CategoryRow(
                            selectedCategory = selectedCategory,
                            onSelect = { selectedCategory = it }
                        )
                    }
                    item {
                        Text(
                            text = "${topics.size} topics in ${selectedCategory.label}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    items(topics) { topic ->
                        TopicCard(
                            topic = topic,
                            isSelected = topic.id == selectedTopic.id,
                            onClick = { selectedTopicId = topic.id }
                        )
                    }
                    item {
                        TopicDetail(
                            topic = selectedTopic,
                            scrollable = false
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CatalogHero(onOpenPracticeLab: () -> Unit) {
    ElevatedCard(
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        shape = RoundedCornerShape(28.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.AutoStories, contentDescription = null)
                Text(
                    text = "Topic-based learning path",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = "The codebase is now organized around Android, coroutines, Compose, and architecture topics. Each topic includes a plain-language explanation, key points, practice ideas, and code references.",
                style = MaterialTheme.typography.bodyMedium
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                AssistChip(
                    onClick = {},
                    label = { Text("Docs + Examples") },
                    leadingIcon = { Icon(Icons.Default.Code, contentDescription = null) }
                )
                AssistChip(
                    onClick = {},
                    label = { Text("Mobile-friendly") },
                    leadingIcon = { Icon(Icons.Default.PhoneAndroid, contentDescription = null) }
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = onOpenPracticeLab) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Open Existing Practice Lab")
                }
            }
        }
    }
}

@Composable
private fun CategoryRow(
    selectedCategory: TopicCategory,
    onSelect: (TopicCategory) -> Unit,
) {
    Row(
        modifier = Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        LearningCatalog.categories.forEach { category ->
            FilterChip(
                selected = category == selectedCategory,
                onClick = { onSelect(category) },
                label = {
                    Column {
                        Text(category.label)
                        Text(
                            category.description,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                },
                leadingIcon = {
                    Icon(
                        imageVector = when (category) {
                            TopicCategory.ANDROID -> Icons.Default.PhoneAndroid
                            TopicCategory.COROUTINES -> Icons.Default.Code
                            TopicCategory.COMPOSE -> Icons.Default.Widgets
                            TopicCategory.OTHER -> Icons.Default.AutoStories
                        },
                        contentDescription = null
                    )
                }
            )
        }
    }
}

@Composable
private fun TopicList(
    topics: List<LearningTopic>,
    selectedTopic: LearningTopic,
    onSelect: (LearningTopic) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(topics) { topic ->
            TopicCard(
                topic = topic,
                isSelected = topic.id == selectedTopic.id,
                onClick = { onSelect(topic) }
            )
        }
    }
}

@Composable
private fun TopicCard(
    topic: LearningTopic,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) {
                MaterialTheme.colorScheme.secondaryContainer
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        border = BorderStroke(
            width = if (isSelected) 2.dp else 1.dp,
            color = if (isSelected) {
                MaterialTheme.colorScheme.secondary
            } else {
                MaterialTheme.colorScheme.outlineVariant
            }
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(topic.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(topic.summary, style = MaterialTheme.typography.bodyMedium)
            Text(
                text = topic.relatedFiles.joinToString(" • "),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun TopicDetail(
    topic: LearningTopic,
    modifier: Modifier = Modifier,
    scrollable: Boolean = true,
) {
    AnimatedContent(
        targetState = topic,
        label = "topic-detail",
        transitionSpec = { fadeIn(tween(220)) togetherWith fadeOut(tween(180)) }
    ) { currentTopic ->
        if (scrollable) {
            LazyColumn(
                modifier = modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    TopicDetailContent(currentTopic)
                }
            }
        } else {
            Column(
                modifier = modifier,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                TopicDetailContent(currentTopic)
            }
        }
    }
}

@Composable
private fun TopicDetailContent(topic: LearningTopic) {
    ElevatedCard(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                topic.title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(topic.beginnerExplanation, style = MaterialTheme.typography.bodyLarge)
            DetailBlock("Why it matters", topic.whyItMatters)
            DetailBlock("Key points", topic.keyPoints.joinToString("\n") { "• $it" })
        }
    }

    LiveDemoCard(topic)

    topic.sections.forEach { section ->
        DetailCard(section.title, section.body)
    }

    DetailCard("Code example", topic.codeExample, codeStyle = true)
    DetailCard(
        "Practice ideas",
        topic.practiceIdeas.joinToString("\n") { "• $it" }
    )
    DetailCard(
        "Related files",
        topic.relatedFiles.joinToString("\n") { "• $it" }
    )
}

@Composable
private fun DetailCard(
    title: String,
    body: String,
    codeStyle: Boolean = false,
) {
    ElevatedCard(shape = RoundedCornerShape(24.dp)) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Surface(
                color = if (codeStyle) MaterialTheme.colorScheme.surfaceVariant else Color.Transparent,
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = body,
                    style = if (codeStyle) MaterialTheme.typography.bodySmall else MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(if (codeStyle) 14.dp else 0.dp)
                )
            }
        }
    }
}

@Composable
private fun DetailBlock(title: String, body: String) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
        Text(body, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun LiveDemoCard(topic: LearningTopic) {
    if (topic.demo == TopicDemo.NONE) return

    ElevatedCard(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Live demo", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            when (topic.demo) {
                TopicDemo.COROUTINE_BUILDERS -> CoroutineBuildersDemo()
                TopicDemo.COMPOSE_STATE -> ComposeStateDemo()
                TopicDemo.COMPOSE_ANIMATION -> ComposeAnimationDemo()
                TopicDemo.EFFECTS -> EffectDemo()
                TopicDemo.NONE -> Unit
            }
        }
    }
}

@Composable
private fun CoroutineBuildersDemo() {
    val scope = rememberCoroutineScope()
    val logLines = remember { mutableStateListOf<String>() }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Tap the button to simulate `launch`, `async`, and awaiting results.")
        Button(
            onClick = {
                logLines.clear()
                scope.launch {
                    logLines += "launch -> started fire-and-forget work"
                    val first = scope.launch {
                        delay(350)
                        logLines += "launch child -> done"
                    }
                    val deferredA = scope.launch {
                        delay(150)
                        logLines += "async-like task A finished"
                    }
                    val deferredB = scope.launch {
                        delay(250)
                        logLines += "async-like task B finished"
                    }
                    first.join()
                    deferredA.join()
                    deferredB.join()
                    logLines += "parent scope -> all children finished"
                }
            }
        ) {
            Text("Run coroutine demo")
        }
        logLines.forEach { line ->
            Text("• $line", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun ComposeStateDemo() {
    var count by rememberSaveable { mutableIntStateOf(0) }
    val progress by animateFloatAsState(
        targetValue = (count % 10) / 10f,
        animationSpec = tween(500),
        label = "state-progress"
    )

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("A state change triggers recomposition and animates dependent UI.")
        Button(onClick = { count++ }) {
            Text("Increment count")
        }
        Text("Count: $count")
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress)
                    .height(10.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary)
            )
        }
    }
}

@Composable
private fun EffectDemo() {
    var running by rememberSaveable { mutableStateOf(false) }
    var seconds by rememberSaveable { mutableIntStateOf(0) }

    LaunchedEffect(running) {
        if (running) {
            while (running) {
                delay(1000)
                seconds += 1
            }
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("`LaunchedEffect` starts and cancels this timer based on UI state.")
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(onClick = { running = !running }) {
                Text(if (running) "Stop timer" else "Start timer")
            }
            OutlinedButton(onClick = { seconds = 0 }) {
                Text("Reset")
            }
        }
        Text("Seconds elapsed: $seconds")
    }
}

@Composable
private fun ComposeAnimationDemo() {
    var expanded by rememberSaveable { mutableStateOf(false) }
    val cardSize by animateDpAsState(
        targetValue = if (expanded) 180.dp else 104.dp,
        animationSpec = tween(durationMillis = 600, easing = FastOutSlowInEasing),
        label = "demo-card-size"
    )
    val cardColor by animateColorAsState(
        targetValue = if (expanded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary,
        animationSpec = tween(600),
        label = "demo-card-color"
    )
    val pulse = rememberInfiniteTransition(label = "pulse")
    val pulseScale by pulse.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse-scale"
    )

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Animations work by changing a target state. Compose calculates the in-between values for each frame.")
        Button(onClick = { expanded = !expanded }) {
            Text(if (expanded) "Collapse demo" else "Expand demo")
        }
        Box(
            modifier = Modifier
                .size(cardSize)
                .scale(pulseScale)
                .clip(RoundedCornerShape(28.dp))
                .background(cardColor),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (expanded) "Animated card" else "Tap to grow",
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
        AnimatedVisibility(visible = expanded) {
            Text(
                text = "AnimatedVisibility is good when content enters or leaves the layout entirely.",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
