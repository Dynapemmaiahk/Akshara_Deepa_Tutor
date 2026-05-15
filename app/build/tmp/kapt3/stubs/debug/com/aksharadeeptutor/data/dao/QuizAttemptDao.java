package com.aksharadeeptutor.data.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\'J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\r\u00a8\u0006\u000e"}, d2 = {"Lcom/aksharadeeptutor/data/dao/QuizAttemptDao;", "", "getAvgScoreByChapter", "Lkotlinx/coroutines/flow/Flow;", "", "chapterId", "", "getAvgScoreByChapterOnce", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAttempt", "", "attempt", "Lcom/aksharadeeptutor/data/entity/QuizAttempt;", "(Lcom/aksharadeeptutor/data/entity/QuizAttempt;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@androidx.room.Dao()
public abstract interface QuizAttemptDao {
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertAttempt(@org.jetbrains.annotations.NotNull()
    com.aksharadeeptutor.data.entity.QuizAttempt attempt, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT AVG(score * 100.0 / totalQuestions) FROM quiz_attempts WHERE chapterId = :chapterId")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Float> getAvgScoreByChapter(long chapterId);
    
    @androidx.room.Query(value = "SELECT AVG(score * 100.0 / totalQuestions) FROM quiz_attempts WHERE chapterId = :chapterId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAvgScoreByChapterOnce(long chapterId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Float> $completion);
}