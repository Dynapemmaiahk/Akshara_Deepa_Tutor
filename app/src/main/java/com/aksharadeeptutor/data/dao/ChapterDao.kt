// FILE: app/src/main/java/com/aksharadeeptutor/data/dao/ChapterDao.kt
// PURPOSE: DAO for chapter progress and mastery operations.
package com.aksharadeeptutor.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.aksharadeeptutor.data.entity.Chapter
import kotlinx.coroutines.flow.Flow

@Dao
interface ChapterDao {
    @Query("SELECT * FROM chapters WHERE subjectId = :subjectId ORDER BY id")
    fun getChaptersBySubject(subjectId: Long): Flow<List<Chapter>>

    @Query("UPDATE chapters SET isCompleted = :isCompleted WHERE id = :id")
    suspend fun updateCompletion(id: Long, isCompleted: Boolean)

    @Query("UPDATE chapters SET masteryScore = :score WHERE id = :id")
    suspend fun updateMasteryScore(id: Long, score: Float)

    @Query("SELECT * FROM chapters ORDER BY subjectId, id")
    fun getAllChapters(): Flow<List<Chapter>>

    @Query("UPDATE chapters SET isCompleted = :isCompleted, masteryScore = :score WHERE id = :id")
    suspend fun updateCompletionAndMastery(id: Long, isCompleted: Boolean, score: Float)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(chapters: List<Chapter>): List<Long>
}
