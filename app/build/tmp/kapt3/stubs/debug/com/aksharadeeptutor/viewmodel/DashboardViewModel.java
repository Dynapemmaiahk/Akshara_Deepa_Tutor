package com.aksharadeeptutor.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\f\u001a\u00020\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/aksharadeeptutor/viewmodel/DashboardViewModel;", "Landroidx/lifecycle/ViewModel;", "syllabusRepository", "Lcom/aksharadeeptutor/repository/SyllabusRepository;", "userRepository", "Lcom/aksharadeeptutor/repository/UserRepository;", "(Lcom/aksharadeeptutor/repository/SyllabusRepository;Lcom/aksharadeeptutor/repository/UserRepository;)V", "dashboardState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/aksharadeeptutor/viewmodel/DashboardState;", "getDashboardState", "()Lkotlinx/coroutines/flow/StateFlow;", "updateStreak", "", "Factory", "app_debug"})
public final class DashboardViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.aksharadeeptutor.repository.UserRepository userRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.aksharadeeptutor.viewmodel.DashboardState> dashboardState = null;
    
    public DashboardViewModel(@org.jetbrains.annotations.NotNull()
    com.aksharadeeptutor.repository.SyllabusRepository syllabusRepository, @org.jetbrains.annotations.NotNull()
    com.aksharadeeptutor.repository.UserRepository userRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.aksharadeeptutor.viewmodel.DashboardState> getDashboardState() {
        return null;
    }
    
    public final int updateStreak() {
        return 0;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J%\u0010\u0007\u001a\u0002H\b\"\b\b\u0000\u0010\b*\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\b0\u000bH\u0016\u00a2\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lcom/aksharadeeptutor/viewmodel/DashboardViewModel$Factory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "syllabusRepository", "Lcom/aksharadeeptutor/repository/SyllabusRepository;", "userRepository", "Lcom/aksharadeeptutor/repository/UserRepository;", "(Lcom/aksharadeeptutor/repository/SyllabusRepository;Lcom/aksharadeeptutor/repository/UserRepository;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "app_debug"})
    public static final class Factory implements androidx.lifecycle.ViewModelProvider.Factory {
        @org.jetbrains.annotations.NotNull()
        private final com.aksharadeeptutor.repository.SyllabusRepository syllabusRepository = null;
        @org.jetbrains.annotations.NotNull()
        private final com.aksharadeeptutor.repository.UserRepository userRepository = null;
        
        public Factory(@org.jetbrains.annotations.NotNull()
        com.aksharadeeptutor.repository.SyllabusRepository syllabusRepository, @org.jetbrains.annotations.NotNull()
        com.aksharadeeptutor.repository.UserRepository userRepository) {
            super();
        }
        
        @java.lang.Override()
        @kotlin.Suppress(names = {"UNCHECKED_CAST"})
        @org.jetbrains.annotations.NotNull()
        public <T extends androidx.lifecycle.ViewModel>T create(@org.jetbrains.annotations.NotNull()
        java.lang.Class<T> modelClass) {
            return null;
        }
    }
}