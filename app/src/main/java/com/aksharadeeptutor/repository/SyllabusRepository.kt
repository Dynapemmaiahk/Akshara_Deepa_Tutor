// FILE: app/src/main/java/com/aksharadeeptutor/repository/SyllabusRepository.kt
// PURPOSE: Repository for syllabus, questions, attempts, and mastery updates.
package com.aksharadeeptutor.repository

import com.aksharadeeptutor.data.dao.ChapterDao
import com.aksharadeeptutor.data.dao.QuestionDao
import com.aksharadeeptutor.data.dao.QuizAttemptDao
import com.aksharadeeptutor.data.dao.SubjectDao
import com.aksharadeeptutor.data.dao.SubjectWithChaptersDao
import com.aksharadeeptutor.data.entity.Chapter
import com.aksharadeeptutor.data.entity.Question
import com.aksharadeeptutor.data.entity.QuizAttempt
import com.aksharadeeptutor.data.entity.Subject
import com.aksharadeeptutor.data.entity.SubjectWithChapters
import kotlinx.coroutines.flow.Flow

class SyllabusRepository(
    private val subjectDao: SubjectDao,
    private val chapterDao: ChapterDao,
    private val subjectWithChaptersDao: SubjectWithChaptersDao,
    private val questionDao: QuestionDao,
    private val quizAttemptDao: QuizAttemptDao
) {
    val subjectsWithChapters: Flow<List<SubjectWithChapters>> = subjectWithChaptersDao.getAllSubjectsWithChapters()
    val allSubjects: Flow<List<Subject>> = subjectDao.getAllSubjects()
    val allChapters: Flow<List<Chapter>> = chapterDao.getAllChapters()

    fun getChaptersBySubject(subjectId: Long): Flow<List<Chapter>> = chapterDao.getChaptersBySubject(subjectId)
    suspend fun updateCompletion(id: Long, isCompleted: Boolean) = chapterDao.updateCompletion(id, isCompleted)
    suspend fun updateMasteryScore(id: Long, score: Float) = chapterDao.updateMasteryScore(id, score)
    suspend fun get5RandomQuestions(chapterId: Long): List<Question> = questionDao.get5RandomQuestions(chapterId)
    suspend fun insertAttempt(attempt: QuizAttempt) = quizAttemptDao.insertAttempt(attempt)
    fun getAvgScoreByChapter(chapterId: Long): Flow<Float?> = quizAttemptDao.getAvgScoreByChapter(chapterId)
    suspend fun getAvgScoreByChapterOnce(chapterId: Long): Float = quizAttemptDao.getAvgScoreByChapterOnce(chapterId) ?: 0f
    suspend fun updateCompletionAndMastery(id: Long, isCompleted: Boolean, score: Float) = chapterDao.updateCompletionAndMastery(id, isCompleted, score)
}
