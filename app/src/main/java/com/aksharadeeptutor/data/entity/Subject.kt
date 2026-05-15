// FILE: app/src/main/java/com/aksharadeeptutor/data/entity/Subject.kt
// PURPOSE: Room entity for syllabus subjects.
package com.aksharadeeptutor.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "subjects")
data class Subject(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val iconRes: String
)
