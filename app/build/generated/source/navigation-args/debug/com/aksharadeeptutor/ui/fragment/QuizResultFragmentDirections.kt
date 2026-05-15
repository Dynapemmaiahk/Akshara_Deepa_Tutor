package com.aksharadeeptutor.ui.fragment

import android.os.Bundle
import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.aksharadeeptutor.R
import kotlin.Int
import kotlin.Long
import kotlin.String

public class QuizResultFragmentDirections private constructor() {
  private data class ActionQuizResultToChapterQuiz(
    public val chapterId: Long,
    public val chapterTitle: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_quizResult_to_chapterQuiz

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("chapterId", this.chapterId)
        result.putString("chapterTitle", this.chapterTitle)
        return result
      }
  }

  public companion object {
    public fun actionQuizResultToSyllabus(): NavDirections =
        ActionOnlyNavDirections(R.id.action_quizResult_to_syllabus)

    public fun actionQuizResultToChapterQuiz(chapterId: Long, chapterTitle: String): NavDirections =
        ActionQuizResultToChapterQuiz(chapterId, chapterTitle)
  }
}
