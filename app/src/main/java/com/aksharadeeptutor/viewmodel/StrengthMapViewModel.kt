// FILE: app/src/main/java/com/aksharadeeptutor/viewmodel/StrengthMapViewModel.kt
// PURPOSE: ViewModel for subject average mastery and strongest/weakest chapters.
package com.aksharadeeptutor.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.aksharadeeptutor.data.entity.Chapter
import com.aksharadeeptutor.repository.SyllabusRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class SubjectMastery(
    val subjectId: Long,
    val subjectName: String,
    val avgMastery: Float,
    val strongestChapter: Chapter,
    val weakestChapter: Chapter
)

class StrengthMapViewModel(repository: SyllabusRepository) : ViewModel() {
    val subjectMasteryList: StateFlow<List<SubjectMastery>> = repository.subjectsWithChapters
        .map { subjects ->
            subjects.mapNotNull { item ->
                if (item.chapters.isEmpty()) null else SubjectMastery(
                    subjectId = item.subject.id,
                    subjectName = item.subject.name,
                    avgMastery = item.chapters.map { it.masteryScore }.average().toFloat(),
                    strongestChapter = item.chapters.maxBy { it.masteryScore },
                    weakestChapter = item.chapters.minBy { it.masteryScore }
                )
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    class Factory(private val repository: SyllabusRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T = StrengthMapViewModel(repository) as T
    }
}
