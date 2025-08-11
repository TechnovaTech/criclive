/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/12/24, 12:52 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/12/24, 12:52 AM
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
import com.nextzen.cricketbuzz.data.models.seriesDetails.series_stats.Batting
import com.nextzen.cricketbuzz.databinding.FragmentSeriesStatsFormetDetailsBinding
import com.nextzen.cricketbuzz.databinding.ItemStaticsListPlayerCardBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.PlayerProfile.ActivityPlayerProfile

class StaticsBattingDetails(var formatBatting: Batting, var staticsType: String) :
    BaseFragment<FragmentSeriesStatsFormetDetailsBinding?>() {

    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): FragmentSeriesStatsFormetDetailsBinding {
        return FragmentSeriesStatsFormetDetailsBinding.inflate(inflater!!, container, false)
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun initView(view: View) {
        val staticsBattingAdapter = StaticsBattingAdapter(formatBatting, staticsType, context)
        binding!!.staticsRv.layoutManager =
            LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        binding!!.staticsRv.itemAnimator = DefaultItemAnimator()
        binding!!.staticsRv.adapter = staticsBattingAdapter
        binding!!.staticsRv.setHasFixedSize(true)
        staticsBattingAdapter.setList(formatBatting, staticsType, context)
        staticsBattingAdapter.notifyDataSetChanged()
    }


    private class StaticsBattingAdapter(
        var parcelableList: Batting,
        var staticsType: String?,
        var thisContext: Context?
    ) : RecyclerView.Adapter<StaticsBattingAdapter.MyViewHolder>() {
        @SuppressLint("NotifyDataSetChanged")
        fun setList(list: Batting, statics: String?, context: Context?) {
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
                    "Most_Runs" -> parcelableList.mostRuns.size
                    "Highest_Score" -> parcelableList.highestScore.size
                    "Best_Batting_Average" -> parcelableList.bestBattingAverage.size
                    "Best_Strike_Rate" -> parcelableList.bestStrikeRate.size
                    "Most_Hundreds" -> parcelableList.mostHundreds.size
                    "Most_Fifties" -> parcelableList.mostFifties.size
                    "Most_6s" -> parcelableList.most6S.size
                    "Most_4s" -> parcelableList.most4S.size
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
                parcelableList: Batting,
                position: Int,
                thisContext: Context?
            ) {
                var playerId = ""
                var playerName = ""

                if (position == 0) {
                    binding.cardItem.visibility = View.VISIBLE
                    binding.cardItemTop.visibility = View.VISIBLE
                } else {
                    binding.cardItemTop.visibility = View.GONE
                    binding.cardItem.visibility = View.VISIBLE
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
                    "Most_Runs" -> {
                        val mostRuns = parcelableList.mostRuns[position]
                        binding.titleRankingRate.text = "Runs"
                        binding.titleInnings.text = "Innings"

                        playerId = mostRuns.playerId
                        playerName = mostRuns.playerName

                        binding.playerName.text = mostRuns.playerName
                        binding.playerTeam.text = mostRuns.teamShortName
                        binding.ranking.text = currentPosition.toString()
                        binding.rankingsRating.text = mostRuns.runsScored
                        binding.rankingsInnings.text = mostRuns.inningsPlayed

                        Glide.with(thisContext!!)
                            .load(Constants.mTeamLogo + mostRuns.teamId)
                            .apply(requestOptions)
                            .into(binding.teamFlag)

                        Glide.with(thisContext)
                            .load(Constants.mPlayerLogo + mostRuns.playerId)
                            .apply(requestOptionsPlayer)
                            .into(binding.playerImage)
                    }

                    "Highest_Score" -> {
                        val highestScore = parcelableList.highestScore[position]
                        binding.titleRankingRate.text = "Runs"
                        binding.titleInnings.text = "Balls"

                        binding.playerName.text = highestScore.playerName
                        binding.playerTeam.text = highestScore.teamShortName
                        binding.ranking.text = currentPosition.toString()
                        binding.rankingsRating.text = highestScore.highestScore
                        binding.rankingsInnings.text = highestScore.ballsFaced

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

                    "Best_Batting_Average" -> {
                        val bestBattingAverage = parcelableList.bestBattingAverage[position]
                        binding.titleRankingRate.text = "Avg"
                        binding.titleInnings.text = "Innings"

                        playerId = bestBattingAverage.playerId
                        playerName = bestBattingAverage.playerName

                        binding.playerName.text = bestBattingAverage.playerName
                        binding.playerTeam.text = bestBattingAverage.teamShortName
                        binding.ranking.text = currentPosition.toString()
                        binding.rankingsRating.text = bestBattingAverage.average
                        binding.rankingsInnings.text = bestBattingAverage.inningsPlayed

                        Glide.with(thisContext!!)
                            .load(Constants.mTeamLogo + bestBattingAverage.teamId)
                            .apply(requestOptions)
                            .into(binding.teamFlag)

                        Glide.with(thisContext)
                            .load(Constants.mPlayerLogo + bestBattingAverage.playerId)
                            .apply(requestOptionsPlayer)
                            .into(binding.playerImage)
                    }

                    "Best_Strike_Rate" -> {
                        val bestStrikeRate = parcelableList.bestStrikeRate[position]
                        binding.titleRankingRate.text = "S/R"
                        binding.titleInnings.text = "Innings"

                        playerId = bestStrikeRate.playerId
                        playerName = bestStrikeRate.playerName

                        binding.playerName.text = bestStrikeRate.playerName
                        binding.playerTeam.text = bestStrikeRate.teamShortName
                        binding.ranking.text = currentPosition.toString()
                        binding.rankingsRating.text = bestStrikeRate.battingStrikeRate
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

                    "Most_Hundreds" -> {
                        val mostHundreds = parcelableList.mostHundreds[position]
                        binding.titleRankingRate.text = "100s"
                        binding.titleInnings.text = "Innings"

                        playerId = mostHundreds.playerId
                        playerName = mostHundreds.playerName

                        binding.playerName.text = mostHundreds.playerName
                        binding.playerTeam.text = mostHundreds.teamShortName
                        binding.ranking.text = currentPosition.toString()
                        binding.rankingsRating.text = mostHundreds.hundred
                        binding.rankingsInnings.text = mostHundreds.inningsPlayed

                        Glide.with(thisContext!!)
                            .load(Constants.mTeamLogo + mostHundreds.teamId)
                            .apply(requestOptions)
                            .into(binding.teamFlag)

                        Glide.with(thisContext)
                            .load(Constants.mPlayerLogo + mostHundreds.playerId)
                            .apply(requestOptionsPlayer)
                            .into(binding.playerImage)
                    }

                    "Most_Fifties" -> {
                        val mostFifties = parcelableList.mostFifties[position]
                        binding.titleRankingRate.text = "50s"
                        binding.titleInnings.text = "Innings"

                        playerId = mostFifties.playerId
                        playerName = mostFifties.playerName

                        binding.playerName.text = mostFifties.playerName
                        binding.playerTeam.text = mostFifties.teamShortName
                        binding.ranking.text = currentPosition.toString()
                        binding.rankingsRating.text = mostFifties.fifties
                        binding.rankingsInnings.text = mostFifties.inningsPlayed

                        Glide.with(thisContext!!)
                            .load(Constants.mTeamLogo + mostFifties.teamId)
                            .apply(requestOptions)
                            .into(binding.teamFlag)

                        Glide.with(thisContext)
                            .load(Constants.mPlayerLogo + mostFifties.playerId)
                            .apply(requestOptionsPlayer)
                            .into(binding.playerImage)
                    }

                    "Most_6s" -> {
                        val most6s = parcelableList.most6S[position]
                        binding.titleRankingRate.text = "4s"
                        binding.titleInnings.text = "Innings"

                        playerId = most6s.playerId
                        playerName = most6s.playerName

                        binding.playerName.text = most6s.playerName
                        binding.playerTeam.text = most6s.teamShortName
                        binding.ranking.text = currentPosition.toString()
                        binding.rankingsRating.text = most6s.sixes
                        binding.rankingsInnings.text = most6s.matchesPlayed

                        Glide.with(thisContext!!)
                            .load(Constants.mTeamLogo + most6s.teamId)
                            .apply(requestOptions)
                            .into(binding.teamFlag)

                        Glide.with(thisContext)
                            .load(Constants.mPlayerLogo + most6s.playerId)
                            .apply(requestOptionsPlayer)
                            .into(binding.playerImage)
                    }

                    "Most_4s" -> {
                        val most4s = parcelableList.most4S[position]
                        binding.titleRankingRate.text = "6s"
                        binding.titleInnings.text = "Innings"
                        playerId = most4s.playerId
                        playerName = most4s.playerName

                        binding.playerName.text = most4s.playerName
                        binding.playerTeam.text = most4s.teamShortName
                        binding.ranking.text = currentPosition.toString()
                        binding.rankingsRating.text = most4s.fours
                        binding.rankingsInnings.text = most4s.inningsPlayed

                        Glide.with(thisContext!!)
                            .load(Constants.mTeamLogo + most4s.teamId)
                            .apply(requestOptions)
                            .into(binding.teamFlag)

                        Glide.with(thisContext)
                            .load(Constants.mPlayerLogo + most4s.playerId)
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
