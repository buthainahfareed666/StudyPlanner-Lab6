package com.example.studyplanner

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class PlannerUiState(
    val greeting: String = "Welcome back, Student!",
    val tasks: List<StudyTask> = emptyList()
)

@Composable
fun TaskItem(
    task: StudyTask,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onTaskClick(task.id) }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Checkbox(
                checked = task.isDone,
                onCheckedChange = { checked -> onDoneChange(task.id, checked) }
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = task.course,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val doneCount = uiState.tasks.count { it.isDone }
    val totalCount = uiState.tasks.size

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = uiState.greeting,
            style = MaterialTheme.typography.headlineSmall
        )
        Text(
            text = "$doneCount of $totalCount done",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
        HorizontalDivider()
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(uiState.tasks, key = { it.id }) { task ->
                TaskItem(
                    task = task,
                    onTaskClick = onTaskClick,
                    onDoneChange = onDoneChange
                )
            }
        }
    }
}

@Composable
fun PlannerHomeRoute(
    onTaskClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var tasks by remember {
        mutableStateOf(
            listOf(
                StudyTask(1, "Complete Lab 7 Exercises", "CSC 402", isDone = true),
                StudyTask(2, "Review Lecture 7 Slides", "CSC 402", isDone = true),
                StudyTask(3, "Design Prototype Wireframes", "HCI 301", isDone = false),
                StudyTask(4, "Solve Image Filtering Sheet", "DIP 410", isDone = false),
                StudyTask(5, "Prepare Group Presentation", "CSC 402", isDone = false)
            )
        )
    }

    PlannerHomeScreen(
        uiState = PlannerUiState(tasks = tasks),
        onTaskClick = onTaskClick,
        onDoneChange = { id, done ->
            tasks = tasks.map { if (it.id == id) it.copy(isDone = done) else it }
        },
        modifier = modifier
    )
}

// --- Three required @Preview functions (P4.6) ---

@Preview(showBackground = true)
@Composable
fun TaskItemNotDonePreview() {
    TaskItem(
        task = StudyTask(1, "Design Prototype Wireframes", "HCI 301", isDone = false),
        onTaskClick = {},
        onDoneChange = { _, _ -> }
    )
}

@Preview(showBackground = true)
@Composable
fun TaskItemDonePreview() {
    TaskItem(
        task = StudyTask(2, "Complete Lab 7 Exercises", "CSC 402", isDone = true),
        onTaskClick = {},
        onDoneChange = { _, _ -> }
    )
}

@Preview(showBackground = true)
@Composable
fun PlannerHomeScreenPreview() {
    PlannerHomeScreen(
        uiState = PlannerUiState(
            tasks = listOf(
                StudyTask(1, "Complete Lab 7 Exercises", "CSC 402", isDone = true),
                StudyTask(2, "Review Lecture 7 Slides", "CSC 402", isDone = true),
                StudyTask(3, "Design Prototype Wireframes", "HCI 301", isDone = false),
                StudyTask(4, "Solve Image Filtering Sheet", "DIP 410", isDone = false),
                StudyTask(5, "Prepare Group Presentation", "CSC 402", isDone = false)
            )
        ),
        onTaskClick = {},
        onDoneChange = { _, _ -> }
    )
}

