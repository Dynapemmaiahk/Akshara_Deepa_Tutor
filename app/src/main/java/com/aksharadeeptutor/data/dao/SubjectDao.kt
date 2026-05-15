// FILE: app/src/main/java/com/aksharadeeptutor/data/dao/SubjectDao.kt
// PURPOSE: DAO for subject streams and seed insertion.
package com.aksharadeeptutor.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.aksharadeeptutor.data.entity.Subject
import kotlinx.coroutines.flow.Flow

@Dao
interface SubjectDao {
    @Query("SELECT * FROM subjects ORDER BY id")
    fun getAllSubjects(): Flow<List<Subject>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(subjects: List<Subject>): List<Long>
}
