package com.aksharadeeptutor.ui.fragment

import android.os.Bundle
import androidx.navigation.NavDirections
import com.aksharadeeptutor.R
import kotlin.Int
import kotlin.Long
import kotlin.String

public class ChapterQuizFragmentDirections private constructor() {
  private data class ActionChapterQuizToQuizResult(
    public val score: Int,
    public val totalQuestions: Int,
    public val timeTaken: Int,
    public val chapterId: Long,
    public val chapterTitle: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_chapterQuiz_to_quizResult

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("score", this.score)
        result.putInt("totalQuestions", this.totalQuestions)
        result.putInt("timeTaken", this.timeTaken)
        result.putLong("chapterId", this.chapterId)
        result.putString("chapterTitle", this.chapterTitle)
        return result
      }
  }

  public companion object {
    public fun actionChapterQuizToQuizResult(
      score: Int,
      totalQuestions: Int,
      timeTaken: Int,
      chapterId: Long,
      chapterTitle: String,
    ): NavDirections = ActionChapterQuizToQuizResult(score, totalQuestions, timeTaken, chapterId,
        chapterTitle)
  }
}
