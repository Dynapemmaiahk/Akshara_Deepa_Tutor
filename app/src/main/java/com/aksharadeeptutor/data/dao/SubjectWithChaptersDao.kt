// FILE: app/src/main/java/com/aksharadeeptutor/data/dao/SubjectWithChaptersDao.kt
// PURPOSE: DAO for subject and chapter relation streams.
package com.aksharadeeptutor.data.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import com.aksharadeeptutor.data.entity.SubjectWithChapters
import kotlinx.coroutines.flow.Flow

@Dao
interface SubjectWithChaptersDao {
    @Transaction
    @Query("SELECT * FROM subjects ORDER BY id")
    fun getAllSubjectsWithChapters(): Flow<List<SubjectWithChapters>>
}
