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
import com.nextzen.cricketbuzz.data.models.playerModel.BattingStat
import com.nextzen.cricketbuzz.databinding.FragmentPlayerBattingInfoBinding
import com.nextzen.cricketbuzz.ui.fragments.player_details.view.PlayerBattingLayoutView
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayout.OnTabSelectedListener

class FragmentPlayerBatting(var batting: List<BattingStat>) :
    BaseFragment<FragmentPlayerBattingInfoBinding?>() {
    var playerBattingLayoutView: PlayerBattingLayoutView? = null


    override fun getViewBinding(
        inflater: LayoutInflater?,
        container: ViewGroup?
    ): FragmentPlayerBattingInfoBinding {
        return FragmentPlayerBattingInfoBinding.inflate(inflater!!, container, false)
    }

    override fun initView(view: View) {
        playerBattingLayoutView = PlayerBattingLayoutView(context)

        for (i in batting.indices) {
            binding!!.playerBattingTab.addTab(
                binding!!.playerBattingTab.newTab().setText(batting[i].format)
            )
        }

        if (binding!!.playerBattingTab.tabCount != -1) {
            binding!!.playerBattingView.removeAllViews()
            binding!!.playerBattingView.addView(
                playerBattingLayoutView,
                0,
                ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
            )
            playerBattingLayoutView!!.setData(batting[0])
        }


        binding!!.playerBattingTab.addOnTabSelectedListener(object : OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                binding!!.playerBattingView.removeAllViews()
                binding!!.playerBattingView.addView(
                    playerBattingLayoutView,
                    0,
                    ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )
                )
                playerBattingLayoutView!!.setData(batting[tab.position])
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {
            }

            override fun onTabReselected(tab: TabLayout.Tab) {
            }
        })
    }
}
