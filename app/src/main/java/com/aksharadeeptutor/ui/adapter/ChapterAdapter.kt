// FILE: app/src/main/java/com/aksharadeeptutor/ui/adapter/ChapterAdapter.kt
// PURPOSE: RecyclerView adapter for chapter rows with completion and quiz actions.
package com.aksharadeeptutor.ui.adapter

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.aksharadeeptutor.R
import com.aksharadeeptutor.data.entity.Chapter
import com.aksharadeeptutor.databinding.ItemChapterBinding
import com.aksharadeeptutor.util.MasteryColorUtil

class ChapterAdapter(
    private val onCompletionChanged: (Chapter, Boolean) -> Unit,
    private val onTakeQuiz: (Chapter) -> Unit
) : ListAdapter<Chapter, ChapterAdapter.ChapterViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChapterViewHolder {
        val binding = ItemChapterBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ChapterViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ChapterViewHolder, position: Int) = holder.bind(getItem(position))

    inner class ChapterViewHolder(private val binding: ItemChapterBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(chapter: Chapter) {
            val context = binding.root.context
            binding.chapterTitle.text = chapter.title
            binding.chapterCheckbox.setOnCheckedChangeListener(null)
            binding.chapterCheckbox.isChecked = chapter.isCompleted
            binding.chapterCheckbox.setOnCheckedChangeListener { _, checked -> onCompletionChanged(chapter, checked) }
            binding.masteryBadge.text = context.getString(labelRes(chapter.masteryScore))
            binding.masteryBadge.backgroundTintList = ColorStateList.valueOf(MasteryColorUtil.getColor(chapter.masteryScore))
            binding.takeQuizButton.setOnClickListener { onTakeQuiz(chapter) }
        }
    }

    private fun labelRes(score: Float): Int = when {
        score < 40f -> R.string.needs_focus
        score < 70f -> R.string.improving
        else -> R.string.mastered
    }

    companion object {
        val DiffCallback = object : DiffUtil.ItemCallback<Chapter>() {
            override fun areItemsTheSame(oldItem: Chapter, newItem: Chapter): Boolean = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: Chapter, newItem: Chapter): Boolean = oldItem == newItem
        }
    }
}
