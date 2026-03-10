package be.business

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import be.business.newsapp.feature.composebasics.ComposeBasicsDemoScreen
import be.business.newsapp.feature.detail.ArticleDetailRoute as ArticleDetailScreenRoute
import be.business.newsapp.feature.favorites.FavoritesRoute as FavoritesScreenRoute
import be.business.newsapp.feature.home.HomeRoute as HomeScreenRoute
import be.business.newsapp.feature.profile.ProfileScreen
import be.business.learning.shared.TopicCategory
import be.business.learning.ui.LearningCatalogScreen
import be.business.newsapp.navigation.AppDestination
import be.business.newsapp.navigation.ArticleDetailRoute
import be.business.newsapp.navigation.ComposeBasicsRoute
import be.business.newsapp.navigation.ConceptsRoute
import be.business.newsapp.navigation.FavoritesRoute
import be.business.newsapp.navigation.HomeRoute
import be.business.newsapp.navigation.PracticeLabRoute
import be.business.newsapp.navigation.ProfileRoute
import be.business.newsapp.navigation.drawerDestinations
import be.business.newsapp.navigation.AppDrawer
import be.business.ui.theme.appBackgroundGradient
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppShell(
    onOpenPracticeLab: () -> Unit,
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val backStack = rememberNavBackStack(HomeRoute)
    val currentDestination = backStack.lastOrNull() as? AppDestination ?: HomeRoute
    val topLevelDestinations = remember { drawerDestinations.toSet() }
    val isNestedScreen = currentDestination !in topLevelDestinations
    var practiceLabLaunched by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(appBackgroundGradient())
    ) {
        ModalNavigationDrawer(
            drawerState = drawerState,
            gesturesEnabled = !isNestedScreen,
            drawerContent = {
                AppDrawer(
                    currentDestination = currentDestination.takeIf { it in topLevelDestinations },
                    onDestinationSelected = { destination ->
                        scope.launch {
                            drawerState.close()
                            practiceLabLaunched = false
                            backStack.clear()
                            backStack.add(destination)
                        }
                    }
                )
            }
        ) {
            Scaffold(
                containerColor = MaterialTheme.colorScheme.background.copy(alpha = 0f),
                topBar = {
                    CenterAlignedTopAppBar(
                        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                            containerColor = MaterialTheme.colorScheme.background.copy(alpha = 0f),
                            scrolledContainerColor = MaterialTheme.colorScheme.background.copy(alpha = 0f),
                            titleContentColor = MaterialTheme.colorScheme.onBackground,
                            navigationIconContentColor = MaterialTheme.colorScheme.onBackground
                        ),
                        title = {
                            Text(
                                text = currentDestination.label,
                                style = MaterialTheme.typography.titleLarge
                            )
                        },
                        navigationIcon = {
                            if (isNestedScreen) {
                                IconButton(onClick = { if (backStack.size > 1) backStack.removeLastOrNull() }) {
                                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Go back")
                                }
                            } else {
                                IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                    Icon(Icons.Default.Menu, contentDescription = "Open navigation drawer")
                                }
                            }
                        }
                    )
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(appBackgroundGradient())
                        .padding(innerPadding)
                ) {
                    NavDisplay(
                        backStack = backStack,
                        modifier = Modifier.fillMaxSize(),
                        entryProvider = entryProvider {
                            entry<HomeRoute> {
                                HomeScreenRoute(
                                    onOpenArticle = { articleId ->
                                        backStack.add(ArticleDetailRoute(articleId))
                                    }
                                )
                            }
                            entry<FavoritesRoute> {
                                FavoritesScreenRoute(
                                    onOpenArticle = { articleId ->
                                        backStack.add(ArticleDetailRoute(articleId))
                                    }
                                )
                            }
                            entry<ProfileRoute> {
                                ProfileScreen(onOpenPracticeLab = onOpenPracticeLab)
                            }
                            entry<ComposeBasicsRoute> {
                                ComposeBasicsDemoScreen()
                            }
                            entry<ConceptsRoute> { destination ->
                                val category = when (destination.categoryName) {
                                    TopicCategory.COROUTINES.name -> TopicCategory.COROUTINES
                                    TopicCategory.COMPOSE.name -> TopicCategory.COMPOSE
                                    else -> TopicCategory.ANDROID
                                }
                                LearningCatalogScreen(
                                    onOpenPracticeLab = onOpenPracticeLab,
                                    initialCategory = category
                                )
                            }
                            entry<PracticeLabRoute> {
                                if (!practiceLabLaunched) {
                                    practiceLabLaunched = true
                                    onOpenPracticeLab()
                                }
                                LearningCatalogScreen(
                                    onOpenPracticeLab = onOpenPracticeLab,
                                    initialCategory = TopicCategory.ANDROID
                                )
                            }
                            entry<ArticleDetailRoute> { destination ->
                                ArticleDetailScreenRoute(articleId = destination.articleId)
                            }
                        }
                    )
                }
            }
        }
    }
}
