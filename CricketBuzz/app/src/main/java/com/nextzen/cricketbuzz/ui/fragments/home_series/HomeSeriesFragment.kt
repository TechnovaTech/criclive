/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/8/24, 11:55 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/8/24, 11:55 PM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.home_series

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.databinding.FragmentSeriesBinding
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import java.util.Arrays

class HomeSeriesFragment : BaseFragment<FragmentSeriesBinding?>() {
    var intFragment: InternationalSeriesListFragment? = null
    var t20Fragment: T20LeagueSeriesListFragment? = null
    var domesticFragment: DomesticSeriesListFragment? = null
    var womenFragment: WomenSeriesListFragment? = null


    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): FragmentSeriesBinding {
        return FragmentSeriesBinding.inflate(inflater!!, container, false)
    }

    override fun initView(view: View) {
        intFragment = InternationalSeriesListFragment()
        t20Fragment = T20LeagueSeriesListFragment()
        domesticFragment = DomesticSeriesListFragment()
        womenFragment = WomenSeriesListFragment()

        val adapter: ViewPagerAdapter = ViewPagerAdapter(requireActivity())
        binding!!.viewPager.adapter = adapter
        binding!!.viewPager.offscreenPageLimit = 4
        binding!!.viewPager.currentItem = 0
        binding!!.viewPager.isSaveEnabled = true

        TabLayoutMediator(
            binding!!.tabLayout,
            binding!!.viewPager
        ) { tab: TabLayout.Tab, position: Int ->
            tab.setText(adapter.getPageTitle(position))
        }.attach()
    }


    private inner class ViewPagerAdapter(fragmentActivity: FragmentActivity) :
        FragmentStateAdapter(fragmentActivity) {
        private val fragments: List<Fragment> =
            Arrays.asList<Fragment>(intFragment, t20Fragment, domesticFragment, womenFragment)
        private val titles: List<String> =
            mutableListOf("International", "T20 League", "Domestic", "Women")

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
}
