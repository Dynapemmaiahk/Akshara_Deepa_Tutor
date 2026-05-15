// FILE: app/src/main/java/com/aksharadeeptutor/ui/adapter/SubjectMasteryAdapter.kt
// PURPOSE: RecyclerView adapter for strength map subject mastery cards.
package com.aksharadeeptutor.ui.adapter

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.aksharadeeptutor.R
import com.aksharadeeptutor.databinding.ItemSubjectMasteryBinding
import com.aksharadeeptutor.util.MasteryColorUtil
import com.aksharadeeptutor.viewmodel.SubjectMastery

class SubjectMasteryAdapter(
    private val onPractice: (SubjectMastery) -> Unit
) : ListAdapter<SubjectMastery, SubjectMasteryAdapter.MasteryViewHolder>(DiffCallback) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MasteryViewHolder {
        return MasteryViewHolder(ItemSubjectMasteryBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: MasteryViewHolder, position: Int) = holder.bind(getItem(position))

    inner class MasteryViewHolder(private val binding: ItemSubjectMasteryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: SubjectMastery) {
            val context = binding.root.context
            binding.subjectName.text = item.subjectName
            binding.avgMastery.text = context.getString(R.string.mastery_percent, item.avgMastery)
            binding.strongestText.text = context.getString(R.string.strongest_format, item.strongestChapter.title)
            binding.weakestText.text = context.getString(R.string.weakest_format, item.weakestChapter.title)
            binding.strongestText.backgroundTintList = ColorStateList.valueOf(MasteryColorUtil.getColor(item.strongestChapter.masteryScore))
            binding.weakestText.backgroundTintList = ColorStateList.valueOf(MasteryColorUtil.getColor(item.weakestChapter.masteryScore))
            binding.practiceButton.setOnClickListener { onPractice(item) }
        }
    }

    companion object {
        val DiffCallback = object : DiffUtil.ItemCallback<SubjectMastery>() {
            override fun areItemsTheSame(oldItem: SubjectMastery, newItem: SubjectMastery): Boolean = oldItem.subjectId == newItem.subjectId
            override fun areContentsTheSame(oldItem: SubjectMastery, newItem: SubjectMastery): Boolean = oldItem == newItem
        }
    }
}
