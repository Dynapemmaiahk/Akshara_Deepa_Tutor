// FILE: app/src/main/java/com/aksharadeeptutor/data/entity/Chapter.kt
// PURPOSE: Room entity for subject chapters and mastery state.
package com.aksharadeeptutor.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "chapters",
    foreignKeys = [
        ForeignKey(
            entity = Subject::class,
            parentColumns = ["id"],
            childColumns = ["subjectId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("subjectId")]
)
data class Chapter(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val subjectId: Long,
    val title: String,
    val isCompleted: Boolean = false,
    val masteryScore: Float = 0f
)
