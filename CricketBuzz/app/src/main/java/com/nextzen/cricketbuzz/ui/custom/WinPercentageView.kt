/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 9/3/24, 1:08 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 9/3/24, 1:08 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.custom

import android.animation.LayoutTransition
import android.annotation.SuppressLint
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.LinearLayout
import android.widget.RelativeLayout
import com.nextzen.cricketbuzz.databinding.WidgetMatchLiveWinPercentageBinding


class WinPercentageView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : RelativeLayout(context, attrs, defStyleAttr) {
    private var binding: WidgetMatchLiveWinPercentageBinding = WidgetMatchLiveWinPercentageBinding.inflate(LayoutInflater.from(context), this, true)

    init {
     //   binding.winPercentParent.layoutTransition.enableTransitionType(LayoutTransition.CHANGING)
        layoutTransition = LayoutTransition()
        layoutTransition.setAnimateParentHierarchy(false)
    }

    @SuppressLint("SetTextI18n")
    fun setWinPercentages(homeTeamName: String, homeTeamPercentage: String, awayTeamName: String, awayTeamPercentage: String, tiePercentage: String) {
        // Set team names and percentages
        binding.winPercentParent.visibility = View.VISIBLE
        binding.liveWinProbTeam1Name.text = homeTeamName.replace("-", "")
        binding.liveWinProbTeam1Per.text = "$homeTeamPercentage %"

        binding.liveWinProbTeam2Name.text = awayTeamName.replace("-", "")
        binding.liveWinProbTeam2Per.text = "$awayTeamPercentage %"


        // Set draw visibility and percentage if needed

        if (tiePercentage.isNotEmpty() && tiePercentage != "0"){
            binding.liveWinProbDrawPerBar.visibility = View.VISIBLE
            binding.liveWinProbDrawName.visibility = View.VISIBLE
            binding.liveWinProbDrawPer.visibility = View.VISIBLE

            binding.liveWinProbDrawPer.text = "$tiePercentage %"
        } else {
            binding.liveWinProbDrawPerBar.visibility = View.GONE
            binding.liveWinProbDrawName.visibility = View.GONE
            binding.liveWinProbDrawPer.visibility = View.GONE
        }




        var home: Float = 0f
        var away: Float = 0f
        var draw: Float = 0f

        if (homeTeamPercentage.isNotEmpty()){
            home = homeTeamPercentage.toFloat()
        }
        if (awayTeamPercentage.isNotEmpty()){
            away = awayTeamPercentage.toFloat()
        }
        if (tiePercentage.isNotEmpty()){
            draw = tiePercentage.toFloat()
        }
        // Update bars with layout weights
        updateBarWeights(home, draw, away)
    }

    private fun updateBarWeights(homePercentage: Float, drawPercentage: Float, awayPercentage: Float) {
        val team1LayoutParams = binding.liveWinProbTeam1PerBar.layoutParams as LinearLayout.LayoutParams
        team1LayoutParams.weight = homePercentage
        binding.liveWinProbTeam1PerBar.layoutParams = team1LayoutParams

        val drawLayoutParams = binding.liveWinProbDrawPerBar.layoutParams as LinearLayout.LayoutParams
        drawLayoutParams.weight = drawPercentage
        binding.liveWinProbDrawPerBar.layoutParams = drawLayoutParams

        val team2LayoutParams = binding.liveWinProbTeam2PerBar.layoutParams as LinearLayout.LayoutParams
        team2LayoutParams.weight = awayPercentage
        binding.liveWinProbTeam2PerBar.layoutParams = team2LayoutParams

        requestLayout()
    }

}