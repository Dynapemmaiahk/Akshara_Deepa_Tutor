// FILE: app/src/main/java/com/aksharadeeptutor/viewmodel/SyllabusViewModel.kt
// PURPOSE: ViewModel for syllabus completion and overall progress.
package com.aksharadeeptutor.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.aksharadeeptutor.data.entity.SubjectWithChapters
import com.aksharadeeptutor.repository.SyllabusRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SyllabusViewModel(private val repository: SyllabusRepository) : ViewModel() {
    val subjectsWithChapters: StateFlow<List<SubjectWithChapters>> = repository.subjectsWithChapters
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val overallProgress: StateFlow<Float> = repository.allChapters
        .combine(MutableStateFlow(Unit)) { chapters, _ ->
            if (chapters.isEmpty()) 0f else chapters.count { it.isCompleted }.toFloat() / chapters.size
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0f)

    fun toggleChapterCompletion(id: Long, checked: Boolean) {
        viewModelScope.launch {
            try {
                repository.updateCompletion(id, checked)
            } catch (exception: Exception) {
                Log.e("SyllabusViewModel", "Toggle failed", exception)
            }
        }
    }

    class Factory(private val repository: SyllabusRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T = SyllabusViewModel(repository) as T
    }
}
