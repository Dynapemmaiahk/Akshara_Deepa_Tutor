// FILE: app/src/main/java/com/aksharadeeptutor/data/dao/QuestionDao.kt
// PURPOSE: DAO for quiz question reads and seed insertion.
package com.aksharadeeptutor.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.aksharadeeptutor.data.entity.Question

@Dao
interface QuestionDao {
    @Query("SELECT * FROM questions WHERE chapterId = :chapterId ORDER BY RANDOM() LIMIT 5")
    suspend fun get5RandomQuestions(chapterId: Long): List<Question>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(questions: List<Question>)
}
