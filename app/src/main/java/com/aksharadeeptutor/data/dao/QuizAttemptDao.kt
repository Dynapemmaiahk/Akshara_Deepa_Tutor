// FILE: app/src/main/java/com/aksharadeeptutor/data/dao/QuizAttemptDao.kt
// PURPOSE: DAO for quiz attempts and mastery percentage averages.
package com.aksharadeeptutor.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.aksharadeeptutor.data.entity.QuizAttempt
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizAttemptDao {
    @Insert
    suspend fun insertAttempt(attempt: QuizAttempt)

    @Query("SELECT AVG(score * 100.0 / totalQuestions) FROM quiz_attempts WHERE chapterId = :chapterId")
    fun getAvgScoreByChapter(chapterId: Long): Flow<Float?>

    @Query("SELECT AVG(score * 100.0 / totalQuestions) FROM quiz_attempts WHERE chapterId = :chapterId")
    suspend fun getAvgScoreByChapterOnce(chapterId: Long): Float?
}
