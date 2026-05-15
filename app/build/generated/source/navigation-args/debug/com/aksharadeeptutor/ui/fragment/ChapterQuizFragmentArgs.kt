package com.aksharadeeptutor.ui.fragment

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Long
import kotlin.String
import kotlin.jvm.JvmStatic

public data class ChapterQuizFragmentArgs(
  public val chapterId: Long,
  public val chapterTitle: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putLong("chapterId", this.chapterId)
    result.putString("chapterTitle", this.chapterTitle)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("chapterId", this.chapterId)
    result.set("chapterTitle", this.chapterTitle)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): ChapterQuizFragmentArgs {
      bundle.setClassLoader(ChapterQuizFragmentArgs::class.java.classLoader)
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
      return ChapterQuizFragmentArgs(__chapterId, __chapterTitle)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): ChapterQuizFragmentArgs {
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
      return ChapterQuizFragmentArgs(__chapterId, __chapterTitle)
    }
  }
}
