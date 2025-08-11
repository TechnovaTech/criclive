/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/9/24, 3:38 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/9/24, 3:38 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.activity.SeriesDetails

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.util.Log
import android.view.View
import androidx.core.graphics.ColorUtils
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.palette.graphics.Palette
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.bumptech.glide.request.target.SimpleTarget
import com.bumptech.glide.request.transition.Transition
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.base.BaseActivity
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.data.local.SharedHelper.getNightMode
import com.nextzen.cricketbuzz.data.models.seriesDetails.point_tables.PointTableModel
import com.nextzen.cricketbuzz.data.models.seriesDetails.series_matches.SeriesMatchModel
import com.nextzen.cricketbuzz.data.models.seriesDetails.series_stats.SeriesStatsModel
import com.nextzen.cricketbuzz.data.models.seriesDetails.team_squads.TeamSquadModel
import com.nextzen.cricketbuzz.databinding.ActivitySeriesDetailsBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.seriesDetails.SeriesDetailsIView
import com.nextzen.cricketbuzz.ui.activity.seriesDetails.SeriesDetailsPresenter
import com.nextzen.cricketbuzz.ui.custom.InterstitialAdManager
import com.nextzen.cricketbuzz.ui.fragments.series_details.SeriesMatchesFragment
import com.nextzen.cricketbuzz.ui.fragments.series_details.SeriesPointTableFragment
import com.nextzen.cricketbuzz.ui.fragments.series_details.SeriesStatsFragment
import com.nextzen.cricketbuzz.ui.fragments.series_details.SeriesTeamSquadFragment
import com.google.android.material.appbar.AppBarLayout
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import kotlin.math.abs

class ActivitySeriesDetails : BaseActivity<ActivitySeriesDetailsBinding?>(), SeriesDetailsIView {
    var seriesMatchesFragment: SeriesMatchesFragment = SeriesMatchesFragment()
    var seriesPointTableFragment: SeriesPointTableFragment = SeriesPointTableFragment()
    var seriesTeamSquadFragment: SeriesTeamSquadFragment = SeriesTeamSquadFragment()
    private var interstitialAdManager: InterstitialAdManager? = null
    var presenter: SeriesDetailsPresenter<ActivitySeriesDetails> = SeriesDetailsPresenter()
    var adapter: MyFragmentStateAdapter? = null
    var toolbarTitle: String? = null
    var seriesId: String? = null
    var seriesDate: String? = null
    var colorRandom: Array<String> = arrayOf("#B32D057F", "#B3055A7F", "#B305067F")
    var colorPalette: Int = 0
    private var fragmentList: MutableList<Fragment>? = null
    private var tabTitles: MutableList<String>? = null


    override fun getViewBinding(): ActivitySeriesDetailsBinding {
        return ActivitySeriesDetailsBinding.inflate(layoutInflater)
    }
    override fun initView() {
        presenter.attachView(this)
        setStatusBarTransparent()

        val intent = intent
        val bundle = intent.extras
        if (bundle != null) {
            seriesId = bundle.getString("seriesId")
            seriesDate = bundle.getString("seriesDate")
            toolbarTitle = bundle.getString("toolbarTitle")
        }
        // Initialize the lists
        fragmentList = ArrayList()
        tabTitles = ArrayList()

        binding!!.teamsUpcomingBar.backBtn.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
            finish()
        }

        colorPalette = Color.parseColor(colorRandom[(Math.random() * colorRandom.size).toInt()])
        binding!!.teamsUpcomingBar.sectionName.text = toolbarTitle
        binding!!.seriesName.text = toolbarTitle
        binding!!.timeInterval.text = seriesDate
        binding!!.bannerAds.setPlacementId(Constants.HOME_BANNER_AD_ID)

        Glide.with(this)
            .asBitmap()
            .load(Constants.mSeriesLogo + seriesId)
            .apply(
                RequestOptions()
                    .placeholder(R.drawable.placeholder)
                    .error(R.drawable.placeholder)
                    .dontAnimate()
            )
            .into(object : SimpleTarget<Bitmap?>() {
                override fun onResourceReady(
                    resource: Bitmap,
                    transition: Transition<in Bitmap?>?
                ) {
                    binding!!.seriesIcon.setImageBitmap(resource)
                    Palette.from(resource).generate(paletteAsyncListener(ArrayList<Int>()))
                }
            })

        binding!!.seriesInsideAppBarLay.addOnOffsetChangedListener { appBarLayout: AppBarLayout, verticalOffset: Int ->
            if (abs(verticalOffset.toDouble()).toInt() == appBarLayout.totalScrollRange) {
                binding!!.teamsUpcomingBar.sectionName.visibility = View.VISIBLE
                binding!!.view.visibility = View.GONE
            } else if (verticalOffset == 0) {
                binding!!.view.visibility = View.VISIBLE
                binding!!.teamsUpcomingBar.sectionName.visibility = View.GONE
            } else {
                binding!!.teamsUpcomingBar.sectionName.visibility = View.GONE
                binding!!.view.visibility = View.VISIBLE
            }
        }
        (fragmentList as ArrayList<Fragment>).add(seriesMatchesFragment)
        (tabTitles as ArrayList<String>).add("Fixtures")
        (fragmentList as ArrayList<Fragment>).add(seriesPointTableFragment)
        (tabTitles as ArrayList<String>).add("Points Table")
        (fragmentList as ArrayList<Fragment>).add(seriesTeamSquadFragment)
        (tabTitles as ArrayList<String>).add("Teams")

        adapter = MyFragmentStateAdapter(this, fragmentList as ArrayList<Fragment>)

        binding!!.seriesViewpager.adapter = adapter
        binding!!.seriesViewpager.offscreenPageLimit = 3
        binding!!.seriesViewpager.currentItem = 0
        binding!!.seriesViewpager.isSaveEnabled = true

        TabLayoutMediator(
            binding!!.seriesTabLayout,
            binding!!.seriesViewpager
        ) { tab: TabLayout.Tab, position: Int -> tab.setText((tabTitles as ArrayList<String>).get(position)) }.attach()

        presenter.getSeriesMatches(seriesId)
        presenter.getSeriesPointsTable(seriesId)
        presenter.getSeriesTeamSquad(seriesId)
        presenter.getSeriesStats(seriesId)


        if (SharedHelper.getBoolKey(this, Constants.isShowInterstitialAdsToSeriesDetail)){
            interstitialAdManager = InterstitialAdManager(this, Constants.INTERSTITIAL_AD_ID)
            if (SharedHelper.getKey(this, Constants.adsNetworkType, "Facebook") == "AdMob"){
                interstitialAdManager?.showAdMob(this)
            }else{
                interstitialAdManager?.showAdFacebook()
            }
        }
    }


    override fun onSuccessMatches(list: List<SeriesMatchModel>) {
        seriesMatchesFragment.setMatches(list)
    }

    override fun onSuccessPointTable(list: List<PointTableModel>) {
        seriesPointTableFragment.setPointTable(list)
    }

    override fun onSuccessTeamSquad(list: TeamSquadModel) {
        seriesTeamSquadFragment.setPointTable(list)
    }


    @SuppressLint("NotifyDataSetChanged")
    override fun onSuccessStats(statsModel: SeriesStatsModel) {
        try {
            val seriesStatsFragment = SeriesStatsFragment(statsModel.formatArray, statsModel)
            fragmentList!!.add(seriesStatsFragment)
            tabTitles!!.add("Stats")
            adapter!!.notifyDataSetChanged()
        } catch (e: Exception) {
            Log.d("TAG", "onSuccessStats: " + e.message)
        }
    }


    fun dominantColor(dominantColor: Int) {
        if (getNightMode(this) == 1) {
            val color = resources.getColor(R.color.live_match_bg)
            findViewById<View>(R.id.view).background = GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM,
                intArrayOf(
                    ColorUtils.blendARGB(color, dominantColor, 0.8f),
                    color
                )
            )
        } else {
            findViewById<View>(R.id.view).setBackgroundColor(
                ColorUtils.blendARGB(
                    resources.getColor(R.color.live_match_bg), dominantColor, 0.8f
                )
            )
        }
    }


    inner class paletteAsyncListener(val arrayList: ArrayList<Int>) : Palette.PaletteAsyncListener {
        // androidx.palette.graphics.Palette.PaletteAsyncListener
        override fun onGenerated(p10: Palette?) {
            checkNotNull(p10)
            p10.vibrantSwatch
            p10.lightVibrantSwatch
            p10.darkVibrantSwatch
            p10.mutedSwatch
            p10.lightMutedSwatch
            p10.darkMutedSwatch
            val swatches = p10.swatches
            var i10 = Int.MIN_VALUE
            for (i11 in swatches.indices) {
                val swatch = swatches[i11]
                val rgb = swatch.rgb
                val population = swatch.population
                swatch.hsl
                swatch.bodyTextColor
                swatch.titleTextColor
                arrayList.add(colorPalette)
                if (population > i10) {
                    colorPalette = rgb
                    i10 = population
                }
            }

            dominantColor(colorPalette)
        }
    }


    class MyFragmentStateAdapter(
        fragmentActivity: FragmentActivity,
        private val fragmentList: MutableList<Fragment>
    ) : FragmentStateAdapter(fragmentActivity) {
        override fun createFragment(position: Int): Fragment {
            return fragmentList[position]
        }

        override fun getItemCount(): Int {
            return fragmentList.size
        }

        fun addFragment(fragment: Fragment) {
            fragmentList.add(fragment)
            notifyItemInserted(fragmentList.size - 1)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (interstitialAdManager != null){
            interstitialAdManager?.destroyAd()
        }
    }

}
