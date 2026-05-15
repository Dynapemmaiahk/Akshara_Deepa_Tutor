// FILE: app/src/main/java/com/aksharadeeptutor/viewmodel/DashboardViewModel.kt
// PURPOSE: ViewModel for dashboard profile, progress, streak, and gap alert.
package com.aksharadeeptutor.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.aksharadeeptutor.data.entity.SubjectWithChapters
import com.aksharadeeptutor.data.entity.User
import com.aksharadeeptutor.repository.SyllabusRepository
import com.aksharadeeptutor.repository.UserRepository
import com.aksharadeeptutor.util.StreakManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class DashboardState(
    val user: User? = null,
    val overallProgress: Float = 0f,
    val completedChapters: Int = 0,
    val totalChapters: Int = 0,
    val streak: Int = 0,
    val gapAlertSubject: SubjectWithChapters? = null
)

class DashboardViewModel(
    syllabusRepository: SyllabusRepository,
    private val userRepository: UserRepository
) : ViewModel() {
    val dashboardState: StateFlow<DashboardState> = combine(
        userRepository.user,
        syllabusRepository.subjectsWithChapters.map { subjects ->
            val chapters = subjects.flatMap { it.chapters }
            val completed = chapters.count { it.isCompleted }
            val gap = subjects.firstOrNull { subject ->
                subject.chapters.isNotEmpty() && subject.chapters.map { it.masteryScore }.average() < 40.0
            }
            Triple(subjects, completed, gap)
        }
    ) { user, data ->
        val chapters = data.first.flatMap { it.chapters }
        DashboardState(
            user = user,
            overallProgress = if (chapters.isEmpty()) 0f else data.second.toFloat() / chapters.size,
            completedChapters = data.second,
            totalChapters = chapters.size,
            streak = StreakManager.currentStreak(userRepository.prefs),
            gapAlertSubject = data.third
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DashboardState())

    fun updateStreak(): Int = StreakManager.updateStreak(userRepository.prefs)

    class Factory(
        private val syllabusRepository: SyllabusRepository,
        private val userRepository: UserRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T = DashboardViewModel(syllabusRepository, userRepository) as T
    }
}
