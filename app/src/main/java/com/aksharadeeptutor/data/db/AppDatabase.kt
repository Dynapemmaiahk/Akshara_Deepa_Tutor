// FILE: app/src/main/java/com/aksharadeeptutor/data/db/AppDatabase.kt
// PURPOSE: Room singleton database with offline seed callback.
package com.aksharadeeptutor.data.db

import android.content.Context
import android.util.Log
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.aksharadeeptutor.data.dao.ChapterDao
import com.aksharadeeptutor.data.dao.QuestionDao
import com.aksharadeeptutor.data.dao.QuizAttemptDao
import com.aksharadeeptutor.data.dao.SubjectDao
import com.aksharadeeptutor.data.dao.SubjectWithChaptersDao
import com.aksharadeeptutor.data.dao.UserDao
import com.aksharadeeptutor.data.entity.Chapter
import com.aksharadeeptutor.data.entity.Question
import com.aksharadeeptutor.data.entity.QuizAttempt
import com.aksharadeeptutor.data.entity.Subject
import com.aksharadeeptutor.data.entity.User
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [User::class, Subject::class, Chapter::class, Question::class, QuizAttempt::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun subjectDao(): SubjectDao
    abstract fun chapterDao(): ChapterDao
    abstract fun subjectWithChaptersDao(): SubjectWithChaptersDao
    abstract fun questionDao(): QuestionDao
    abstract fun quizAttemptDao(): QuizAttemptDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null
        private const val DATABASE_NAME = "akshara_deepa_tutor.db"

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    DATABASE_NAME
                )
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            INSTANCE?.let { database ->
                                CoroutineScope(Dispatchers.IO).launch {
                                    try {
                                        SeedData.seedDatabase(database)
                                    } catch (exception: Exception) {
                                        Log.e("AppDatabase", "Seed failed", exception)
                                    }
                                }
                            }
                        }
                    })
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
