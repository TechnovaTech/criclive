/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/22/24, 11:16 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/22/24, 11:16 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.activity.seriesActivity

import android.annotation.SuppressLint
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.nextzen.cricketbuzz.base.BaseActivity
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.databinding.ActivitySeriesListBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.custom.InterstitialAdManager
import com.nextzen.cricketbuzz.ui.fragments.series.FragmentSeries
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class SeriesActivity: BaseActivity<ActivitySeriesListBinding>() {

    private var interstitialAdManager: InterstitialAdManager? = null
    var intFragment: FragmentSeries? = null
    var t20Fragment: FragmentSeries? = null
    var domesticFragment: FragmentSeries? = null
    var womenFragment: FragmentSeries? = null

    override fun getViewBinding(): ActivitySeriesListBinding {
        setDarkLightStatsBarItem()
        return ActivitySeriesListBinding.inflate(layoutInflater)
    }

    @SuppressLint("SetTextI18n")
    override fun initView() {

        binding.potToolbar.sectionName.text = "All Series"
        binding.potToolbar.backBtn.setOnClickListener {
            onBackPressed();
        }

        intFragment = FragmentSeries().newInstance("international")
        t20Fragment = FragmentSeries().newInstance("t20league")
        domesticFragment = FragmentSeries().newInstance("domestic")
        womenFragment = FragmentSeries().newInstance("women")

        val adapter: ViewPagerAdapter = ViewPagerAdapter(this)
        binding.viewpager.setAdapter(adapter)
        binding.viewpager.setOffscreenPageLimit(4)
        binding.viewpager.currentItem = 0
        binding.viewpager.isSaveEnabled = true
        binding.bannerAds.setPlacementId(Constants.HOME_BANNER_AD_ID);
        TabLayoutMediator(binding.tabLayout, binding.viewpager) { tab: TabLayout.Tab, position: Int -> tab.setText(adapter.getPageTitle(position)) }.attach()


        if (SharedHelper.getBoolKey(this, Constants.isShowInterstitialAds)){
            interstitialAdManager = InterstitialAdManager(this, Constants.INTERSTITIAL_AD_ID)
            if (SharedHelper.getKey(this, Constants.adsNetworkType, "Facebook") == "AdMob"){
                interstitialAdManager?.showAdMob(this)
            }else{
                interstitialAdManager?.showAdFacebook()
            }
        }
    }


    inner class ViewPagerAdapter(fragmentActivity: FragmentActivity) :
        FragmentStateAdapter(fragmentActivity) {
        private val fragments: List<Fragment> = listOf<Fragment>(intFragment!!, t20Fragment!!, domesticFragment!!, womenFragment!!)
        private val titles: List<String> = mutableListOf("International", "T20 League", "Domestic", "Women")

        override fun createFragment(position: Int): Fragment {
            return fragments[position]
        }

        override fun getItemCount(): Int {
            return titles.size
        }

        fun getPageTitle(position: Int): String {
            return titles[position]
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (interstitialAdManager != null){
            interstitialAdManager?.destroyAd()
        }
    }
}