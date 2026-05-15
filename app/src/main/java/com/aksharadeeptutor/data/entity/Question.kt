// FILE: app/src/main/java/com/aksharadeeptutor/data/entity/Question.kt
// PURPOSE: Room entity for chapter quiz questions.
package com.aksharadeeptutor.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "questions",
    foreignKeys = [
        ForeignKey(
            entity = Chapter::class,
            parentColumns = ["id"],
            childColumns = ["chapterId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("chapterId")]
)
data class Question(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val chapterId: Long,
    val questionText: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctOption: String,
    val explanation: String
)
