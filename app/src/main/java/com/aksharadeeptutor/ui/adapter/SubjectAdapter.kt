// FILE: app/src/main/java/com/aksharadeeptutor/ui/adapter/SubjectAdapter.kt
// PURPOSE: Expandable subject adapter with nested chapter RecyclerViews.
package com.aksharadeeptutor.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.aksharadeeptutor.R
import com.aksharadeeptutor.data.entity.Chapter
import com.aksharadeeptutor.data.entity.SubjectWithChapters
import com.aksharadeeptutor.databinding.ItemSubjectBinding

class SubjectAdapter(
    private val onCompletionChanged: (Chapter, Boolean) -> Unit,
    private val onTakeQuiz: (Chapter) -> Unit
) : ListAdapter<SubjectWithChapters, SubjectAdapter.SubjectViewHolder>(DiffCallback) {
    private val expandedIds = mutableSetOf<Long>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SubjectViewHolder {
        val binding = ItemSubjectBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SubjectViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SubjectViewHolder, position: Int) = holder.bind(getItem(position))

    inner class SubjectViewHolder(private val binding: ItemSubjectBinding) : RecyclerView.ViewHolder(binding.root) {
        private val chapterAdapter = ChapterAdapter(onCompletionChanged, onTakeQuiz)

        init {
            binding.chapterRecyclerView.layoutManager = LinearLayoutManager(binding.root.context)
            binding.chapterRecyclerView.adapter = chapterAdapter
        }

        fun bind(item: SubjectWithChapters) {
            val context = binding.root.context
            val chapters = item.chapters
            val completed = chapters.count { it.isCompleted }
            val progress = if (chapters.isEmpty()) 0 else ((completed * 100f) / chapters.size).toInt()
            binding.subjectName.text = item.subject.name
            binding.chapterCount.text = context.getString(R.string.chapter_count, completed, chapters.size)
            binding.subjectProgress.setProgressCompat(progress, true)
            chapterAdapter.submitList(chapters)
            val isExpanded = expandedIds.contains(item.subject.id)
            binding.chapterRecyclerView.visibility = if (isExpanded) View.VISIBLE else View.GONE
            binding.expandIcon.rotation = if (isExpanded) 180f else 0f
            binding.headerRow.setOnClickListener {
                if (expandedIds.contains(item.subject.id)) expandedIds.remove(item.subject.id) else expandedIds.add(item.subject.id)
                notifyItemChanged(adapterPosition)
            }
        }
    }

    companion object {
        val DiffCallback = object : DiffUtil.ItemCallback<SubjectWithChapters>() {
            override fun areItemsTheSame(oldItem: SubjectWithChapters, newItem: SubjectWithChapters): Boolean = oldItem.subject.id == newItem.subject.id
            override fun areContentsTheSame(oldItem: SubjectWithChapters, newItem: SubjectWithChapters): Boolean = oldItem == newItem
        }
    }
}
