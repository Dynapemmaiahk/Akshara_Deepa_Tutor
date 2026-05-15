// FILE: app/src/main/java/com/aksharadeeptutor/ui/adapter/ReviewAnswerAdapter.kt
// PURPOSE: RecyclerView adapter for quiz answer review rows.
package com.aksharadeeptutor.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.aksharadeeptutor.R
import com.aksharadeeptutor.databinding.ItemReviewBinding
import com.aksharadeeptutor.viewmodel.ReviewAnswer

class ReviewAnswerAdapter : ListAdapter<ReviewAnswer, ReviewAnswerAdapter.ReviewViewHolder>(DiffCallback) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewViewHolder {
        return ReviewViewHolder(ItemReviewBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: ReviewViewHolder, position: Int) = holder.bind(getItem(position), position)

    inner class ReviewViewHolder(private val binding: ItemReviewBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: ReviewAnswer, position: Int) {
            val context = binding.root.context
            val wrongColor = ContextCompat.getColor(context, R.color.mastery_red)
            binding.questionText.text = context.getString(R.string.question_number, position + 1) + " " + item.question.questionText
            binding.studentAnswerText.text = context.getString(R.string.student_answer, item.studentAnswer.ifBlank { context.getString(R.string.no_answer) })
            binding.studentAnswerText.setTextColor(if (item.studentAnswer == item.correctAnswer) ContextCompat.getColor(context, R.color.mastery_green) else wrongColor)
            binding.correctAnswerText.text = context.getString(R.string.correct_answer, item.correctAnswer)
            binding.explanationText.text = item.question.explanation
            binding.root.setOnClickListener {
                binding.explanationText.visibility = if (binding.explanationText.visibility == View.VISIBLE) View.GONE else View.VISIBLE
            }
        }
    }

    companion object {
        val DiffCallback = object : DiffUtil.ItemCallback<ReviewAnswer>() {
            override fun areItemsTheSame(oldItem: ReviewAnswer, newItem: ReviewAnswer): Boolean = oldItem.question.id == newItem.question.id
            override fun areContentsTheSame(oldItem: ReviewAnswer, newItem: ReviewAnswer): Boolean = oldItem == newItem
        }
    }
}
