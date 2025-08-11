/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/13/24, 2:21 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/13/24, 2:21 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.player_details.view

import android.content.Context
import android.view.LayoutInflater
import android.widget.LinearLayout
import com.nextzen.cricketbuzz.data.models.playerModel.BowlingStat
import com.nextzen.cricketbuzz.databinding.FragmentPlayerBowlingViewLayoutBinding

class PlayerBowlingLayoutView(context: Context?) : LinearLayout(context) {
    var binding: FragmentPlayerBowlingViewLayoutBinding =
        FragmentPlayerBowlingViewLayoutBinding.inflate(LayoutInflater.from(context), this, true)


    fun setData(bowlingStats: BowlingStat) {
        if (bowlingStats.matches != null) {
            binding.matches.text = bowlingStats.matches

            if (bowlingStats.matches.isEmpty()) {
                binding.matches.text = "-"
            }
        } else {
            binding.matches.text = "-"
        }

        if (bowlingStats.innings != null) {
            binding.innings.text = bowlingStats.innings
            if (bowlingStats.innings.isEmpty()) {
                binding.innings.text = "-"
            }
        } else {
            binding.innings.text = "-"
        }

        if (bowlingStats.wickets != null) {
            binding.wickets.text = bowlingStats.wickets
            if (bowlingStats.wickets.isEmpty()) {
                binding.wickets.text = "-"
            }
        } else {
            binding.wickets.text = "-"
        }

        if (bowlingStats.economyRate != null) {
            binding.economyRate.text = bowlingStats.economyRate

            if (bowlingStats.economyRate.isEmpty()) {
                binding.economyRate.text = "-"
            }
        } else {
            binding.economyRate.text = "-"
        }

        if (bowlingStats.average != null) {
            binding.average.text = bowlingStats.average
            if (bowlingStats.average.isEmpty()) {
                binding.average.text = "-"
            }
        } else {
            binding.average.text = "-"
        }

        if (bowlingStats.overs != null) {
            binding.overs.text = bowlingStats.overs
            if (bowlingStats.overs.isEmpty()) {
                binding.overs.text = "-"
            }
        } else {
            binding.overs.text = "-"
        }
        if (bowlingStats.fivetenWicketHauls != null) {
            binding.fivetenWicketHauls.text = bowlingStats.fivetenWicketHauls
            if (bowlingStats.fivetenWicketHauls.isEmpty()) {
                binding.fivetenWicketHauls.text = "-"
            }
        } else {
            binding.fivetenWicketHauls.text = "-"
        }
        if (bowlingStats.bestBowling != null) {
            binding.bestBowling.text = bowlingStats.bestBowling
            if (bowlingStats.bestBowling.isEmpty()) {
                binding.bestBowling.text = "-"
            }
        } else {
            binding.bestBowling.text = "-"
        }
        if (bowlingStats.strikeRate != null) {
            binding.strikeRate.text = bowlingStats.strikeRate
            if (bowlingStats.strikeRate.isEmpty()) {
                binding.strikeRate.text = "-"
            }
        } else {
            binding.strikeRate.text = "-"
        }
    }
}
