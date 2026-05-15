// FILE: app/src/main/java/com/aksharadeeptutor/data/entity/QuizAttempt.kt
// PURPOSE: Room entity for saved quiz attempts.
package com.aksharadeeptutor.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quiz_attempts")
data class QuizAttempt(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val chapterId: Long,
    val score: Int,
    val totalQuestions: Int = 5,
    val timeTakenSeconds: Int,
    val timestamp: Long = System.currentTimeMillis()
)
