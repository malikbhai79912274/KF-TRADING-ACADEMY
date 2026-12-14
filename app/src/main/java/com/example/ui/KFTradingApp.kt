package com.example.ui

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.CandlestickChart
import androidx.compose.material.icons.outlined.PlayCircle
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CandlestickChart
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.model.ThemePreference
import com.example.ui.screens.AcademyHomeScreen
import com.example.ui.screens.LessonDetailScreen
import com.example.ui.screens.PatternsScreen
import com.example.ui.screens.PracticeScreen
import com.example.ui.screens.ToolsScreen
import com.example.ui.viewmodel.AcademyUiState
import com.example.ui.viewmodel.AcademyViewModel

object AcademyRoutes {
    const val HOME = "academy_home"
    const val PATTERNS = "patterns_bible"
    const val PRACTICE = "practice_arena"
    const val TOOLS = "tools_calculator"
    const val LESSON_DETAIL = "lesson_detail/{lessonId}"

    fun lessonDetail(lessonId: String) = "lesson_detail/$lessonId"
}

private data class TopTab(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

@Composable
fun KFTradingApp(
    viewModel: AcademyViewModel,
    state: AcademyUiState,
    isDarkThemeActive: Boolean
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val topTabs = listOf(
        TopTab(
            route = AcademyRoutes.HOME,
            labelRes = R.string.nav_academy,
            selectedIcon = Icons.Rounded.School,
            unselectedIcon = Icons.Outlined.School
        ),
        TopTab(
            route = AcademyRoutes.PATTERNS,
            labelRes = R.string.nav_patterns,
            selectedIcon = Icons.Rounded.CandlestickChart,
            unselectedIcon = Icons.Outlined.CandlestickChart
        ),
        TopTab(
            route = AcademyRoutes.PRACTICE,
            labelRes = R.string.nav_practice,
            selectedIcon = Icons.Rounded.PlayCircle,
            unselectedIcon = Icons.Outlined.PlayCircle
        ),
        TopTab(
            route = AcademyRoutes.TOOLS,
            labelRes = R.string.nav_tools,
            selectedIcon = Icons.Rounded.Calculate,
            unselectedIcon = Icons.Outlined.Calculate
        )
    )

    val showTopLevelNav = topTabs.any { it.route == currentRoute }

    val navigateToTab: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (showTopLevelNav && !useRail) {
                    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                        topTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = stringResource(tab.labelRes)
                                    )
                                },
                                label = { Text(stringResource(tab.labelRes)) },
                                modifier = Modifier.testTag("nav_tab_${tab.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showTopLevelNav && useRail) {
                    NavigationRail(containerColor = MaterialTheme.colorScheme.surface) {
                        topTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = stringResource(tab.labelRes)
                                    )
                                },
                                label = { Text(stringResource(tab.labelRes)) },
                                modifier = Modifier.testTag("rail_tab_${tab.route}")
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = AcademyRoutes.HOME,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(AcademyRoutes.HOME) {
                        AcademyHomeScreen(
                            state = state,
                            isDarkThemeActive = isDarkThemeActive,
                            onSelectSkillLevel = viewModel::setSkillLevel,
                            onToggleTheme = {
                                val nextTheme = if (isDarkThemeActive) {
                                    ThemePreference.LIGHT
                                } else {
                                    ThemePreference.DARK
                                }
                                viewModel.setThemePreference(nextTheme)
                            },
                            onOpenLesson = { lessonId ->
                                navController.navigate(AcademyRoutes.lessonDetail(lessonId))
                            },
                            onOpenPractice = {
                                navigateToTab(AcademyRoutes.PRACTICE)
                            }
                        )
                    }

                    composable(AcademyRoutes.PATTERNS) {
                        PatternsScreen(
                            state = state,
                            onSelectCategory = viewModel::setPatternCategoryFilter
                        )
                    }

                    composable(AcademyRoutes.PRACTICE) {
                        PracticeScreen(
                            state = state,
                            onSimDecision = viewModel::submitSimulationDecision,
                            onNextSim = viewModel::nextSimulation,
                            onSelectQuizOption = viewModel::selectQuizOption,
                            onNextQuizQuestion = viewModel::nextQuizQuestion,
                            onRestartQuiz = viewModel::restartQuiz
                        )
                    }

                    composable(AcademyRoutes.TOOLS) {
                        ToolsScreen(
                            state = state,
                            onUpdateCalc = viewModel::updateCalculator,
                            onGlossaryQueryChange = viewModel::updateGlossaryQuery,
                            onSelectSkillLevel = viewModel::setSkillLevel,
                            onSelectTheme = viewModel::setThemePreference
                        )
                    }

                    composable(
                        route = AcademyRoutes.LESSON_DETAIL,
                        arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
                    ) { entry ->
                        val lessonId = entry.arguments?.getString("lessonId") ?: ""
                        val lesson = viewModel.findLesson(lessonId)
                        if (lesson != null) {
                            LessonDetailScreen(
                                lesson = lesson,
                                isCompleted = state.prefs.completedLessons.contains(lesson.id),
                                onToggleComplete = { viewModel.toggleLessonCompleted(lesson.id) },
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
