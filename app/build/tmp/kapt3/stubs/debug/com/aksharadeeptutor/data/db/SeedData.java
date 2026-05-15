package com.aksharadeeptutor.data.db;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0002J\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\rH\u0002JH\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0002J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@\u00a2\u0006\u0002\u0010\u001b\u00a8\u0006\u001c"}, d2 = {"Lcom/aksharadeeptutor/data/db/SeedData;", "", "()V", "buildChapters", "", "Lkotlin/Pair;", "", "Lcom/aksharadeeptutor/data/entity/Chapter;", "subjectIds", "", "buildQuestions", "Lcom/aksharadeeptutor/data/entity/Question;", "ids", "", "q", "chapterId", "text", "a", "b", "c", "d", "correct", "explanation", "seedDatabase", "", "database", "Lcom/aksharadeeptutor/data/db/AppDatabase;", "(Lcom/aksharadeeptutor/data/db/AppDatabase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class SeedData {
    @org.jetbrains.annotations.NotNull()
    public static final com.aksharadeeptutor.data.db.SeedData INSTANCE = null;
    
    private SeedData() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object seedDatabase(@org.jetbrains.annotations.NotNull()
    com.aksharadeeptutor.data.db.AppDatabase database, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final java.util.List<kotlin.Pair<java.lang.String, com.aksharadeeptutor.data.entity.Chapter>> buildChapters(java.util.List<java.lang.Long> subjectIds) {
        return null;
    }
    
    private final com.aksharadeeptutor.data.entity.Question q(long chapterId, java.lang.String text, java.lang.String a, java.lang.String b, java.lang.String c, java.lang.String d, java.lang.String correct, java.lang.String explanation) {
        return null;
    }
    
    private final java.util.List<com.aksharadeeptutor.data.entity.Question> buildQuestions(java.util.Map<java.lang.String, java.lang.Long> ids) {
        return null;
    }
}