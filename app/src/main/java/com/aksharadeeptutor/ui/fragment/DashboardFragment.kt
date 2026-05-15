// FILE: app/src/main/java/com/aksharadeeptutor/ui/fragment/DashboardFragment.kt
// PURPOSE: Dashboard screen binding greeting, progress, streak, and shortcuts.
package com.aksharadeeptutor.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.aksharadeeptutor.R
import com.aksharadeeptutor.databinding.FragmentDashboardBinding
import com.aksharadeeptutor.util.RepositoryProvider
import com.aksharadeeptutor.viewmodel.DashboardViewModel
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class DashboardFragment : Fragment() {
    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DashboardViewModel by viewModels {
        DashboardViewModel.Factory(
            RepositoryProvider.syllabusRepository(requireContext()),
            RepositoryProvider.userRepository(requireContext())
        )
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.subjectsShortcut.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_syllabus) }
        binding.quizShortcut.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_syllabus) }
        binding.strengthShortcut.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_strengthMap) }
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.dashboardState.collect { state ->
                    binding.greetingText.text = getString(R.string.good_morning, state.user?.name.orEmpty())
                    binding.dateText.text = LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy"))
                    binding.overallProgress.setProgressCompat((state.overallProgress * 100).toInt(), true)
                    binding.completedText.text = getString(R.string.chapters_completed, state.completedChapters, state.totalChapters)
                    binding.streakChip.text = getString(R.string.streak_label, state.streak)
                    val gap = state.gapAlertSubject
                    binding.gapAlertCard.visibility = if (gap == null) View.GONE else View.VISIBLE
                    binding.gapAlertText.text = gap?.let { getString(R.string.gap_alert, it.subject.name) }
                    binding.practiceNowButton.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_syllabus) }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.updateStreak()
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
