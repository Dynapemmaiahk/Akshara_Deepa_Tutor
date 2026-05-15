// FILE: app/src/main/java/com/aksharadeeptutor/ui/fragment/StrengthMapFragment.kt
// PURPOSE: Strength map radar chart and mastery cards.
package com.aksharadeeptutor.ui.fragment

import android.graphics.Color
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
import com.aksharadeeptutor.databinding.FragmentStrengthMapBinding
import com.aksharadeeptutor.R
import com.aksharadeeptutor.ui.adapter.SubjectMasteryAdapter
import com.aksharadeeptutor.util.RepositoryProvider
import com.aksharadeeptutor.viewmodel.StrengthMapViewModel
import com.aksharadeeptutor.viewmodel.SubjectMastery
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.RadarData
import com.github.mikephil.charting.data.RadarDataSet
import com.github.mikephil.charting.data.RadarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import kotlinx.coroutines.launch
import androidx.core.content.ContextCompat

class StrengthMapFragment : Fragment() {
    private var _binding: FragmentStrengthMapBinding? = null
    private val binding get() = _binding!!
    private val viewModel: StrengthMapViewModel by viewModels {
        StrengthMapViewModel.Factory(RepositoryProvider.syllabusRepository(requireContext()))
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentStrengthMapBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val adapter = SubjectMasteryAdapter { item ->
            findNavController().navigate(StrengthMapFragmentDirections.actionStrengthMapToChapterQuiz(item.weakestChapter.id, item.weakestChapter.title))
        }
        binding.masteryRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.masteryRecyclerView.adapter = adapter
        setupChart()
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.subjectMasteryList.collect {
                    adapter.submitList(it)
                    updateChart(it)
                }
            }
        }
    }

    private fun setupChart() {
        binding.radarChart.description.isEnabled = false
        binding.radarChart.webLineWidth = 1f
        binding.radarChart.webColor = Color.LTGRAY
        binding.radarChart.yAxis.axisMinimum = 0f
        binding.radarChart.yAxis.axisMaximum = 100f
        binding.radarChart.yAxis.setDrawLabels(false)
        binding.radarChart.xAxis.position = XAxis.XAxisPosition.BOTTOM
        binding.radarChart.legend.isEnabled = false
    }

    private fun updateChart(items: List<SubjectMastery>) {
        val entries = items.map { RadarEntry(it.avgMastery) }
        val dataSet = RadarDataSet(entries, "").apply {
            color = ContextCompat.getColor(requireContext(), R.color.primary)
            fillColor = ContextCompat.getColor(requireContext(), R.color.primary)
            fillAlpha = 80
            setDrawFilled(true)
            lineWidth = 2f
        }
        binding.radarChart.xAxis.valueFormatter = IndexAxisValueFormatter(items.map { it.subjectName })
        binding.radarChart.data = RadarData(dataSet)
        binding.radarChart.animateXY(1_000, 1_000)
        binding.radarChart.invalidate()
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
