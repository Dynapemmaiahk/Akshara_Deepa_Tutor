// FILE: app/src/main/java/com/aksharadeeptutor/data/entity/User.kt
// PURPOSE: Room entity for the single local learner profile.
package com.aksharadeeptutor.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: Int = 1,
    val name: String,
    val className: String,
    val dailyGoalMinutes: Int,
    val streakCount: Int = 0,
    val lastActiveDate: String = ""
)
