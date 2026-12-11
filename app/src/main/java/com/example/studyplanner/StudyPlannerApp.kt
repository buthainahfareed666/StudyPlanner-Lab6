package com.example.studyplanner

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

@Serializable object HomeRoute
@Serializable data class TaskDetailRoute(val taskId: Int)

@Composable
fun TaskDetailScreen(
    taskId: Int,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Task Details",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Selected Task ID: #$taskId",
            style = MaterialTheme.typography.bodyLarge
        )
        Button(
            onClick = {
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, "Working on Study Planner Task #$taskId")
                }
                context.startActivity(Intent.createChooser(shareIntent, "Share Task"))
            }
        ) {
            Text("Share Task")
        }
        OutlinedButton(onClick = onBackClick) {
            Text("Back to Tasks")
        }
    }
}

@Composable
fun StudyPlannerApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = HomeRoute,
        modifier = modifier
    ) {
        composable<HomeRoute> {
            PlannerHomeRoute(
                onTaskClick = { taskId ->
                    navController.navigate(TaskDetailRoute(taskId))
                }
            )
        }
        composable<TaskDetailRoute> { entry ->
            val detail = entry.toRoute<TaskDetailRoute>()
            TaskDetailScreen(
                taskId = detail.taskId,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}