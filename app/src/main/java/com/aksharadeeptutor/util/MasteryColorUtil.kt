// FILE: app/src/main/java/com/aksharadeeptutor/util/MasteryColorUtil.kt
// PURPOSE: Mastery label and color helpers.
package com.aksharadeeptutor.util

import android.graphics.Color

object MasteryColorUtil {
    fun getColor(score: Float): Int = when {
        score < 40f -> Color.parseColor("#E24B4A")
        score < 70f -> Color.parseColor("#EF9F27")
        else -> Color.parseColor("#639922")
    }

    fun getLabel(score: Float): String = when {
        score < 40f -> "Needs focus"
        score < 70f -> "Improving"
        else -> "Mastered"
    }
}
