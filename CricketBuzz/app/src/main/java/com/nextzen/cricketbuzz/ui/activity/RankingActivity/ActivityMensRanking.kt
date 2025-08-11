/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/13/24, 4:32 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/13/24, 4:32 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.activity.RankingActivity

import android.annotation.SuppressLint
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.base.BaseActivity
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.databinding.ActivityRankingBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.custom.InterstitialAdManager
import com.nextzen.cricketbuzz.ui.fragments.ranking.men.MenRankingFragment
import com.nextzen.cricketbuzz.ui.fragments.ranking.men.MenTeamRankingFragment
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class ActivityMensRanking : BaseActivity<ActivityRankingBinding?>() {
    var adapter: ViewPagerFragmentAdapter? = null

    private var interstitialAdManager: InterstitialAdManager? = null
    var titles: Array<String> = arrayOf("Team", "Batter", "Bowler", "All Rounder")


    override fun getViewBinding(): ActivityRankingBinding {
        setDarkLightStatsBarItem()
        return ActivityRankingBinding.inflate(layoutInflater)
    }

    @SuppressLint("SetTextI18n")
    override fun initView() {
        binding!!.rankingsToolbar.sectionName.text = "Men's Ranking"
        binding!!.rankingsToolbar.sectionName.setTextColor(resources.getColor(R.color.primary_text))
        binding!!.rankingsToolbar.sectionName.visibility = View.VISIBLE

        binding!!.rankingsToolbar.backBtnMode.visibility = View.VISIBLE

        adapter = ViewPagerFragmentAdapter(
            this
        )
        binding!!.rankingsViewpager.adapter = adapter
        binding!!.rankingsViewpager.isSaveEnabled = true
        binding!!.rankingsViewpager.currentItem = 0
        binding!!.rankingsViewpager.offscreenPageLimit = 4

        TabLayoutMediator(
            binding!!.tabLayout,
            binding!!.rankingsViewpager
        ) { tab: TabLayout.Tab, position: Int ->
            tab.setText(
                titles[position]
            )
        }.attach()
        binding!!.bannerAds.setPlacementId(Constants.HOME_BANNER_AD_ID)
        binding!!.rankingsToolbar.backBtnMode.setOnClickListener {
            onBackPressed()
            finish()
        }

        if (SharedHelper.getBoolKey(this, Constants.isShowInterstitialAds)){
            interstitialAdManager = InterstitialAdManager(this, Constants.INTERSTITIAL_AD_ID)
            if (SharedHelper.getKey(this, Constants.adsNetworkType, "Facebook") == "AdMob"){
                interstitialAdManager?.showAdMob(this)
            }else{
                interstitialAdManager?.showAdFacebook()
            }
        }
    }


    inner class ViewPagerFragmentAdapter(fragmentActivity: FragmentActivity) :
        FragmentStateAdapter(fragmentActivity) {
        override fun createFragment(position: Int): Fragment {
            when (position) {
                0 -> return MenTeamRankingFragment()
                1 -> return MenRankingFragment(1)
                2 -> return MenRankingFragment(2)
                3 -> return MenRankingFragment(3)
            }
            return MenTeamRankingFragment()
        }

        override fun getItemCount(): Int {
            return titles.size
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (interstitialAdManager != null){
            interstitialAdManager?.destroyAd()
        }
    }
}
