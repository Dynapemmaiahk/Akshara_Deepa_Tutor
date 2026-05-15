// FILE: app/src/main/java/com/aksharadeeptutor/repository/UserRepository.kt
// PURPOSE: Repository for Room user profile and SharedPreferences app state.
package com.aksharadeeptutor.repository

import android.content.SharedPreferences
import com.aksharadeeptutor.data.dao.UserDao
import com.aksharadeeptutor.data.entity.User
import kotlinx.coroutines.flow.Flow

class UserRepository(
    private val userDao: UserDao,
    val prefs: SharedPreferences
) {
    val user: Flow<User?> = userDao.getUser()

    suspend fun upsertUser(user: User) {
        userDao.upsertUser(user)
    }

    fun setLoggedIn(value: Boolean) {
        prefs.edit().putBoolean(KEY_LOGGED_IN, value).apply()
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_LOGGED_IN, false)

    fun saveReminder(hour: Int, minute: Int) {
        prefs.edit()
            .putInt(KEY_REMINDER_HOUR, hour)
            .putInt(KEY_REMINDER_MINUTE, minute)
            .apply()
    }

    fun saveSelectedSubjects(subjects: Set<String>) {
        prefs.edit().putStringSet(KEY_SELECTED_SUBJECTS, subjects).apply()
    }

    companion object {
        const val PREFS_NAME = "akshara_deepa_prefs"
        const val KEY_LOGGED_IN = "is_logged_in"
        const val KEY_REMINDER_HOUR = "reminder_hour"
        const val KEY_REMINDER_MINUTE = "reminder_minute"
        const val KEY_SELECTED_SUBJECTS = "selected_subjects"
    }
}
