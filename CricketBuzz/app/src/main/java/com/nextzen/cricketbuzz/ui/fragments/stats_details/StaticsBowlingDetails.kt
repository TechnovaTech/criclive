/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/12/24, 1:27 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/12/24, 1:27 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.stats_details

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.models.seriesDetails.series_stats.Bowling
import com.nextzen.cricketbuzz.databinding.FragmentSeriesStatsFormetDetailsBinding
import com.nextzen.cricketbuzz.databinding.ItemStaticsListPlayerCardBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.PlayerProfile.ActivityPlayerProfile

class StaticsBowlingDetails(private var formatBowling: Bowling, private var staticsType: String) : BaseFragment<FragmentSeriesStatsFormetDetailsBinding?>() {

    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): FragmentSeriesStatsFormetDetailsBinding {
        return FragmentSeriesStatsFormetDetailsBinding.inflate(inflater!!, container, false)
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun initView(view: View) {
        val staticsBattingAdapter = StaticsBowlingAdapter(formatBowling, staticsType, context)
        binding!!.staticsRv.layoutManager =
            LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        binding!!.staticsRv.itemAnimator = DefaultItemAnimator()
        binding!!.staticsRv.adapter = staticsBattingAdapter
        binding!!.staticsRv.setHasFixedSize(true)
        staticsBattingAdapter.setList(formatBowling, staticsType, context)
        staticsBattingAdapter.notifyDataSetChanged()
    }


    private class StaticsBowlingAdapter(
        var parcelableList: Bowling,
        var staticsType: String?,
        var thisContext: Context?
    ) : RecyclerView.Adapter<StaticsBowlingAdapter.MyViewHolder>() {
        @SuppressLint("NotifyDataSetChanged")
        fun setList(list: Bowling, statics: String?, context: Context?) {
            this.parcelableList = list
            this.staticsType = statics
            this.thisContext = context

            notifyDataSetChanged()
        }


        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
            val inflater = LayoutInflater.from(parent.context)
            val binding = ItemStaticsListPlayerCardBinding.inflate(inflater, parent, false)
            return MyViewHolder(binding)
        }

        @SuppressLint("SetTextI18n", "NotifyDataSetChanged")
        override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
            val currentPosition = position + 1

            holder.bind(currentPosition, staticsType, parcelableList, position, thisContext)
        }


        override fun getItemCount(): Int {
            return if (staticsType != null) {
                when (staticsType) {
                    "Most_Wickets" -> parcelableList.mostWickets.size
                    "Best_figures" -> parcelableList.bestFigures.size
                    "Five_Wicket_Haul" -> parcelableList.fiveWicketHaul.size
                    "Best_Bowling_Average" -> parcelableList.bestBowlingAverage.size
                    "Best_Bowling_Strike_Rate" -> parcelableList.bestBowlingStrikeRate.size
                    "Best_Economy_Rates" -> parcelableList.bestEconomyRates.size
                    else -> 0
                }
            } else {
                0
            }
        }


        class MyViewHolder(private val binding: ItemStaticsListPlayerCardBinding) :
            RecyclerView.ViewHolder(binding.root) {
            @SuppressLint("SetTextI18n")
            fun bind(
                currentPosition: Int,
                staticsType: String?,
                parcelableList: Bowling,
                position: Int,
                thisContext: Context?
            ) {
                var playerId = ""
                var playerName = ""

                if (position == 0) {
                    binding.cardItem.visibility = View.VISIBLE
                    binding.cardItemTop.visibility = View.VISIBLE
                } else {
                    binding.cardItem.visibility = View.VISIBLE
                    binding.cardItemTop.visibility = View.GONE
                }

                val requestOptionsPlayer = RequestOptions()
                    .placeholder(R.drawable.player_placeholder)
                    .error(R.drawable.player_placeholder)
                    .dontAnimate()

                val requestOptions = RequestOptions()
                    .placeholder(R.drawable.placeholder)
                    .error(R.drawable.placeholder)
                    .dontAnimate()

                when (staticsType) {
                    "Most_Wickets" -> {
                        val mostRuns = parcelableList.mostWickets[position]
                        binding.titleRankingRate.text = "Wkt"
                        binding.titleInnings.text = "Innings"

                        playerId = mostRuns.playerId
                        playerName = mostRuns.playerName

                        binding.playerName.text = mostRuns.playerName
                        binding.playerTeam.text = mostRuns.teamShortName
                        binding.ranking.text = currentPosition.toString()
                        binding.rankingsRating.text = mostRuns.wickets
                        binding.rankingsInnings.text = mostRuns.matchesPlayed

                        Glide.with(thisContext!!)
                            .load(Constants.mTeamLogo + mostRuns.teamId)
                            .apply(requestOptions)
                            .into(binding.teamFlag)

                        Glide.with(thisContext)
                            .load(Constants.mPlayerLogo + mostRuns.playerId)
                            .apply(requestOptionsPlayer)
                            .into(binding.playerImage)
                    }

                    "Best_figures" -> {
                        val highestScore = parcelableList.bestFigures[position]
                        binding.titleRankingRate.text = "W/R"
                        binding.titleInnings.text = "Overs"

                        binding.playerName.text = highestScore.playerName
                        binding.playerTeam.text = highestScore.teamShortName
                        binding.ranking.text = currentPosition.toString()
                        binding.rankingsRating.text = highestScore.bestBowlingFigures
                        binding.rankingsInnings.text = highestScore.overs

                        playerId = highestScore.playerId
                        playerName = highestScore.playerName

                        Glide.with(thisContext!!)
                            .load(Constants.mTeamLogo + highestScore.teamId)
                            .apply(requestOptions)
                            .into(binding.teamFlag)

                        Glide.with(thisContext)
                            .load(Constants.mPlayerLogo + highestScore.playerId)
                            .apply(requestOptionsPlayer)
                            .into(binding.playerImage)
                    }

                    "Five_Wicket_Haul" -> {
                        val bestBattingAverage = parcelableList.fiveWicketHaul[position]
                        binding.titleRankingRate.text = "5W"
                        binding.titleInnings.text = "Innings"

                        playerId = bestBattingAverage.playerId
                        playerName = bestBattingAverage.playerName

                        binding.playerName.text = bestBattingAverage.playerName
                        binding.playerTeam.text = bestBattingAverage.teamShortName
                        binding.ranking.text = currentPosition.toString()
                        binding.rankingsRating.text = bestBattingAverage.fiveWicketsHaul
                        binding.rankingsInnings.text = bestBattingAverage.matchesPlayed

                        Glide.with(thisContext!!)
                            .load(Constants.mTeamLogo + bestBattingAverage.teamId)
                            .apply(requestOptions)
                            .into(binding.teamFlag)

                        Glide.with(thisContext)
                            .load(Constants.mPlayerLogo + bestBattingAverage.playerId)
                            .apply(requestOptionsPlayer)
                            .into(binding.playerImage)
                    }

                    "Best_Bowling_Average" -> {
                        val bestStrikeRate = parcelableList.bestBowlingAverage[position]
                        binding.titleRankingRate.text = "Avg"
                        binding.titleInnings.text = "Innings"

                        playerId = bestStrikeRate.playerId
                        playerName = bestStrikeRate.playerName

                        binding.playerName.text = bestStrikeRate.playerName
                        binding.playerTeam.text = bestStrikeRate.teamShortName
                        binding.ranking.text = currentPosition.toString()
                        binding.rankingsRating.text = bestStrikeRate.bestBowlingAverage
                        binding.rankingsInnings.text = bestStrikeRate.matchesPlayed

                        Glide.with(thisContext!!)
                            .load(Constants.mTeamLogo + bestStrikeRate.teamId)
                            .apply(requestOptions)
                            .into(binding.teamFlag)

                        Glide.with(thisContext)
                            .load(Constants.mPlayerLogo + bestStrikeRate.playerId)
                            .apply(requestOptionsPlayer)
                            .into(binding.playerImage)
                    }

                    "Best_Bowling_Strike_Rate" -> {
                        val mostHundreds = parcelableList.bestBowlingStrikeRate[position]
                        binding.titleRankingRate.text = "S/R"
                        binding.titleInnings.text = "Innings"

                        playerId = mostHundreds.playerId
                        playerName = mostHundreds.playerName

                        binding.playerName.text = mostHundreds.playerName
                        binding.playerTeam.text = mostHundreds.teamShortName
                        binding.ranking.text = currentPosition.toString()
                        binding.rankingsRating.text = mostHundreds.bowlingStrikeRate
                        binding.rankingsInnings.text = mostHundreds.matchesPlayed

                        Glide.with(thisContext!!)
                            .load(Constants.mTeamLogo + mostHundreds.teamId)
                            .apply(requestOptions)
                            .into(binding.teamFlag)

                        Glide.with(thisContext)
                            .load(Constants.mPlayerLogo + mostHundreds.playerId)
                            .apply(requestOptionsPlayer)
                            .into(binding.playerImage)
                    }

                    "Best_Economy_Rates" -> {
                        val mostFifties = parcelableList.bestEconomyRates[position]
                        binding.titleRankingRate.text = "50s"
                        binding.titleInnings.text = "Innings"

                        playerId = mostFifties.playerId
                        playerName = mostFifties.playerName

                        binding.playerName.text = mostFifties.playerName
                        binding.playerTeam.text = mostFifties.teamShortName
                        binding.ranking.text = currentPosition.toString()
                        binding.rankingsRating.text = mostFifties.economy
                        binding.rankingsInnings.text = mostFifties.matchesPlayed

                        Glide.with(thisContext!!)
                            .load(Constants.mTeamLogo + mostFifties.teamId)
                            .apply(requestOptions)
                            .into(binding.teamFlag)

                        Glide.with(thisContext)
                            .load(Constants.mPlayerLogo + mostFifties.playerId)
                            .apply(requestOptionsPlayer)
                            .into(binding.playerImage)
                    }
                }
                val finalPlayerId = playerId
                val finalPlayerName = playerName


                binding.cardItem.setOnClickListener { view: View? ->
                    val intent = Intent(thisContext, ActivityPlayerProfile::class.java)
                    intent.putExtra("playerId", finalPlayerId)
                    intent.putExtra("playerName", finalPlayerName)
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    thisContext!!.startActivity(intent)
                }
            }
        }
    }
}
