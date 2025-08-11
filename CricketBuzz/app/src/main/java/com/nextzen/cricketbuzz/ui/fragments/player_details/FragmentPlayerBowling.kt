/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/13/24, 2:16 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/13/24, 2:16 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.player_details

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.models.playerModel.BowlingStat
import com.nextzen.cricketbuzz.databinding.FragmentPlayerBattingInfoBinding
import com.nextzen.cricketbuzz.ui.fragments.player_details.view.PlayerBowlingLayoutView
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayout.OnTabSelectedListener

class FragmentPlayerBowling(var bowling: List<BowlingStat>) :
    BaseFragment<FragmentPlayerBattingInfoBinding?>() {
    var playerBowlingLayoutView: PlayerBowlingLayoutView? = null


    override fun getViewBinding(
        inflater: LayoutInflater?,
        container: ViewGroup?
    ): FragmentPlayerBattingInfoBinding {
        return FragmentPlayerBattingInfoBinding.inflate(inflater!!, container, false)
    }
    override fun initView(view: View) {
        playerBowlingLayoutView = PlayerBowlingLayoutView(context)

        for (i in bowling.indices) {
            binding!!.playerBattingTab.addTab(
                binding!!.playerBattingTab.newTab().setText(bowling[i].format)
            )
        }

        if (binding!!.playerBattingTab.tabCount != -1) {
            binding!!.playerBattingView.removeAllViews()
            binding!!.playerBattingView.addView(
                playerBowlingLayoutView,
                0,
                ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
            )
            playerBowlingLayoutView!!.setData(bowling[0])
        }


        binding!!.playerBattingTab.addOnTabSelectedListener(object : OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                binding!!.playerBattingView.removeAllViews()
                binding!!.playerBattingView.addView(
                    playerBowlingLayoutView,
                    0,
                    ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )
                )
                playerBowlingLayoutView!!.setData(bowling[tab.position])
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {
            }

            override fun onTabReselected(tab: TabLayout.Tab) {
            }
        })
    }
}
