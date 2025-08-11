/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/7/24, 4:31 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/7/24, 3:29 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.activity

import android.annotation.SuppressLint
import android.provider.Settings
import android.util.Log
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentStatePagerAdapter
import androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener
import com.nextzen.cricketbuzz.base.BaseActivity
import com.nextzen.cricketbuzz.data.local.SharedHelper.putKey
import com.nextzen.cricketbuzz.data.local.SharedHelper.putKeyFCM
import com.nextzen.cricketbuzz.databinding.ActivityMainBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.fragments.home_fixtures.FixtureMatchesFragment.OnLoadMoreData
import com.nextzen.cricketbuzz.ui.fragments.home_fixtures.HomeFixtureFragment
import com.nextzen.cricketbuzz.ui.fragments.home_main.HomeFragment
import com.nextzen.cricketbuzz.ui.fragments.home_main.HomeFragment.OnNewsAllClick
import com.nextzen.cricketbuzz.ui.fragments.home_more.HomeMoreFragment
import com.nextzen.cricketbuzz.ui.fragments.home_news.HomeNewsFragment
import com.nextzen.cricketbuzz.ui.fragments.home_series.HomeSeriesFragment
import com.google.android.gms.tasks.Task
import com.google.android.play.core.review.ReviewManagerFactory
import com.google.firebase.messaging.FirebaseMessaging
import me.ibrahimsn.lib.OnItemSelectedListener

class MainActivity : BaseActivity<ActivityMainBinding?>(), OnLoadMoreData, OnNewsAllClick {
    var mFragmentList: MutableList<Fragment> = ArrayList()

    var adapter: FragmentAdapter? = null

    override fun getViewBinding(): ActivityMainBinding {
        setDarkLightStatsBarItem()
        return ActivityMainBinding.inflate(layoutInflater)
    }
    var homeFragment: HomeFragment? = null
    var seriesFragment: HomeSeriesFragment? = null
    var fixtureFragment: HomeFixtureFragment? = null
    var newsFragment: HomeNewsFragment? = null
    var moreFragment: HomeMoreFragment? = null

    override fun initView() {
        //  setStatusBarTransparent();



        FirebaseMessaging.getInstance().token.addOnCompleteListener { task: Task<String?> ->
            if (task.isSuccessful) {
                Log.e("fcm device_token", task.result!!)

                @SuppressLint("HardwareIds") val deviceId = Settings.Secure.getString(
                    contentResolver, Settings.Secure.ANDROID_ID
                )
                putKey(this, "device_token", task.result)
                putKeyFCM(this, "device_id", deviceId)
            }
        }

        homeFragment = HomeFragment()
        seriesFragment = HomeSeriesFragment()
        fixtureFragment = HomeFixtureFragment()
        newsFragment = HomeNewsFragment()
        moreFragment = HomeMoreFragment()

        mFragmentList.add(homeFragment!!)
        mFragmentList.add(seriesFragment!!)
        mFragmentList.add(fixtureFragment!!)
        mFragmentList.add(newsFragment!!)
        mFragmentList.add(moreFragment!!)


        adapter = FragmentAdapter(mFragmentList, supportFragmentManager)
        binding!!.homeViewPager.adapter = adapter
        binding!!.homeViewPager.currentItem = 2
        binding!!.homeViewPager.setScrollable(false)
        binding!!.homeViewPager.isSaveEnabled = false
        binding!!.homeViewPager.offscreenPageLimit = 5
        binding!!.bottomBar.itemActiveIndex = 2

        binding!!.bottomBar.onItemSelectedListener = object : OnItemSelectedListener {
            override fun onItemSelect(pos: Int): Boolean {
                binding!!.homeViewPager.currentItem = pos
                return true
            }
        } as OnItemSelectedListener?

        binding!!.homeViewPager.addOnPageChangeListener(object : SimpleOnPageChangeListener() {
            override fun onPageSelected(position: Int) {
                binding!!.bottomBar.itemActiveIndex = position
            }
        })

        requestInAppReview()

        binding!!.bannerAds.setPlacementId(Constants.HOME_BANNER_AD_ID)
    }


    override fun onLoadMoreData(status: String?, page: Int) {
        fixtureFragment!!.loadMore(status!!, page)
    }

    override fun onNewsAllClick(page: Int) {
        binding!!.homeViewPager.currentItem = page
    }


    class FragmentAdapter(var mFragments: List<Fragment>?, fm: FragmentManager?) :
        FragmentStatePagerAdapter(
            fm!!
        ) {
        override fun getItem(position: Int): Fragment {
            return mFragments!![position]
        }

        override fun getCount(): Int {
            return if (mFragments == null) 0 else mFragments!!.size
        }
    }

    override fun onResume() {
        super.onResume()
    }

    override fun onDestroy() {
        super.onDestroy()
        //  binding.bannerAds.destroy();
    }

    override fun onPause() {
        super.onPause()
        //binding.bannerAds.destroy();
    }

    private fun requestInAppReview() {
        // Create an instance of ReviewManager
        val reviewManager = ReviewManagerFactory.create(this)

        // Request a ReviewInfo object from the ReviewManager
        val request: Task<com.google.android.play.core.review.ReviewInfo> = reviewManager.requestReviewFlow()

        // Listen for the completion of the request
        request.addOnCompleteListener { task ->
            if (task.isSuccessful) {
                // The ReviewInfo object is successfully created
                val reviewInfo = task.result

                // Launch the review flow
                val flow = reviewManager.launchReviewFlow(this, reviewInfo)

                // Optional: Listen for when the review flow finishes
                flow.addOnCompleteListener {
                    Log.d("InAppReview", "Review flow completed")
                }
            } else {
                // Handle the error (e.g., the user might not be eligible for the review)
                Log.e("InAppReview", "Error: ${task.exception?.message}")
            }
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        super.onBackPressed()
        this.finishAffinity()
    }

    fun onBackPressed(view: View) {}
}
