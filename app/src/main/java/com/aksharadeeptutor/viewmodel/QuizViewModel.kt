// FILE: app/src/main/java/com/aksharadeeptutor/viewmodel/QuizViewModel.kt
// PURPOSE: ViewModel for chapter quiz state, countdown, scoring, and review data.
package com.aksharadeeptutor.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.aksharadeeptutor.data.entity.Question
import com.aksharadeeptutor.data.entity.QuizAttempt
import com.aksharadeeptutor.repository.SyllabusRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ReviewAnswer(
    val question: Question,
    val studentAnswer: String,
    val correctAnswer: String
)

class QuizViewModel(private val repository: SyllabusRepository) : ViewModel() {
    private val _questions = MutableStateFlow<List<Question>>(emptyList())
    val questions: StateFlow<List<Question>> = _questions.asStateFlow()
    private val _currentIndex = MutableStateFlow(0)
    val currentIndex: StateFlow<Int> = _currentIndex.asStateFlow()
    private val _selectedAnswer = MutableStateFlow<String?>(null)
    val selectedAnswer: StateFlow<String?> = _selectedAnswer.asStateFlow()
    private val _isAnswered = MutableStateFlow(false)
    val isAnswered: StateFlow<Boolean> = _isAnswered.asStateFlow()
    private val _timeLeftSeconds = MutableStateFlow(60)
    val timeLeftSeconds: StateFlow<Int> = _timeLeftSeconds.asStateFlow()
    private val _quizFinished = MutableStateFlow(false)
    val quizFinished: StateFlow<Boolean> = _quizFinished.asStateFlow()
    private val _score = MutableStateFlow(0)
    val score: StateFlow<Int> = _score.asStateFlow()
    private val _timeTaken = MutableStateFlow(0)
    val timeTaken: StateFlow<Int> = _timeTaken.asStateFlow()
    private val _reviewAnswers = MutableStateFlow<List<ReviewAnswer>>(emptyList())
    val reviewAnswers: StateFlow<List<ReviewAnswer>> = _reviewAnswers.asStateFlow()
    private val _masteryScore = MutableStateFlow(0f)
    val masteryScore: StateFlow<Float> = _masteryScore.asStateFlow()
    private var countDownJob: Job? = null
    private var resultSaved = false

    fun loadQuestions(chapterId: Long) {
        viewModelScope.launch {
            try {
                _questions.value = repository.get5RandomQuestions(chapterId)
                _currentIndex.value = 0
                _selectedAnswer.value = null
                _isAnswered.value = false
                _timeLeftSeconds.value = 60
                _quizFinished.value = false
                _score.value = 0
                _timeTaken.value = 0
                _reviewAnswers.value = emptyList()
                _masteryScore.value = 0f
                resultSaved = false
                startTimer()
            } catch (exception: Exception) {
                Log.e("QuizViewModel", "Load questions failed", exception)
            }
        }
    }

    fun startTimer() {
        countDownJob?.cancel()
        countDownJob = viewModelScope.launch {
            while (_timeLeftSeconds.value > 0 && !_isAnswered.value && !_quizFinished.value) {
                delay(1_000L)
                _timeLeftSeconds.value = _timeLeftSeconds.value - 1
                _timeTaken.value = _timeTaken.value + 1
            }
            if (_timeLeftSeconds.value == 0 && !_isAnswered.value) submitAnswer("")
        }
    }

    fun submitAnswer(selected: String) {
        if (_isAnswered.value) return
        countDownJob?.cancel()
        val question = _questions.value.getOrNull(_currentIndex.value) ?: return
        _selectedAnswer.value = selected
        _isAnswered.value = true
        if (selected == question.correctOption) _score.value = _score.value + 1
        _reviewAnswers.value = _reviewAnswers.value + ReviewAnswer(question, selected, question.correctOption)
    }

    fun nextQuestion() {
        if (_currentIndex.value < _questions.value.lastIndex) {
            _currentIndex.value = _currentIndex.value + 1
            _selectedAnswer.value = null
            _isAnswered.value = false
            _timeLeftSeconds.value = 60
            startTimer()
        } else {
            countDownJob?.cancel()
            _quizFinished.value = true
        }
    }

    fun saveResult(chapterId: Long) {
        if (resultSaved) return
        resultSaved = true
        viewModelScope.launch {
            try {
                repository.insertAttempt(
                    QuizAttempt(
                        chapterId = chapterId,
                        score = _score.value,
                        totalQuestions = _questions.value.size.coerceAtLeast(1),
                        timeTakenSeconds = _timeTaken.value
                    )
                )
                val newMastery = repository.getAvgScoreByChapterOnce(chapterId)
                _masteryScore.value = newMastery
                repository.updateCompletionAndMastery(chapterId, newMastery >= 40f, newMastery)
            } catch (exception: Exception) {
                Log.e("QuizViewModel", "Save result failed", exception)
            }
        }
    }

    override fun onCleared() {
        countDownJob?.cancel()
        super.onCleared()
    }

    class Factory(private val repository: SyllabusRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T = QuizViewModel(repository) as T
    }
}
