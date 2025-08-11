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
import com.nextzen.cricketbuzz.data.models.playerModel.BattingStat
import com.nextzen.cricketbuzz.databinding.FragmentPlayerBattingViewLayoutBinding

class PlayerBattingLayoutView(context: Context?) : LinearLayout(context) {


    var binding: FragmentPlayerBattingViewLayoutBinding =
        FragmentPlayerBattingViewLayoutBinding.inflate(LayoutInflater.from(context), this, true)


    fun setData(battingStats: BattingStat) {
        if (battingStats.matches != null) {
            binding.matches.text = battingStats.matches

            if (battingStats.matches.isEmpty()) {
                binding.matches.text = "-"
            }
        } else {
            binding.matches.text = "-"
        }

        if (battingStats.innings != null) {
            binding.innings.text = battingStats.innings
            if (battingStats.innings.isEmpty()) {
                binding.innings.text = "-"
            }
        } else {
            binding.innings.text = "-"
        }

        if (battingStats.runs != null) {
            binding.runs.text = battingStats.runs
            if (battingStats.runs.isEmpty()) {
                binding.runs.text = "-"
            }
        } else {
            binding.runs.text = "-"
        }

        if (battingStats.strikeRate != null) {
            binding.strikeRate.text = battingStats.strikeRate

            if (battingStats.strikeRate.isEmpty()) {
                binding.strikeRate.text = "-"
            }
        } else {
            binding.strikeRate.text = "-"
        }

        if (battingStats.average != null) {
            binding.average.text = battingStats.average
            if (battingStats.average.isEmpty()) {
                binding.average.text = "-"
            }
        } else {
            binding.average.text = "-"
        }

        if (battingStats.foursix != null) {
            for (i in battingStats.foursix.split("/".toRegex()).dropLastWhile { it.isEmpty() }
                .toTypedArray().indices) {
                if (i == 0) {
                    binding.fours.text =
                        battingStats.foursix.split("/".toRegex()).dropLastWhile { it.isEmpty() }
                            .toTypedArray()[i]
                }
                if (i == 1) {
                    binding.sixes.text =
                        battingStats.foursix.split("/".toRegex()).dropLastWhile { it.isEmpty() }
                            .toTypedArray()[i]
                }
            }

            if (battingStats.foursix.isEmpty()) {
                binding.fours.text = "-"
                binding.sixes.text = "-"
            }
        } else {
            binding.fours.text = "-"
            binding.sixes.text = "-"
        }

        if (battingStats.hundredsfifties != null) {
            for (i in battingStats.hundredsfifties.split("/".toRegex())
                .dropLastWhile { it.isEmpty() }
                .toTypedArray().indices) {
                if (i == 0) {
                    binding.fifties.text =
                        battingStats.hundredsfifties.split("/".toRegex())
                            .dropLastWhile { it.isEmpty() }
                            .toTypedArray()[i]
                }
                if (i == 1) {
                    binding.hundreds.text =
                        battingStats.hundredsfifties.split("/".toRegex())
                            .dropLastWhile { it.isEmpty() }
                            .toTypedArray()[i]
                }
            }

            if (battingStats.hundredsfifties.isEmpty()) {
                binding.hundreds.text = "-"
                binding.fifties.text = "-"
            }
        } else {
            binding.hundreds.text = "-"
            binding.fifties.text = "-"
        }
    }
}
