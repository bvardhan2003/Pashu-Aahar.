package com.example.pashuaahar

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.pashuaahar.databinding.FragmentTrackerBinding
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter

class CostTrackerFragment : Fragment() {

    private var _binding: FragmentTrackerBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTrackerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupChart(binding.barChart)
    }

    private fun setupChart(chart: BarChart) {
        val costs = NutritionCalculator.getCostComparison()

        val entriesHome = ArrayList<BarEntry>()
        val entriesMarket = ArrayList<BarEntry>()

        costs.forEachIndexed { index, pair ->
            entriesHome.add(BarEntry(index.toFloat(), pair.first))
            entriesMarket.add(BarEntry(index.toFloat(), pair.second))
        }

        val setHome = BarDataSet(entriesHome, "Home-made Feed")
        setHome.color = Color.parseColor("#4CAF50")

        val setMarket = BarDataSet(entriesMarket, "Branded Feed")
        setMarket.color = Color.parseColor("#F44336")

        val data = BarData(setHome, setMarket)
        
        val groupSpace = 0.08f
        val barSpace = 0.06f
        val barWidth = 0.40f

        data.barWidth = barWidth
        
        chart.data = data
        chart.groupBars(0f, groupSpace, barSpace)
        
        val xAxis = chart.xAxis
        xAxis.position = XAxis.XAxisPosition.BOTTOM
        xAxis.setCenterAxisLabels(true)
        xAxis.granularity = 1f
        xAxis.valueFormatter = IndexAxisValueFormatter(listOf("Jan", "Feb", "Mar", "Apr", "May"))
        xAxis.axisMinimum = 0f
        xAxis.axisMaximum = costs.size.toFloat()

        chart.description.isEnabled = false
        chart.axisRight.isEnabled = false
        chart.invalidate()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
