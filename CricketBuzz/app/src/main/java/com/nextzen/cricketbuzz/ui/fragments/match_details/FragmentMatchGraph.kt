/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/19/24, 2:32 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/19/24, 2:32 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.fragments.match_details

import android.graphics.drawable.GradientDrawable
import android.util.TypedValue
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat
import androidx.core.graphics.ColorUtils
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.models.matchDetails.graph.GraphModel
import com.nextzen.cricketbuzz.data.models.matchDetails.graph.InningsPhase
import com.nextzen.cricketbuzz.databinding.FragmentMatchGraphBinding
import com.github.mikephil.charting.animation.Easing
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.components.YAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.utils.ColorTemplate

class FragmentMatchGraph: BaseFragment<FragmentMatchGraphBinding>() {


    val MATERIAL_COLORS: IntArray = intArrayOf(ColorTemplate.rgb("#FF5722"), ColorTemplate.rgb("#2D5BFE"), ColorTemplate.rgb("#FF5722"), ColorTemplate.rgb("#2D5BFE"))
    val MATERIAL_COLORS_RR: IntArray = intArrayOf(ColorTemplate.rgb("#8538EA"), ColorTemplate.rgb("#EF4E97"), ColorTemplate.rgb("#8538EA"), ColorTemplate.rgb("#EF4E97"))

    private val typedValue: TypedValue = TypedValue()

    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): FragmentMatchGraphBinding {
      return FragmentMatchGraphBinding.inflate(inflater!!, container, false)
    }

    override fun initView(view: View?) {

        wormChart()
        runRateChart()

    }

    fun setGraph(graph: GraphModel?){

        if (graph != null){

            if (graph.wormChart != null && graph.wormChart.inningsPhase.isNotEmpty()){
                val inningsPhases: List<InningsPhase> = graph.wormChart.inningsPhase
                val runsDataSets: ArrayList<LineDataSet> = ArrayList()
                for (inningsCount in inningsPhases.indices) {
                    val runsEntries: MutableList<Entry> = java.util.ArrayList()

                    for (dataCount in 0 until inningsPhases[inningsCount].data!!.size) {
                        runsEntries.add(
                            Entry(
                                inningsPhases[inningsCount].data[dataCount]!!.overNumber!!.toFloat(),
                                inningsPhases[inningsCount].data[dataCount].score.toInt().toFloat()
                            )
                        )
                    }
                    val runsDataSet = LineDataSet(runsEntries, "Runs - Inning " + (inningsCount + 1))
                    runsDataSet.color = MATERIAL_COLORS[inningsCount]
                    runsDataSet.setCircleColor(MATERIAL_COLORS[inningsCount])
                    runsDataSet.setDrawValues(false)
                    runsDataSet.setDrawCircles(false)
                    runsDataSet.lineWidth = 1.6f
                    runsDataSet.setDrawCircleHole(false)
                    runsDataSet.setDrawFilled(false)
                    runsDataSet.setDrawIcons(true)
                    runsDataSet.setDrawHorizontalHighlightIndicator(false)
                    binding.wormGraph.wormChart.animateX(800, Easing.EaseInCubic)

                    for (s in runsDataSet.values.indices) {
                        if (inningsPhases[inningsCount].data[s].wickets !== 0) {
                            val drawable = ContextCompat.getDrawable(requireContext(), R.drawable.dots_worm_graph)
                            val gradientDrawable = checkNotNull(drawable as GradientDrawable?)
                            gradientDrawable.setColor(MATERIAL_COLORS[inningsCount])
                            gradientDrawable.setStroke(1, typedValue.data)
                            runsDataSet.getEntryForIndex(s).icon = drawable
                        }
                    }
                    runsDataSets.add(runsDataSet)
                }

                val allDataSets: List<LineDataSet> = java.util.ArrayList(runsDataSets)
                val lineData = LineData(*allDataSets.toTypedArray<LineDataSet>())
                binding.wormGraph.wormChart.setData(lineData)
                binding.wormGraph.wormChart.invalidate()

                if (inningsPhases[0] != null) {
                    binding.wormGraph.team1GraphName.visibility = View.VISIBLE
                    binding.wormGraph.team1GraphName.text = inningsPhases[0].teamShortName
                } else {
                    binding.wormGraph.team1GraphName.visibility = View.GONE
                }

                if (inningsPhases[1] != null) {
                    binding.wormGraph.team2GraphName.visibility = View.VISIBLE
                    binding.wormGraph.team2GraphName.text = inningsPhases[1].teamShortName
                } else {
                    binding.wormGraph.team2GraphName.visibility = View.GONE
                }

            } else {
                binding.wormGraph.wormChartParent.visibility = View.GONE
                binding.wormHeading.wormHeadingParent.visibility = View.GONE
            }


            if (graph.runRate != null && !graph.runRate.inningsPhase.isNullOrEmpty()) {
                val inningsPhaseRR: List<InningsPhase?> = graph.runRate.inningsPhase


                if (inningsPhaseRR.isNotEmpty()) {
                    binding.layoutRunRateChart.visibility = View.VISIBLE

                    val runsDataSetsRR: MutableList<LineDataSet> = java.util.ArrayList()


                    for (inningsCountRR in inningsPhaseRR.indices) {
                        val runsEntriesRR: MutableList<Entry> = java.util.ArrayList()

                        for (dataCountRR in 0 until inningsPhaseRR[inningsCountRR]!!.data.size) {
                            runsEntriesRR.add(Entry(inningsPhaseRR[inningsCountRR]!!.data[dataCountRR].o.toFloat(), inningsPhaseRR[inningsCountRR]!!.data[dataCountRR].r.toFloat()))
                        }


                        val runsDataSetRR = LineDataSet(runsEntriesRR, "Runs - Inning " + (inningsCountRR + 1))
                        runsDataSetRR.color = MATERIAL_COLORS_RR[inningsCountRR]
                        runsDataSetRR.setCircleColor(MATERIAL_COLORS_RR[inningsCountRR])
                        runsDataSetRR.setDrawValues(false)
                        runsDataSetRR.setDrawCircles(false)
                        runsDataSetRR.lineWidth = 1.6f
                        runsDataSetRR.setDrawCircleHole(false)
                        runsDataSetRR.setDrawFilled(false)
                        runsDataSetRR.setDrawIcons(true)
                        runsDataSetRR.setDrawHorizontalHighlightIndicator(false)
                        binding.rrGraph.rrChart.animateX(800, Easing.EaseInCubic)
                        runsDataSetsRR.add(runsDataSetRR)
                    }

                    val allDataSetsRR: List<LineDataSet> = java.util.ArrayList(runsDataSetsRR)
                    val lineDataRR = LineData(*allDataSetsRR.toTypedArray<LineDataSet>())


                    binding.rrGraph.rrChart.setData(lineDataRR)
                    binding.rrGraph.rrChart.invalidate()

                    if (inningsPhaseRR[0] != null) {
                        binding.rrGraph.team1GraphName.visibility = View.VISIBLE
                        binding.rrGraph.team1GraphName.text = inningsPhaseRR[0]!!.teamShortName
                    } else {
                        binding.rrGraph.team1GraphName.visibility = View.GONE
                    }

                    if (inningsPhaseRR[1] != null) {
                        binding.rrGraph.team2GraphName.visibility = View.VISIBLE
                        binding.rrGraph.team2GraphName.text = inningsPhaseRR[1]!!.teamShortName
                    } else {
                        binding.rrGraph.team2GraphName.visibility = View.GONE
                    }
                }
            } else {
                binding.rrGraph.rrChartParent.visibility = View.GONE
                binding.rrHeading.rrHeadingParent.visibility = View.GONE
            }



        }


    }

    private fun wormChart() {
        binding.wormGraph.wormChart.setPinchZoom(true)
        binding.wormGraph.wormChart.isDoubleTapToZoomEnabled = false
        binding.wormGraph.wormChart.setScaleEnabled(true)
        binding.wormGraph.wormChart.description.isEnabled = false
        binding.wormGraph.wormChart.invalidate()
        binding.wormGraph.wormChart.setMaxVisibleValueCount(10000)
        binding.wormGraph.wormChart.isDoubleTapToZoomEnabled = false
        binding.wormGraph.wormChart.xAxis.setGranularity(0.1f)
        binding.wormGraph.wormChart.xAxis.typeface =
            ResourcesCompat.getFont(requireContext(), R.font.abc_diatype_regular)
        requireContext().theme.resolveAttribute(R.color.low_contrast_fg, this.typedValue, true)
        binding.wormGraph.wormChart.xAxis.axisLineColor = requireContext().resources.getColor(R.color.primary_text)
        binding.wormGraph.wormChart.xAxis.setDrawGridLines(false)
        binding.wormGraph.wormChart.axisRight.setDrawGridLines(false)
        binding.wormGraph.wormChart.xAxis.position = XAxis.XAxisPosition.BOTTOM
        binding.wormGraph.wormChart.axisRight.isEnabled = false
        binding.wormGraph.wormChart.xAxis.setAxisMinimum(0.0f)
        binding.wormGraph.wormChart.xAxis.setTextSize(10.0f)
        binding.wormGraph.wormChart.xAxis.axisLineWidth = 1.0f
        requireContext().theme.resolveAttribute(R.color.primary_text, this.typedValue, true)
        binding.wormGraph.wormChart.xAxis.textColor = requireContext().resources.getColor(R.color.primary_text)
        val lineChart: LineChart = binding.wormGraph.wormChart
        lineChart.animateX(1300, Easing.EaseInCubic)
        binding.wormGraph.wormChart.viewPortHandler.setMaximumScaleY(10.0f)
        val axisLeft: YAxis = binding.wormGraph.wormChart.axisLeft
        axisLeft.granularity = 10.0f
        axisLeft.axisMinimum = 0.0f
        requireContext().theme.resolveAttribute(R.color.primary_text, this.typedValue, true)
        axisLeft.textColor = requireContext().resources.getColor(R.color.primary_text)
        axisLeft.textSize = 10.0f
        axisLeft.axisLineWidth = 1.0f
        requireContext().theme.resolveAttribute(R.color.low_contrast_fg, this.typedValue, true)
        axisLeft.axisLineColor = requireContext().resources.getColor(R.color.primary_text)
        axisLeft.setDrawGridLines(true)
        val alphaComponent = ColorUtils.setAlphaComponent(requireContext().resources.getColor(R.color.low_contrast_fg), 153)
        axisLeft.gridColor = alphaComponent
        axisLeft.granularity = 2.0f
        axisLeft.setLabelCount(8, true)
        axisLeft.typeface = ResourcesCompat.getFont(requireContext(), R.font.abc_diatype_medium)
        axisLeft.setPosition(YAxis.YAxisLabelPosition.OUTSIDE_CHART)
        binding.wormGraph.wormChart.legend.isEnabled = false


     /*   binding.wormGraph.wormChart.setOnChartValueSelectedListener(object : OnChartValueSelectedListener {
            @SuppressLint("SetTextI18n")
            override fun onValueSelected(e: Entry?, h: Highlight?) {

                e?.let {
                    // Do something with the selected entry
                    val xValue = it.x
                    val yValue = it.y
                    binding.wormHeading.wormGraphAtOver.text = "At $xValue Ov"
                    binding.wormHeading.wormGraphTeam1Score.text = "At $yValue Ov"

                }
            }

            override fun onNothingSelected() {
            }
        })*/
    }

    private fun runRateChart() {
        binding.rrGraph.rrChart.setPinchZoom(true)
        binding.rrGraph.rrChart.isDoubleTapToZoomEnabled = false
        binding.rrGraph.rrChart.setScaleEnabled(true)
        binding.rrGraph.rrChart.description.isEnabled = false
        binding.rrGraph.rrChart.invalidate()
        binding.rrGraph.rrChart.setMaxVisibleValueCount(10000)
        binding.rrGraph.rrChart.isDoubleTapToZoomEnabled = false
        binding.rrGraph.rrChart.xAxis.setGranularity(0.1f)
        binding.rrGraph.rrChart.xAxis.textColor = requireContext().resources.getColor(R.color.primary_text)
        binding.rrGraph.rrChart.xAxis.setDrawGridLines(false)
        binding.rrGraph.rrChart.xAxis.axisLineColor = requireContext().resources.getColor(R.color.primary_text)
        binding.rrGraph.rrChart.xAxis.typeface = ResourcesCompat.getFont(requireContext(), R.font.abc_diatype_medium)
        binding.rrGraph.rrChart.axisRight.setDrawGridLines(false)
        binding.rrGraph.rrChart.xAxis.position = XAxis.XAxisPosition.BOTTOM
        binding.rrGraph.rrChart.axisRight.isEnabled = false
        binding.rrGraph.rrChart.xAxis.setTextSize(10.0f)
        binding.rrGraph.rrChart.xAxis.axisLineWidth = 1.0f
        val lineChart: LineChart = binding.rrGraph.rrChart
        lineChart.animateX(400, Easing.EaseInCubic)
        binding.rrGraph.rrChart.viewPortHandler.setMaximumScaleY(10.0f)
        val axisLeft: YAxis = binding.rrGraph.rrChart.axisLeft
        axisLeft.granularity = 10.0f
        axisLeft.axisMinimum = 0.0f
        axisLeft.textColor = requireContext().resources.getColor(R.color.primary_text)
        axisLeft.textSize = 10.0f
        axisLeft.axisLineWidth = 1.0f
        axisLeft.axisLineColor = requireContext().resources.getColor(R.color.primary_text)
        axisLeft.setDrawGridLines(true)
        val alphaComponent = ColorUtils.setAlphaComponent(requireContext().resources.getColor(R.color.low_contrast_fg), 153)
        axisLeft.gridColor = alphaComponent
        axisLeft.gridColor = alphaComponent
        axisLeft.granularity = 2.0f
        axisLeft.setLabelCount(8, true)
        axisLeft.typeface = ResourcesCompat.getFont(requireContext(), R.font.abc_diatype_regular)
        axisLeft.setPosition(YAxis.YAxisLabelPosition.OUTSIDE_CHART)
        binding.rrGraph.rrChart.legend.isEnabled = false
    }
}