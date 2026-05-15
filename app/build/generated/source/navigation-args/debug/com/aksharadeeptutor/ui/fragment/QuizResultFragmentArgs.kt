package com.aksharadeeptutor.ui.fragment

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.jvm.JvmStatic

public data class QuizResultFragmentArgs(
  public val score: Int,
  public val totalQuestions: Int,
  public val timeTaken: Int,
  public val chapterId: Long,
  public val chapterTitle: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putInt("score", this.score)
    result.putInt("totalQuestions", this.totalQuestions)
    result.putInt("timeTaken", this.timeTaken)
    result.putLong("chapterId", this.chapterId)
    result.putString("chapterTitle", this.chapterTitle)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("score", this.score)
    result.set("totalQuestions", this.totalQuestions)
    result.set("timeTaken", this.timeTaken)
    result.set("chapterId", this.chapterId)
    result.set("chapterTitle", this.chapterTitle)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): QuizResultFragmentArgs {
      bundle.setClassLoader(QuizResultFragmentArgs::class.java.classLoader)
      val __score : Int
      if (bundle.containsKey("score")) {
        __score = bundle.getInt("score")
      } else {
        throw IllegalArgumentException("Required argument \"score\" is missing and does not have an android:defaultValue")
      }
      val __totalQuestions : Int
      if (bundle.containsKey("totalQuestions")) {
        __totalQuestions = bundle.getInt("totalQuestions")
      } else {
        throw IllegalArgumentException("Required argument \"totalQuestions\" is missing and does not have an android:defaultValue")
      }
      val __timeTaken : Int
      if (bundle.containsKey("timeTaken")) {
        __timeTaken = bundle.getInt("timeTaken")
      } else {
        throw IllegalArgumentException("Required argument \"timeTaken\" is missing and does not have an android:defaultValue")
      }
      val __chapterId : Long
      if (bundle.containsKey("chapterId")) {
        __chapterId = bundle.getLong("chapterId")
      } else {
        throw IllegalArgumentException("Required argument \"chapterId\" is missing and does not have an android:defaultValue")
      }
      val __chapterTitle : String?
      if (bundle.containsKey("chapterTitle")) {
        __chapterTitle = bundle.getString("chapterTitle")
        if (__chapterTitle == null) {
          throw IllegalArgumentException("Argument \"chapterTitle\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"chapterTitle\" is missing and does not have an android:defaultValue")
      }
      return QuizResultFragmentArgs(__score, __totalQuestions, __timeTaken, __chapterId,
          __chapterTitle)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): QuizResultFragmentArgs {
      val __score : Int?
      if (savedStateHandle.contains("score")) {
        __score = savedStateHandle["score"]
        if (__score == null) {
          throw IllegalArgumentException("Argument \"score\" of type integer does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"score\" is missing and does not have an android:defaultValue")
      }
      val __totalQuestions : Int?
      if (savedStateHandle.contains("totalQuestions")) {
        __totalQuestions = savedStateHandle["totalQuestions"]
        if (__totalQuestions == null) {
          throw IllegalArgumentException("Argument \"totalQuestions\" of type integer does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"totalQuestions\" is missing and does not have an android:defaultValue")
      }
      val __timeTaken : Int?
      if (savedStateHandle.contains("timeTaken")) {
        __timeTaken = savedStateHandle["timeTaken"]
        if (__timeTaken == null) {
          throw IllegalArgumentException("Argument \"timeTaken\" of type integer does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"timeTaken\" is missing and does not have an android:defaultValue")
      }
      val __chapterId : Long?
      if (savedStateHandle.contains("chapterId")) {
        __chapterId = savedStateHandle["chapterId"]
        if (__chapterId == null) {
          throw IllegalArgumentException("Argument \"chapterId\" of type long does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"chapterId\" is missing and does not have an android:defaultValue")
      }
      val __chapterTitle : String?
      if (savedStateHandle.contains("chapterTitle")) {
        __chapterTitle = savedStateHandle["chapterTitle"]
        if (__chapterTitle == null) {
          throw IllegalArgumentException("Argument \"chapterTitle\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"chapterTitle\" is missing and does not have an android:defaultValue")
      }
      return QuizResultFragmentArgs(__score, __totalQuestions, __timeTaken, __chapterId,
          __chapterTitle)
    }
  }
}
