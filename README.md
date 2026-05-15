# Akshara-Deepa Tutor

## Project Overview

Akshara-Deepa Tutor is an Android-based educational application developed using Kotlin in Android Studio. The application is designed to help students learn subjects in an organized manner through quizzes, progress tracking, and performance analysis. The app works as a smart learning assistant that allows students to study chapter-wise content, attempt quizzes, and identify their strengths and weak areas.

---

# Features

## 1. Student Login

* Students can enter their details and access the application.
* User information is stored locally using Room Database.

## 2. Dashboard

* Displays subjects and learning progress.
* Shows study streak and quiz performance summary.

## 3. Subject & Chapter Management

* Subjects are displayed in a structured format.
* Chapters are organized subject-wise.

## 4. Quiz System

* Chapter-wise multiple-choice quizzes.
* Automatic score calculation.
* Correct and wrong answer validation.

## 5. Quiz Result Analysis

* Displays quiz scores instantly.
* Shows performance analysis and review answers.

## 6. Strength Map

* Identifies strong and weak subjects.
* Helps students focus on weak chapters.

## 7. Offline Support

* Uses Room Database for local data storage.
* Application works without internet connection.

## 8. Daily Study Reminder

* Uses WorkManager to send daily study reminders.

---

# Technologies Used

* Kotlin
* Android Studio
* Room Database
* MVVM Architecture
* RecyclerView
* Fragments & Navigation Component
* WorkManager

---

# Project Architecture

The project follows MVVM (Model View ViewModel) Architecture.

## Model

Handles:

* Database
* Entities
* Data classes

Examples:

* User
* Subject
* Question
* QuizAttempt

## View

Handles:

* Activities
* Fragments
* XML layouts

## ViewModel

Acts as a bridge between UI and database.
Handles:

* Quiz logic
* Progress calculation
* Data management

---

# Room Database Implementation

Room Database is used for local storage of:

* Student details
* Subjects
* Chapters
* Quiz questions
* Quiz scores
* Performance history

## Main Components

### Entity

Represents database tables.

```kotlin
@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String
)
```

### DAO (Data Access Object)

Handles database operations.

```kotlin
@Dao
interface UserDao {

    @Insert
    suspend fun insertUser(user: User)

    @Query("SELECT * FROM users")
    fun getAllUsers(): List<User>
}
```

### Database Class

Connects entities and DAO classes.

```kotlin
@Database(
    entities = [User::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
}
```

---

# Project Workflow

1. User logs into the application.
2. Subjects and chapters are displayed.
3. Student attempts quizzes.
4. Quiz scores are stored in Room Database.
5. Dashboard fetches stored data.
6. Strength Map analyzes weak and strong areas.
7. Daily reminders help maintain consistency.

---

# Database Inspection

Stored Room Database data can be viewed using:

```text
View → Tool Windows → App Inspection → Database Inspector
```

Database location:

```text
/data/data/your.package.name/databases/
```

---

# Advantages of the Project

* Offline learning support
* Personalized learning analysis
* Simple and user-friendly interface
* Organized study structure
* Efficient local data storage

---

# Challenges Faced

* Managing Room Database relationships
* Handling fragment navigation
* Maintaining quiz state during screen changes
* Implementing performance analysis

---

# Future Enhancements

* Firebase cloud synchronization
* AI-based question recommendations
* Multi-language support
* Teacher dashboard
* Online quiz system
* Leaderboard functionality

---

# Conclusion

Akshara-Deepa Tutor is a smart educational Android application that combines learning, quiz management, and progress tracking into a single platform. The project demonstrates Android development concepts including Kotlin programming, MVVM architecture, Room Database integration, and modern UI development te
