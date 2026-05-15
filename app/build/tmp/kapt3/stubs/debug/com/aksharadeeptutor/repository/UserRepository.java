package com.aksharadeeptutor.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013J\u0014\u0010\u0015\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u000fJ\u0016\u0010\u001b\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lcom/aksharadeeptutor/repository/UserRepository;", "", "userDao", "Lcom/aksharadeeptutor/data/dao/UserDao;", "prefs", "Landroid/content/SharedPreferences;", "(Lcom/aksharadeeptutor/data/dao/UserDao;Landroid/content/SharedPreferences;)V", "getPrefs", "()Landroid/content/SharedPreferences;", "user", "Lkotlinx/coroutines/flow/Flow;", "Lcom/aksharadeeptutor/data/entity/User;", "getUser", "()Lkotlinx/coroutines/flow/Flow;", "isLoggedIn", "", "saveReminder", "", "hour", "", "minute", "saveSelectedSubjects", "subjects", "", "", "setLoggedIn", "value", "upsertUser", "(Lcom/aksharadeeptutor/data/entity/User;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_debug"})
public final class UserRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.aksharadeeptutor.data.dao.UserDao userDao = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.SharedPreferences prefs = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<com.aksharadeeptutor.data.entity.User> user = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREFS_NAME = "akshara_deepa_prefs";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String KEY_LOGGED_IN = "is_logged_in";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String KEY_REMINDER_HOUR = "reminder_hour";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String KEY_REMINDER_MINUTE = "reminder_minute";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String KEY_SELECTED_SUBJECTS = "selected_subjects";
    @org.jetbrains.annotations.NotNull()
    public static final com.aksharadeeptutor.repository.UserRepository.Companion Companion = null;
    
    public UserRepository(@org.jetbrains.annotations.NotNull()
    com.aksharadeeptutor.data.dao.UserDao userDao, @org.jetbrains.annotations.NotNull()
    android.content.SharedPreferences prefs) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final android.content.SharedPreferences getPrefs() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.aksharadeeptutor.data.entity.User> getUser() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object upsertUser(@org.jetbrains.annotations.NotNull()
    com.aksharadeeptutor.data.entity.User user, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    public final void setLoggedIn(boolean value) {
    }
    
    public final boolean isLoggedIn() {
        return false;
    }
    
    public final void saveReminder(int hour, int minute) {
    }
    
    public final void saveSelectedSubjects(@org.jetbrains.annotations.NotNull()
    java.util.Set<java.lang.String> subjects) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/aksharadeeptutor/repository/UserRepository$Companion;", "", "()V", "KEY_LOGGED_IN", "", "KEY_REMINDER_HOUR", "KEY_REMINDER_MINUTE", "KEY_SELECTED_SUBJECTS", "PREFS_NAME", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}