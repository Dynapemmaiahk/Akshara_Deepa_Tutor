package com.aksharadeeptutor.data.db;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\'\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&\u00a8\u0006\u0010"}, d2 = {"Lcom/aksharadeeptutor/data/db/AppDatabase;", "Landroidx/room/RoomDatabase;", "()V", "chapterDao", "Lcom/aksharadeeptutor/data/dao/ChapterDao;", "questionDao", "Lcom/aksharadeeptutor/data/dao/QuestionDao;", "quizAttemptDao", "Lcom/aksharadeeptutor/data/dao/QuizAttemptDao;", "subjectDao", "Lcom/aksharadeeptutor/data/dao/SubjectDao;", "subjectWithChaptersDao", "Lcom/aksharadeeptutor/data/dao/SubjectWithChaptersDao;", "userDao", "Lcom/aksharadeeptutor/data/dao/UserDao;", "Companion", "app_debug"})
@androidx.room.Database(entities = {com.aksharadeeptutor.data.entity.User.class, com.aksharadeeptutor.data.entity.Subject.class, com.aksharadeeptutor.data.entity.Chapter.class, com.aksharadeeptutor.data.entity.Question.class, com.aksharadeeptutor.data.entity.QuizAttempt.class}, version = 1, exportSchema = true)
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.aksharadeeptutor.data.db.AppDatabase INSTANCE;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String DATABASE_NAME = "akshara_deepa_tutor.db";
    @org.jetbrains.annotations.NotNull()
    public static final com.aksharadeeptutor.data.db.AppDatabase.Companion Companion = null;
    
    public AppDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.aksharadeeptutor.data.dao.UserDao userDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.aksharadeeptutor.data.dao.SubjectDao subjectDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.aksharadeeptutor.data.dao.ChapterDao chapterDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.aksharadeeptutor.data.dao.SubjectWithChaptersDao subjectWithChaptersDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.aksharadeeptutor.data.dao.QuestionDao questionDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.aksharadeeptutor.data.dao.QuizAttemptDao quizAttemptDao();
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/aksharadeeptutor/data/db/AppDatabase$Companion;", "", "()V", "DATABASE_NAME", "", "INSTANCE", "Lcom/aksharadeeptutor/data/db/AppDatabase;", "getDatabase", "context", "Landroid/content/Context;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.aksharadeeptutor.data.db.AppDatabase getDatabase(@org.jetbrains.annotations.NotNull()
        android.content.Context context) {
            return null;
        }
    }
}