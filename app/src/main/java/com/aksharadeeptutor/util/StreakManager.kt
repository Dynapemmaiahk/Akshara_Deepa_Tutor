// FILE: app/src/main/java/com/aksharadeeptutor/util/StreakManager.kt
// PURPOSE: SharedPreferences-backed consecutive study day tracker.
package com.aksharadeeptutor.util

import android.content.SharedPreferences
import java.time.LocalDate

object StreakManager {
    private const val KEY_STREAK = "streak_count"
    private const val KEY_LAST_ACTIVE = "last_active_date"

    fun updateStreak(prefs: SharedPreferences): Int {
        val today = LocalDate.now()
        val todayText = today.toString()
        val lastDate = prefs.getString(KEY_LAST_ACTIVE, "") ?: ""
        val existing = prefs.getInt(KEY_STREAK, 0)
        if (lastDate == todayText) return existing
        val newStreak = if (lastDate == today.minusDays(1).toString()) existing + 1 else 1
        prefs.edit()
            .putString(KEY_LAST_ACTIVE, todayText)
            .putInt(KEY_STREAK, newStreak)
            .apply()
        return newStreak
    }

    fun currentStreak(prefs: SharedPreferences): Int = prefs.getInt(KEY_STREAK, 0)
}
