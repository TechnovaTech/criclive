/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/12/24, 2:46 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/12/24, 2:46 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.activity.PlayerProfile

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.util.Log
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
import com.nextzen.cricketbuzz.data.models.player.recentModel.PlayerRecentModel
import com.nextzen.cricketbuzz.data.models.playerModel.PlayerModel
import com.nextzen.cricketbuzz.databinding.ActivityPlayerProfileBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.custom.InterstitialAdManager
import com.nextzen.cricketbuzz.ui.fragments.player_details.FragmentPlayerBatting
import com.nextzen.cricketbuzz.ui.fragments.player_details.FragmentPlayerBowling
import com.nextzen.cricketbuzz.ui.fragments.player_details.FragmentPlayerInfo
import com.nextzen.cricketbuzz.ui.fragments.player_details.FragmentPlayerRecent
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class ActivityPlayerProfile : BaseActivity<ActivityPlayerProfileBinding?>(), PlayerProfileIView {
    var playerId: String? = null
    var playerName: String? = ""
    var colorRandom: Array<String> = arrayOf("#B32D057F", "#B3055A7F", "#B305067F")
    var colorPalette: Int = 0
    var presenter: PlayerProfilePresenter<ActivityPlayerProfile> = PlayerProfilePresenter()

    var adapter: MyFragmentStateAdapter? = null

    private var interstitialAdManager: InterstitialAdManager? = null
    var mFragmentList: MutableList<Fragment> = ArrayList()
    var titles: MutableList<String> = ArrayList()


    override fun getViewBinding(): ActivityPlayerProfileBinding {
        return ActivityPlayerProfileBinding.inflate(layoutInflater)
    }

    override fun initView() {
        setStatusBarTransparent()
        presenter.attachView(this)
        setStatusBarTransparent()

        val intent = intent
        val bundle = intent.extras
        if (bundle != null) {
            playerId = bundle.getString("playerId")
            playerName = bundle.getString("playerName")
        }

        adapter = MyFragmentStateAdapter(
            this, mFragmentList
        )
        binding!!.playerProfileViewPager.adapter = adapter
        binding!!.playerProfileViewPager.offscreenPageLimit = 1
        binding!!.playerProfileViewPager.currentItem = 0
        binding!!.playerProfileViewPager.isSaveEnabled = true

        TabLayoutMediator(
            binding!!.playerProfileTabLayout,
            binding!!.playerProfileViewPager
        ) { tab: TabLayout.Tab, position: Int ->
            tab.setText(
                titles[position]
            )
        }.attach()

        presenter.getPlayerProfile(playerId)


        colorPalette = Color.parseColor(colorRandom[(Math.random() * colorRandom.size).toInt()])

        checkNotNull(playerName)
        val playerNamePart =
            playerName!!.split(" ".toRegex(), limit = 2).toTypedArray() // Split into two parts

        binding!!.playerEndName.text = playerName

        binding!!.bannerAds.setPlacementId(Constants.HOME_BANNER_AD_ID)

        if (playerNamePart.size > 1) {
            binding!!.playerName.text = playerNamePart[0]
            binding!!.playerSurname.text = playerNamePart[1]
        } else {
            binding!!.playerName.text = playerNamePart[0]
            binding!!.playerSurname.text = ""
        }
        Glide.with(this)
            .load(Constants.mPlayerLogo + playerId)
            .apply(
                RequestOptions()
                    .placeholder(R.drawable.player_placeholder)
                    .error(R.drawable.player_placeholder)
                    .dontAnimate()
            )
            .into(binding!!.playerImageIv)

        binding!!.playerProfileBackButton.setOnClickListener { onBackPressedDispatcher.onBackPressed() }


        if (SharedHelper.getBoolKey(this, Constants.isShowInterstitialAds)){
            interstitialAdManager = InterstitialAdManager(this, Constants.INTERSTITIAL_AD_ID)
            if (SharedHelper.getKey(this, Constants.adsNetworkType, "Facebook") == "AdMob"){
                interstitialAdManager?.showAdMob(this)
            }else{
                interstitialAdManager?.showAdFacebook()
            }

        }
    }


    @SuppressLint("SetTextI18n", "NotifyDataSetChanged")
    override fun onSuccess(player: PlayerModel) {
        presenter.getPlayerRecent(playerId)

        if (player != null) {
            Glide.with(this)
                .asBitmap()
                .load(Constants.mTeamLogo + player.teamID)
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
                        binding!!.teamImage.setImageBitmap(resource)
                        Palette.from(resource).generate(paletteAsyncListener(ArrayList<Int>()))
                    }
                })

            binding!!.teamName.text = player.intlTeam
            binding!!.playerAge.text = "• " + getAge(player.dob) + " yrs"

            titles.add("Player Info")
            mFragmentList.add(FragmentPlayerInfo(player))

            if (player.battingStats != null) {
                titles.add("Batting")
                mFragmentList.add(FragmentPlayerBatting(player.battingStats))
            }
            if (player.battingStats != null) {
                titles.add("Bowling")
                mFragmentList.add(FragmentPlayerBowling(player.bowlingStats))
            }
            adapter!!.notifyDataSetChanged()
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onSuccessRecent(playerRecent: PlayerRecentModel) {
        try {
            val fragmentPlayerRecent = FragmentPlayerRecent(playerRecent)
            mFragmentList.add(fragmentPlayerRecent)
            titles.add("Recent")
            adapter!!.notifyDataSetChanged()
        } catch (e: Exception) {
            Log.d("TAG", "onSuccessStats: " + e.message)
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

    fun dominantColor(dominantColor: Int) {
        if (getNightMode(this) == 1) {
            val color = resources.getColor(R.color.primary_bg_dark)
            binding!!.playerProfileLightBackground.background = GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM,
                intArrayOf(
                    ColorUtils.blendARGB(color, dominantColor, 0.3f),
                    color
                )
            )
        } else {
            binding!!.playerProfileLightBackground.setBackgroundColor(
                ColorUtils.blendARGB(
                    resources.getColor(R.color.black), dominantColor, 0.3f
                )
            )
        }
    }

    private inner class paletteAsyncListener(val arrayList: ArrayList<Int>) :
        Palette.PaletteAsyncListener {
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

    override fun onDestroy() {
        super.onDestroy()
        if (interstitialAdManager != null){
            interstitialAdManager?.destroyAd()
        }
    }
}
