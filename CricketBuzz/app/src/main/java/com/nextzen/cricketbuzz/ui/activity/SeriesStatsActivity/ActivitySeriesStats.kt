/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/12/24, 12:49 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/12/24, 12:49 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.activity.SeriesStatsActivity

import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.nextzen.cricketbuzz.base.BaseActivity
import com.nextzen.cricketbuzz.data.models.seriesDetails.series_stats.FormatType
import com.nextzen.cricketbuzz.databinding.ActivitySeriesStatsDetailsBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.fragments.stats_details.StaticsBattingDetails
import com.nextzen.cricketbuzz.ui.fragments.stats_details.StaticsBowlingDetails
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayout.OnTabSelectedListener
import com.google.android.material.tabs.TabLayoutMediator
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class ActivitySeriesStats : BaseActivity<ActivitySeriesStatsDetailsBinding?>() {

    override fun getViewBinding(): ActivitySeriesStatsDetailsBinding {
        return ActivitySeriesStatsDetailsBinding.inflate(layoutInflater)
    }
    var viewPagerFragmentAdapter: ViewPagerFragmentAdapter? = null
    var format: FormatType? = null
    var title: String? = null
    var seriesId: String? = null
    var from: String? = null
    var currentPosition: String? = null
    var mFragmentList: MutableList<Fragment> = ArrayList()
    var titles: MutableList<String> = ArrayList()

    override fun initView() {
        val intent = intent
        val bundle = intent.extras
        if (bundle != null) {
            val type = object : TypeToken<FormatType?>() {}.type

            title = bundle.getString("toolbarTitle")
            seriesId = bundle.getString("seriesId")
            from = bundle.getString("from")
            format = Gson().fromJson(bundle.getString("format"), type)
        }

        binding!!.potToolbar.sectionName.text = title

        binding!!.potToolbar.backBtn.setOnClickListener { view: View? ->
            onBackPressed()
            finish()
        }

        binding!!.bannerAds.setPlacementId(Constants.HOME_BANNER_AD_ID)

        if (format != null) {
            if (from == "batting") {
                if (format!!.batting != null) {
                    if (format!!.batting.mostRuns != null && !format!!.batting.mostRuns.isEmpty()) {
                        titles.add("Most_Runs")
                        mFragmentList.add(StaticsBattingDetails(format!!.batting, "Most_Runs"))
                    }
                    if (format!!.batting.highestScore != null && !format!!.batting.highestScore.isEmpty()) {
                        titles.add("Highest_Score")
                        mFragmentList.add(StaticsBattingDetails(format!!.batting, "Highest_Score"))
                    }
                    if (format!!.batting.mostHundreds != null && !format!!.batting.mostHundreds.isEmpty()) {
                        titles.add("Most_Hundreds")
                        mFragmentList.add(StaticsBattingDetails(format!!.batting, "Most_Hundreds"))
                    }
                    if (format!!.batting.mostFifties != null && !format!!.batting.mostFifties.isEmpty()) {
                        titles.add("Most_Fifties")
                        mFragmentList.add(StaticsBattingDetails(format!!.batting, "Most_Fifties"))
                    }
                    if (format!!.batting.most6S != null && !format!!.batting.most6S.isEmpty()) {
                        titles.add("Most_6s")
                        mFragmentList.add(StaticsBattingDetails(format!!.batting, "Most_6s"))
                    }
                    if (format!!.batting.most4S != null && !format!!.batting.most4S.isEmpty()) {
                        titles.add("Most_4s")
                        mFragmentList.add(StaticsBattingDetails(format!!.batting, "Most_4s"))
                    }
                    if (format!!.batting.bestStrikeRate != null && !format!!.batting.bestStrikeRate.isEmpty()) {
                        titles.add("Best_Strike_Rate")
                        mFragmentList.add(
                            StaticsBattingDetails(
                                format!!.batting,
                                "Best_Strike_Rate"
                            )
                        )
                    }
                    if (format!!.batting.bestBattingAverage != null && !format!!.batting.bestBattingAverage.isEmpty()) {
                        titles.add("Best_Batting_Average")
                        mFragmentList.add(
                            StaticsBattingDetails(
                                format!!.batting,
                                "Best_Batting_Average"
                            )
                        )
                    }
                }
            } else if (from == "bowling") {
                if (format!!.bowling != null) {
                    if (format!!.bowling.mostWickets != null && !format!!.bowling.mostWickets.isEmpty()) {
                        titles.add("Most_Wickets")
                        mFragmentList.add(StaticsBowlingDetails(format!!.bowling, "Most_Wickets"))
                    }
                    if (format!!.bowling.bestFigures != null && !format!!.bowling.bestFigures.isEmpty()) {
                        titles.add("Best_figures")
                        mFragmentList.add(StaticsBowlingDetails(format!!.bowling, "Best_figures"))
                    }
                    if (format!!.bowling.fiveWicketHaul != null && !format!!.bowling.fiveWicketHaul.isEmpty()) {
                        titles.add("Five_Wicket_Haul")
                        mFragmentList.add(
                            StaticsBowlingDetails(
                                format!!.bowling,
                                "Five_Wicket_Haul"
                            )
                        )
                    }
                    if (format!!.bowling.bestBowlingAverage != null && !format!!.bowling.bestBowlingAverage.isEmpty()) {
                        titles.add("Best_Bowling_Average")
                        mFragmentList.add(
                            StaticsBowlingDetails(
                                format!!.bowling,
                                "Best_Bowling_Average"
                            )
                        )
                    }
                    if (format!!.bowling.bestBowlingStrikeRate != null && !format!!.bowling.bestBowlingStrikeRate.isEmpty()) {
                        titles.add("Best_Bowling_Strike_Rate")
                        mFragmentList.add(
                            StaticsBowlingDetails(
                                format!!.bowling,
                                "Best_Bowling_Strike_Rate"
                            )
                        )
                    }
                    if (format!!.bowling.bestEconomyRates != null && !format!!.bowling.bestEconomyRates.isEmpty()) {
                        titles.add("Best_Economy_Rates")
                        mFragmentList.add(
                            StaticsBowlingDetails(
                                format!!.bowling,
                                "Best_Economy_Rates"
                            )
                        )
                    }
                }
            }
        }

        viewPagerFragmentAdapter = ViewPagerFragmentAdapter(
            this
        )
        binding!!.activityViewpager.adapter = viewPagerFragmentAdapter
        binding!!.activityViewpager.isSaveEnabled = true

        TabLayoutMediator(
            binding!!.tabLayout,
            binding!!.activityViewpager
        ) { tab: TabLayout.Tab, position: Int ->
            tab.setText(
                titles[position].replace("_".toRegex(), " ")
            )
        }.attach()

        binding!!.tabLayout.addOnTabSelectedListener(object : OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                currentPosition = titles[tab.position]
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {
            }

            override fun onTabReselected(tab: TabLayout.Tab) {
            }
        })
    }


    inner class ViewPagerFragmentAdapter(fragmentActivity: FragmentActivity) :
        FragmentStateAdapter(fragmentActivity) {
        override fun createFragment(position: Int): Fragment {
            return mFragmentList[position]
        }

        override fun getItemCount(): Int {
            return mFragmentList.size
        }
    }
}
