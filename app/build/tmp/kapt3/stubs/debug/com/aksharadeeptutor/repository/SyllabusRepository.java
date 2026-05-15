package com.aksharadeeptutor.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u000e2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0016\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010\u001dJ\u001a\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\"\u001a\u00020\u001cJ\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0086@\u00a2\u0006\u0002\u0010\'J\u001e\u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020+H\u0086@\u00a2\u0006\u0002\u0010,J&\u0010-\u001a\u00020$2\u0006\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020+2\u0006\u0010.\u001a\u00020\u001fH\u0086@\u00a2\u0006\u0002\u0010/J\u001e\u00100\u001a\u00020$2\u0006\u0010)\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u001fH\u0086@\u00a2\u0006\u0002\u00101R\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u000f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u000f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012\u00a8\u00062"}, d2 = {"Lcom/aksharadeeptutor/repository/SyllabusRepository;", "", "subjectDao", "Lcom/aksharadeeptutor/data/dao/SubjectDao;", "chapterDao", "Lcom/aksharadeeptutor/data/dao/ChapterDao;", "subjectWithChaptersDao", "Lcom/aksharadeeptutor/data/dao/SubjectWithChaptersDao;", "questionDao", "Lcom/aksharadeeptutor/data/dao/QuestionDao;", "quizAttemptDao", "Lcom/aksharadeeptutor/data/dao/QuizAttemptDao;", "(Lcom/aksharadeeptutor/data/dao/SubjectDao;Lcom/aksharadeeptutor/data/dao/ChapterDao;Lcom/aksharadeeptutor/data/dao/SubjectWithChaptersDao;Lcom/aksharadeeptutor/data/dao/QuestionDao;Lcom/aksharadeeptutor/data/dao/QuizAttemptDao;)V", "allChapters", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/aksharadeeptutor/data/entity/Chapter;", "getAllChapters", "()Lkotlinx/coroutines/flow/Flow;", "allSubjects", "Lcom/aksharadeeptutor/data/entity/Subject;", "getAllSubjects", "subjectsWithChapters", "Lcom/aksharadeeptutor/data/entity/SubjectWithChapters;", "getSubjectsWithChapters", "get5RandomQuestions", "Lcom/aksharadeeptutor/data/entity/Question;", "chapterId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAvgScoreByChapter", "", "getAvgScoreByChapterOnce", "getChaptersBySubject", "subjectId", "insertAttempt", "", "attempt", "Lcom/aksharadeeptutor/data/entity/QuizAttempt;", "(Lcom/aksharadeeptutor/data/entity/QuizAttempt;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCompletion", "id", "isCompleted", "", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCompletionAndMastery", "score", "(JZFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMasteryScore", "(JFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class SyllabusRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.aksharadeeptutor.data.dao.SubjectDao subjectDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.aksharadeeptutor.data.dao.ChapterDao chapterDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.aksharadeeptutor.data.dao.SubjectWithChaptersDao subjectWithChaptersDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.aksharadeeptutor.data.dao.QuestionDao questionDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.aksharadeeptutor.data.dao.QuizAttemptDao quizAttemptDao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.aksharadeeptutor.data.entity.SubjectWithChapters>> subjectsWithChapters = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.aksharadeeptutor.data.entity.Subject>> allSubjects = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.aksharadeeptutor.data.entity.Chapter>> allChapters = null;
    
    public SyllabusRepository(@org.jetbrains.annotations.NotNull()
    com.aksharadeeptutor.data.dao.SubjectDao subjectDao, @org.jetbrains.annotations.NotNull()
    com.aksharadeeptutor.data.dao.ChapterDao chapterDao, @org.jetbrains.annotations.NotNull()
    com.aksharadeeptutor.data.dao.SubjectWithChaptersDao subjectWithChaptersDao, @org.jetbrains.annotations.NotNull()
    com.aksharadeeptutor.data.dao.QuestionDao questionDao, @org.jetbrains.annotations.NotNull()
    com.aksharadeeptutor.data.dao.QuizAttemptDao quizAttemptDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.aksharadeeptutor.data.entity.SubjectWithChapters>> getSubjectsWithChapters() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.aksharadeeptutor.data.entity.Subject>> getAllSubjects() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.aksharadeeptutor.data.entity.Chapter>> getAllChapters() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.aksharadeeptutor.data.entity.Chapter>> getChaptersBySubject(long subjectId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateCompletion(long id, boolean isCompleted, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateMasteryScore(long id, float score, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object get5RandomQuestions(long chapterId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.aksharadeeptutor.data.entity.Question>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertAttempt(@org.jetbrains.annotations.NotNull()
    com.aksharadeeptutor.data.entity.QuizAttempt attempt, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Float> getAvgScoreByChapter(long chapterId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getAvgScoreByChapterOnce(long chapterId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Float> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateCompletionAndMastery(long id, boolean isCompleted, float score, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}