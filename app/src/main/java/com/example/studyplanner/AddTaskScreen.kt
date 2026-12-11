package com.example.studyplanner



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun AddTaskRoute(
    modifier: Modifier = Modifier,
    taskViewModel: TaskViewModel = viewModel()
) {

    var taskTitle by rememberSaveable { mutableStateOf("") }
    var isReminderEnabled by rememberSaveable { mutableStateOf(false) }

    AddTaskScreen(
        taskTitle = taskTitle,
        onTaskTitleChange = { taskTitle = it },
        isReminderEnabled = isReminderEnabled,
        onReminderChange = { isReminderEnabled = it },
        tasks = taskViewModel.tasks,
        onAddTaskClick = {
            taskViewModel.addTask(title = taskTitle, hasReminder = isReminderEnabled)

            taskTitle = ""
            isReminderEnabled = false
        },
        modifier = modifier
    )
}


@Composable
fun AddTaskScreen(
    taskTitle: String,
    onTaskTitleChange: (String) -> Unit,
    isReminderEnabled: Boolean,
    onReminderChange: (Boolean) -> Unit,
    tasks: List<StudyTask>,
    onAddTaskClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Study Planner",
            style = MaterialTheme.typography.headlineMedium
        )


        OutlinedTextField(
            value = taskTitle,
            onValueChange = onTaskTitleChange,
            label = { Text("Task title") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )


        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Set Reminder")
            Switch(
                checked = isReminderEnabled,
                onCheckedChange = onReminderChange
            )
        }


        Button(
            onClick = onAddTaskClick,
            modifier = Modifier.fillMaxWidth(),
            enabled = taskTitle.isNotBlank()
        ) {
            Text("Add Task")
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

        Text(
            text = "Tasks (${tasks.size})",
            style = MaterialTheme.typography.titleMedium
        )


        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(tasks) { task ->
                TaskItemCard(task = task)
            }
        }
    }
}

@Composable
fun TaskItemCard(task: StudyTask) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = task.title, style = MaterialTheme.typography.bodyLarge)
            if (task.hasReminder) {
                Text(
                    text = "🔔 Reminder",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun AddTaskScreenPreview() {
    AddTaskScreen(
        taskTitle = "Review Lab 6",
        onTaskTitleChange = {},
        isReminderEnabled = true,
        onReminderChange = {},
        tasks = listOf(
            StudyTask("CSC 402 Assignment", true),
            StudyTask("Read Chapter 11", false)
        ),
        onAddTaskClick = {}
    )
}