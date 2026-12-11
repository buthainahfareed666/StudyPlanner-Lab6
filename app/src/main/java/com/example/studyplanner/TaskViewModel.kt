package com.example.studyplanner



import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel


data class StudyTask(
    val title: String,
    val hasReminder: Boolean
)

class TaskViewModel : ViewModel() {

    private val _tasks = mutableStateListOf<StudyTask>()
    val tasks: List<StudyTask> get() = _tasks


    fun addTask(title: String, hasReminder: Boolean) {
        if (title.isNotBlank()) {
            _tasks.add(StudyTask(title = title.trim(), hasReminder = hasReminder))
        }
    }
}