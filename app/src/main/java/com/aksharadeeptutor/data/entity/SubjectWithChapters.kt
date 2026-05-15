// FILE: app/src/main/java/com/aksharadeeptutor/data/entity/SubjectWithChapters.kt
// PURPOSE: Room relation pairing each subject with its chapters.
package com.aksharadeeptutor.data.entity

import androidx.room.Embedded
import androidx.room.Relation

data class SubjectWithChapters(
    @Embedded val subject: Subject,
    @Relation(parentColumn = "id", entityColumn = "subjectId")
    val chapters: List<Chapter>
)
