// FILE: app/src/main/java/com/aksharadeeptutor/data/dao/UserDao.kt
// PURPOSE: DAO for local learner profile access.
package com.aksharadeeptutor.data.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.aksharadeeptutor.data.entity.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Upsert
    suspend fun upsertUser(user: User)

    @Query("SELECT * FROM users WHERE id = 1 LIMIT 1")
    fun getUser(): Flow<User?>
}
