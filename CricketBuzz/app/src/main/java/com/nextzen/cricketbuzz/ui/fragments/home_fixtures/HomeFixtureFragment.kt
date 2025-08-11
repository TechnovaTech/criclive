/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/7/24, 5:11 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/7/24, 5:11 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.home_fixtures

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Handler
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.nextzen.cricketbuzz.base.BaseActivity
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.local.SharedHelper.getNightMode
import com.nextzen.cricketbuzz.data.models.scheduleModel.ScheduleModel
import com.nextzen.cricketbuzz.databinding.FragmentHomeFixturesBinding
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import java.util.Arrays

class HomeFixtureFragment : BaseFragment<FragmentHomeFixturesBinding?>(), FixturesFragmentIView {
    private var context: Context? = null

    var delay: Int = 10000 // TODO: Change Api Requests time from here
    var handler: Handler? = null

    var fixtureLiveFragment: FixtureMatchesFragment? = null
    var fixtureUpcomingFragment: FixtureMatchesFragment? = null
    var fixtureFinishedFragment: FixtureMatchesFragment? = null

    var presenter: FixturesFragmentPresenter<HomeFixtureFragment> = FixturesFragmentPresenter()

    override fun getViewBinding(
        inflater: LayoutInflater?,
        container: ViewGroup?
    ): FragmentHomeFixturesBinding {
        return FragmentHomeFixturesBinding.inflate(inflater!!, container, false)
    }

    override fun initView(view: View) {
        context = this.getContext()
        presenter.attachView(this)


        handler = Handler()

        fixtureLiveFragment = FixtureMatchesFragment().newInstance("live")
        fixtureUpcomingFragment = FixtureMatchesFragment().newInstance("upcoming")
        fixtureFinishedFragment = FixtureMatchesFragment().newInstance("completed")

        val adapter: ViewPagerAdapter = ViewPagerAdapter(requireActivity())
        binding!!.viewPager.adapter = adapter
        binding!!.viewPager.offscreenPageLimit = 3
        binding!!.viewPager.currentItem = 0
        binding!!.viewPager.isSaveEnabled = true

        TabLayoutMediator(
            binding!!.tabLayout,
            binding!!.viewPager
        ) { tab: TabLayout.Tab, position: Int ->
            tab.setText(adapter.getPageTitle(position))
        }.attach()

        presenter.getScheduleMatchLive("all", 0)
        presenter.getScheduleMatchUpcoming("all", 0)
        presenter.getScheduleMatchFinished("all", 0)
    }

    fun loadMore(status: String, page: Int) {
        if (status == "completed") {
            presenter.getScheduleMatchFinished("all", page)
        } else if (status == "upcoming") {
            presenter.getScheduleMatchUpcoming("all", page)
        }
    }

    override fun onSuccessLive(list: List<ScheduleModel>) {
        if (list.isNotEmpty()) {
            binding!!.tabLayout.getTabAt(0)!!.setText("Live (" + list.size + ")")
        }

        if (list.isEmpty()) {
            fixtureLiveFragment!!.onSuccess(ArrayList())
        } else {
            fixtureLiveFragment!!.onSuccess(list)
        }
    }

    override fun onSuccessUpcoming(list: List<ScheduleModel>) {
        if (list.isEmpty()) {
            fixtureUpcomingFragment!!.onSuccess(ArrayList())
        } else {
            fixtureUpcomingFragment!!.onSuccess(list)
        }
    }

    override fun onSuccessFinished(list: List<ScheduleModel>) {
        if (list.isEmpty()) {
            fixtureFinishedFragment!!.onSuccess(ArrayList())
        } else {
            fixtureFinishedFragment!!.onSuccess(list)
        }
    }

    override fun onError(throwable: Throwable) {
        if (activity is BaseActivity<*>) {
            (activity as BaseActivity<*>?)!!.onErrorBase(throwable)
        }
    }

    override fun onResume() {
        super.onResume()
        presenter.getScheduleMatchLive("all", 0)
        handler!!.postDelayed(object : Runnable {
            override fun run() {
                presenter.getScheduleMatchLive("all", 0)
                handler!!.postDelayed(this, delay.toLong())
            }
        }, delay.toLong())
    }

    override fun onPause() {
        super.onPause()
        handler!!.removeCallbacksAndMessages(null)
    }

    override fun onDestroy() {
        super.onDestroy()
        handler!!.removeCallbacksAndMessages(null)
    }

    private inner class ViewPagerAdapter(fragmentActivity: FragmentActivity) :
        FragmentStateAdapter(fragmentActivity) {
        private val fragments: List<Fragment> = Arrays.asList<Fragment>(
            fixtureLiveFragment,
            fixtureUpcomingFragment,
            fixtureFinishedFragment
        )
        private val titles: List<String> = mutableListOf("Live", "Upcoming", "Finished")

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

    private fun setThemeTop() {
        if (getNightMode(requireContext()) == 0) {
            val gradientDrawable = GradientDrawable(
                GradientDrawable.Orientation.RIGHT_LEFT,
                intArrayOf(
                    Color.parseColor(application.upColor()), Color.parseColor(
                        application.downColor()
                    )
                )
            )
            gradientDrawable.cornerRadius = 0.0f
            binding!!.appBarLayout.background = gradientDrawable
        }
    }
}
