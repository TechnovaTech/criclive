/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/11/24, 2:31 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/11/24, 2:31 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.series_details

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RelativeLayout
import androidx.appcompat.widget.AppCompatTextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.models.seriesDetails.series_stats.FormatType
import com.nextzen.cricketbuzz.data.models.seriesDetails.series_stats.SeriesStatsModel
import com.nextzen.cricketbuzz.databinding.FragmentSeriesStatsViewBinding
import com.nextzen.cricketbuzz.databinding.ItemSeriesStaticsHomeCardBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.SeriesStatsActivity.ActivitySeriesStats
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.Locale

class SeriesStatsFragment(list: List<String>, statsModel: SeriesStatsModel) :
    BaseFragment<FragmentSeriesStatsViewBinding?>() {

    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): FragmentSeriesStatsViewBinding {
        return FragmentSeriesStatsViewBinding.inflate(inflater!!, container, false)
    }

    private var formatAdapter: FormatAdapter? = null
    private var formatDataAdapter: FormatDataAdapter? = null
    var responseList: List<String> = ArrayList()
    private var seriesStats: SeriesStatsModel = SeriesStatsModel()
    var colorRandom: Array<String> = arrayOf("#B32D057F", "#B3055A7F", "#B305067F")
    var colorPalette: Int = 0

    init {
        this.responseList = list
        this.seriesStats = statsModel
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun initView(view: View) {
        thisContext = context

        val layoutManager: RecyclerView.LayoutManager = LinearLayoutManager(thisContext)
        binding!!.formatRecycleView.layoutManager = layoutManager
        binding!!.formatRecycleView.setHasFixedSize(true)
        val horizontalLayout =
            LinearLayoutManager(thisContext, LinearLayoutManager.HORIZONTAL, false)
        binding!!.formatRecycleView.layoutManager = horizontalLayout
        binding!!.formatRecycleView.isNestedScrollingEnabled = true

        Log.d("FormatDataAdapter", "setStatics: " + responseList.size)

        formatAdapter = FormatAdapter(
            seriesStats.formatArray,
            thisContext
        ) { response: String? ->
            Log.d("FormatDataAdapter", "setStatics: $response")
            if (response == "t20" && seriesStats.t20 != null) {
                formatDataAdapter = FormatDataAdapter(seriesStats.t20, thisContext)
            } else if (response == "odi" && seriesStats.odi != null) {
                formatDataAdapter = FormatDataAdapter(seriesStats.odi, thisContext)
            } else if (response == "test" && seriesStats.test != null) {
                formatDataAdapter = FormatDataAdapter(seriesStats.test, thisContext)
            }
            binding!!.statsViewpager.adapter = formatDataAdapter
        }
        binding!!.formatRecycleView.adapter = formatAdapter
        binding!!.formatRecycleView.addOnScrollListener(OnScrollListener())
        formatAdapter!!.notifyDataSetChanged()

        binding!!.formatRecycleView.post {
            formatAdapter!!.clickLastItem()
        }
        binding!!.formatRecycleView.scrollToPosition(0)
    }

    @SuppressLint("NotifyDataSetChanged")
    fun setStatics(seriesStat: SeriesStatsModel) {
        this.seriesStats = seriesStat
        this.responseList = seriesStats.formatArray

        if (formatAdapter == null) {
            formatAdapter = FormatAdapter(
                seriesStat.formatArray,
                thisContext
            ) { response: String? ->
                Log.d("FormatDataAdapter", "setStatics: $response")
                if (response == "t20" && seriesStat.t20 != null) {
                    formatDataAdapter = FormatDataAdapter(seriesStat.t20, thisContext)
                } else if (response == "odi" && seriesStat.odi != null) {
                    formatDataAdapter = FormatDataAdapter(seriesStat.odi, thisContext)
                } else if (response == "test" && seriesStat.test != null) {
                    formatDataAdapter = FormatDataAdapter(seriesStat.test, thisContext)
                }
                binding!!.statsViewpager.adapter = formatDataAdapter
            }
            binding!!.formatRecycleView.adapter = formatAdapter
        } else {
            formatAdapter!!.setList(seriesStat.formatArray)
        }
        //  formatAdapter.setList(seriesStats.getFormatArray());
        formatAdapter!!.notifyDataSetChanged()

        binding!!.formatRecycleView.post {
            formatAdapter!!.clickLastItem()
        }
        binding!!.formatRecycleView.addOnScrollListener(OnScrollListener())
        binding!!.formatRecycleView.scrollToPosition(0)
    }

    internal inner class OnScrollListener : RecyclerView.OnScrollListener() {
        override fun onScrollStateChanged(recyclerView: RecyclerView, i4: Int) {
            super.onScrollStateChanged(recyclerView, i4)
            binding!!.formatRecycleView.removeOnScrollListener(this)
        }
    }


    class FormatAdapter(var responseList: List<String>, var thisContext: Context?, private val listener: OnItemClickListener) :
        RecyclerView.Adapter<FormatAdapter.MyViewHolder>() {

        fun interface OnItemClickListener {
            fun onItemClick(response: String?)
        }

        fun setList(list: List<String>) {
            this.responseList = list
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
            val itemView = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_series_stats_format_tab, parent, false)

            return MyViewHolder(itemView)
        }

        fun clickLastItem() {
            val lastPosition = itemCount - 1
            if (lastPosition >= 0) {
                selectedPosition = lastPosition
                notifyItemChanged(selectedPosition)
                listener.onItemClick(responseList[selectedPosition])
            }
        }

        @SuppressLint("SetTextI18n", "UseCompatLoadingForDrawables", "NotifyDataSetChanged")
        override fun onBindViewHolder(
            holder: MyViewHolder,
            @SuppressLint("RecyclerView") position: Int
        ) {
            val response = responseList[position]
            holder.bind(response, position, thisContext)
            //  holder.itemView.setOnClickListener(v -> listener.onItemClick(response));
            holder.itemView.setOnClickListener { v: View? ->
                val previousPosition = selectedPosition
                selectedPosition = position
                notifyItemChanged(previousPosition)
                notifyItemChanged(selectedPosition)
                listener.onItemClick(response)
            }
        }

        override fun getItemCount(): Int {
            return responseList.size
        }

        inner class MyViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            private val item_format_name: AppCompatTextView =
                view.findViewById(R.id.item_format_name)
            private val item_layout: RelativeLayout = view.findViewById(R.id.item_layout)

            @SuppressLint("SetTextI18n", "NotifyDataSetChanged", "UseCompatLoadingForDrawables")
            fun bind(response: String, position: Int, thisContext: Context?) {
                if (position == selectedPosition) {
                    item_layout.background =
                        ContextCompat.getDrawable(
                            item_layout.context,
                            R.drawable.tab_bg_selected_fill
                        )
                } else {
                    item_layout.background =
                        ContextCompat.getDrawable(item_layout.context, R.drawable.tab_bg_unselected)
                }
                item_format_name.text = response.uppercase(Locale.getDefault()) + " Stats"
            }
        }

        companion object {
            private var selectedPosition = RecyclerView.NO_POSITION // Initialize with no selection
        }
    }


    class FormatDataAdapter(private val formatType: FormatType, var thisContext: Context?) :
        RecyclerView.Adapter<FormatDataAdapter.ViewHolder>() {
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val inflater = LayoutInflater.from(parent.context)
            val binding = ItemSeriesStaticsHomeCardBinding.inflate(inflater, parent, false)
            return ViewHolder(binding)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            holder.bind(formatType, thisContext)
        }

        override fun getItemCount(): Int {
            return 1
        }

        class ViewHolder(private val binding: ItemSeriesStaticsHomeCardBinding) :
            RecyclerView.ViewHolder(binding.root) {
            @SuppressLint("SetTextI18n", "NotifyDataSetChanged", "UseCompatLoadingForDrawables")
            fun bind(response: FormatType, thisContext: Context?) {
                Glide.with(thisContext!!)
                    .load(Constants.mPlayerLogo + response.topGuns.mostRuns.playerId)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.player_placeholder)
                            .dontAnimate()
                            .error(R.drawable.player_placeholder)
                    )
                    .into(binding.mostRunsImage)
                binding.mostRunsName.text = response.topGuns.mostRuns.playerName
                binding.mostRunsScore.text = response.topGuns.mostRuns.runsScored
                binding.mostRunsTeamName.text = response.topGuns.mostRuns.teamShortName

                Glide.with(thisContext)
                    .load(Constants.mPlayerLogo + response.topGuns.highestScore.playerId)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.player_placeholder)
                            .dontAnimate()
                            .error(R.drawable.player_placeholder)
                    )
                    .into(binding.highestScoreImage)
                binding.highestScoreName.text = response.topGuns.highestScore.playerName
                binding.highestScoreScore.text = response.topGuns.highestScore.highestScore
                binding.highestScoreTeamName.text = response.topGuns.highestScore.teamShortName

                Glide.with(thisContext)
                    .load(Constants.mPlayerLogo + response.topGuns.mostWickets.playerId)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.player_placeholder)
                            .dontAnimate()
                            .error(R.drawable.player_placeholder)
                    )
                    .into(binding.mostWicketsImage)
                binding.mostWicketsName.text = response.topGuns.mostWickets.playerName
                binding.mostWicketsScore.text = response.topGuns.mostWickets.wickets
                binding.mostWicketsTeamName.text = response.topGuns.mostWickets.teamShortName

                Glide.with(thisContext)
                    .load(Constants.mPlayerLogo + response.topGuns.bestFigures.playerId)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.player_placeholder)
                            .dontAnimate()
                            .error(R.drawable.player_placeholder)
                    )
                    .into(binding.bestFiguresImage)
                binding.bestFiguresName.text = response.topGuns.bestFigures.playerName
                binding.bestFiguresScore.text = response.topGuns.bestFigures.bestBowlingFigures
                binding.bestFiguresTeamName.text = response.topGuns.bestFigures.teamShortName

                binding.battingStats.setOnClickListener { view1: View? ->
                    val type = object : TypeToken<FormatType?>() {}.type
                    val json = Gson().toJson(response, type)
                    val intent = Intent(thisContext, ActivitySeriesStats::class.java)
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    intent.putExtra("format", json)
                    intent.putExtra("from", "batting")
                    intent.putExtra("toolbarTitle", "Batting Statics")
                    thisContext.startActivity(intent)
                }


                binding.bowlingStats.setOnClickListener { view12: View? ->
                    val type = object : TypeToken<FormatType?>() {}.type
                    val json = Gson().toJson(response, type)
                    val intent = Intent(thisContext, ActivitySeriesStats::class.java)
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    intent.putExtra("format", json)
                    intent.putExtra("from", "bowling")
                    intent.putExtra("toolbarTitle", "Bowling Statics")
                    thisContext.startActivity(intent)
                }
            }
        }
    }


    companion object {
        private var thisContext: Context? = null
    }
}
