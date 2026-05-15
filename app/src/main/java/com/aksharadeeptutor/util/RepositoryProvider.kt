// FILE: app/src/main/java/com/aksharadeeptutor/util/RepositoryProvider.kt
// PURPOSE: Manual dependency provider for repositories.
package com.aksharadeeptutor.util

import android.content.Context
import com.aksharadeeptutor.data.db.AppDatabase
import com.aksharadeeptutor.repository.SyllabusRepository
import com.aksharadeeptutor.repository.UserRepository

object RepositoryProvider {
    fun syllabusRepository(context: Context): SyllabusRepository {
        val database = AppDatabase.getDatabase(context)
        return SyllabusRepository(
            database.subjectDao(),
            database.chapterDao(),
            database.subjectWithChaptersDao(),
            database.questionDao(),
            database.quizAttemptDao()
        )
    }

    fun userRepository(context: Context): UserRepository {
        val database = AppDatabase.getDatabase(context)
        val prefs = context.getSharedPreferences(UserRepository.PREFS_NAME, Context.MODE_PRIVATE)
        return UserRepository(database.userDao(), prefs)
    }
}
