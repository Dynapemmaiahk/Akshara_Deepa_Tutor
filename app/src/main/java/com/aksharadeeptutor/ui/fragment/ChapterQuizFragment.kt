// FILE: app/src/main/java/com/aksharadeeptutor/ui/fragment/ChapterQuizFragment.kt
// PURPOSE: Timed quiz screen with instant answer feedback and result navigation.
package com.aksharadeeptutor.ui.fragment

import android.content.res.ColorStateList
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.aksharadeeptutor.R
import com.aksharadeeptutor.data.entity.Question
import com.aksharadeeptutor.databinding.FragmentChapterQuizBinding
import com.aksharadeeptutor.util.RepositoryProvider
import com.aksharadeeptutor.viewmodel.QuizViewModel
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.launch

class ChapterQuizFragment : Fragment() {
    private var _binding: FragmentChapterQuizBinding? = null
    private val binding get() = _binding!!
    private val args: ChapterQuizFragmentArgs by navArgs()
    private val viewModel: QuizViewModel by activityViewModels {
        QuizViewModel.Factory(RepositoryProvider.syllabusRepository(requireContext()))
    }
    private var hasNavigated = false

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentChapterQuizBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.collapsingToolbar.title = args.chapterTitle
        bindClicks()
        viewModel.loadQuestions(args.chapterId)
        collectState()
    }

    private fun bindClicks() {
        binding.optionA.setOnClickListener { viewModel.submitAnswer("A") }
        binding.optionB.setOnClickListener { viewModel.submitAnswer("B") }
        binding.optionC.setOnClickListener { viewModel.submitAnswer("C") }
        binding.optionD.setOnClickListener { viewModel.submitAnswer("D") }
        binding.nextButton.setOnClickListener { viewModel.nextQuestion() }
    }

    private fun collectState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch { viewModel.timeLeftSeconds.collect { updateTimer(it) } }
                launch { viewModel.questions.collect { bindQuestion(it.getOrNull(viewModel.currentIndex.value)) } }
                launch { viewModel.currentIndex.collect { bindQuestion(viewModel.questions.value.getOrNull(it)) } }
                launch { viewModel.isAnswered.collect { updateAnswerState(it) } }
                launch {
                    viewModel.quizFinished.collect { finished ->
                        if (finished && !hasNavigated) {
                            hasNavigated = true
                            viewModel.saveResult(args.chapterId)
                            findNavController().navigate(
                                ChapterQuizFragmentDirections.actionChapterQuizToQuizResult(
                                    viewModel.score.value,
                                    viewModel.questions.value.size,
                                    viewModel.timeTaken.value,
                                    args.chapterId,
                                    args.chapterTitle
                                )
                            )
                        }
                    }
                }
            }
        }
    }

    private fun updateTimer(seconds: Int) {
        binding.timerText.text = seconds.toString()
        binding.timerProgress.setProgressCompat(seconds, true)
        binding.circularTimer.setProgressCompat(seconds, true)
    }

    private fun bindQuestion(question: Question?) {
        if (question == null) return
        binding.questionText.text = question.questionText
        binding.optionA.text = getString(R.string.option_format, "A", question.optionA)
        binding.optionB.text = getString(R.string.option_format, "B", question.optionB)
        binding.optionC.text = getString(R.string.option_format, "C", question.optionC)
        binding.optionD.text = getString(R.string.option_format, "D", question.optionD)
        resetButtons()
        binding.explanationText.visibility = View.GONE
        binding.nextButton.visibility = View.GONE
    }

    private fun updateAnswerState(answered: Boolean) {
        val question = viewModel.questions.value.getOrNull(viewModel.currentIndex.value) ?: return
        if (!answered) return
        val selected = viewModel.selectedAnswer.value
        val buttons = mapOf("A" to binding.optionA, "B" to binding.optionB, "C" to binding.optionC, "D" to binding.optionD)
        buttons.forEach { (option, button) ->
            when {
                option == question.correctOption -> tint(button, R.color.mastery_green)
                option == selected && selected != question.correctOption -> tint(button, R.color.mastery_red)
            }
        }
        binding.explanationText.text = question.explanation
        binding.explanationText.visibility = View.VISIBLE
        binding.nextButton.visibility = View.VISIBLE
    }

    private fun resetButtons() {
        listOf(binding.optionA, binding.optionB, binding.optionC, binding.optionD).forEach { button ->
            button.backgroundTintList = null
            button.setTextColor(ContextCompat.getColor(requireContext(), R.color.primary))
        }
    }

    private fun tint(button: MaterialButton, colorRes: Int) {
        val color = ContextCompat.getColor(requireContext(), colorRes)
        button.backgroundTintList = ColorStateList.valueOf(color)
        button.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
