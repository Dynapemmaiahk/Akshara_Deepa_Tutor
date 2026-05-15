// FILE: app/src/main/java/com/aksharadeeptutor/ui/fragment/QuizResultFragment.kt
// PURPOSE: Quiz result summary and answer review screen.
package com.aksharadeeptutor.ui.fragment

import android.content.res.ColorStateList
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.aksharadeeptutor.R
import com.aksharadeeptutor.databinding.FragmentQuizResultBinding
import com.aksharadeeptutor.ui.adapter.ReviewAnswerAdapter
import com.aksharadeeptutor.util.MasteryColorUtil
import com.aksharadeeptutor.util.RepositoryProvider
import com.aksharadeeptutor.viewmodel.QuizViewModel
import kotlinx.coroutines.launch

class QuizResultFragment : Fragment() {
    private var _binding: FragmentQuizResultBinding? = null
    private val binding get() = _binding!!
    private val args: QuizResultFragmentArgs by navArgs()
    private val viewModel: QuizViewModel by activityViewModels {
        QuizViewModel.Factory(RepositoryProvider.syllabusRepository(requireContext()))
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentQuizResultBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val adapter = ReviewAnswerAdapter()
        binding.reviewRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.reviewRecyclerView.adapter = adapter
        binding.scoreText.text = getString(R.string.score_format, args.score, args.totalQuestions)
        binding.scoreProgress.setProgressCompat(((args.score * 100f) / args.totalQuestions.coerceAtLeast(1)).toInt(), true)
        binding.timeTakenText.text = getString(R.string.time_taken, args.timeTaken)
        binding.retakeButton.setOnClickListener {
            findNavController().navigate(QuizResultFragmentDirections.actionQuizResultToChapterQuiz(args.chapterId, args.chapterTitle))
        }
        binding.backButton.setOnClickListener { findNavController().navigate(R.id.action_quizResult_to_syllabus) }
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch { viewModel.reviewAnswers.collect { adapter.submitList(it) } }
                launch {
                    viewModel.masteryScore.collect { score ->
                        binding.masteryBadge.text = getString(R.string.mastery_percent, score)
                        binding.masteryBadge.backgroundTintList = ColorStateList.valueOf(MasteryColorUtil.getColor(score))
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
