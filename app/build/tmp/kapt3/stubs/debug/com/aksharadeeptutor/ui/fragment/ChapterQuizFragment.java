package com.aksharadeeptutor.ui.fragment;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0012\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0017H\u0002J$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020\u0017H\u0016J\u001a\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010\'\u001a\u00020\u0017H\u0002J\u0018\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u0010-\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u000fH\u0002J\u0010\u0010/\u001a\u00020\u00172\u0006\u00100\u001a\u00020,H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013\u00a8\u00061"}, d2 = {"Lcom/aksharadeeptutor/ui/fragment/ChapterQuizFragment;", "Landroidx/fragment/app/Fragment;", "()V", "_binding", "Lcom/aksharadeeptutor/databinding/FragmentChapterQuizBinding;", "args", "Lcom/aksharadeeptutor/ui/fragment/ChapterQuizFragmentArgs;", "getArgs", "()Lcom/aksharadeeptutor/ui/fragment/ChapterQuizFragmentArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "binding", "getBinding", "()Lcom/aksharadeeptutor/databinding/FragmentChapterQuizBinding;", "hasNavigated", "", "viewModel", "Lcom/aksharadeeptutor/viewmodel/QuizViewModel;", "getViewModel", "()Lcom/aksharadeeptutor/viewmodel/QuizViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindClicks", "", "bindQuestion", "question", "Lcom/aksharadeeptutor/data/entity/Question;", "collectState", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onViewCreated", "view", "resetButtons", "tint", "button", "Lcom/google/android/material/button/MaterialButton;", "colorRes", "", "updateAnswerState", "answered", "updateTimer", "seconds", "app_debug"})
public final class ChapterQuizFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.Nullable()
    private com.aksharadeeptutor.databinding.FragmentChapterQuizBinding _binding;
    @org.jetbrains.annotations.NotNull()
    private final androidx.navigation.NavArgsLazy args$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    private boolean hasNavigated = false;
    
    public ChapterQuizFragment() {
        super();
    }
    
    private final com.aksharadeeptutor.databinding.FragmentChapterQuizBinding getBinding() {
        return null;
    }
    
    private final com.aksharadeeptutor.ui.fragment.ChapterQuizFragmentArgs getArgs() {
        return null;
    }
    
    private final com.aksharadeeptutor.viewmodel.QuizViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater inflater, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup container, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
        return null;
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View view, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void bindClicks() {
    }
    
    private final void collectState() {
    }
    
    private final void updateTimer(int seconds) {
    }
    
    private final void bindQuestion(com.aksharadeeptutor.data.entity.Question question) {
    }
    
    private final void updateAnswerState(boolean answered) {
    }
    
    private final void resetButtons() {
    }
    
    private final void tint(com.google.android.material.button.MaterialButton button, int colorRes) {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
}