// FILE: app/src/main/java/com/aksharadeeptutor/ui/fragment/SyllabusFragment.kt
// PURPOSE: Syllabus tracker screen with expandable subjects and chapter actions.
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
import androidx.recyclerview.widget.LinearLayoutManager
import com.aksharadeeptutor.databinding.FragmentSyllabusBinding
import com.aksharadeeptutor.ui.adapter.SubjectAdapter
import com.aksharadeeptutor.util.RepositoryProvider
import com.aksharadeeptutor.viewmodel.SyllabusViewModel
import kotlinx.coroutines.launch

class SyllabusFragment : Fragment() {
    private var _binding: FragmentSyllabusBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SyllabusViewModel by viewModels {
        SyllabusViewModel.Factory(RepositoryProvider.syllabusRepository(requireContext()))
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSyllabusBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val adapter = SubjectAdapter(
            onCompletionChanged = { chapter, checked -> viewModel.toggleChapterCompletion(chapter.id, checked) },
            onTakeQuiz = { chapter ->
                findNavController().navigate(SyllabusFragmentDirections.actionSyllabusToChapterQuiz(chapter.id, chapter.title))
            }
        )
        binding.subjectRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.subjectRecyclerView.adapter = adapter
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.subjectsWithChapters.collect { adapter.submitList(it) }
            }
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
