/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/13/24, 3:16 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/13/24, 3:16 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.player_details

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.models.player.recentModel.PlayerRecentModel
import com.nextzen.cricketbuzz.databinding.FragmentPlayerRecentBinding
import com.nextzen.cricketbuzz.ui.fragments.player_details.recent.PlayerRecentFormat
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class FragmentPlayerRecent(var playerRecent: PlayerRecentModel) :
    BaseFragment<FragmentPlayerRecentBinding?>() {
    var formatArrayAd: ViewPagerFragmentAdapter? = null
    var mFragmentList: MutableList<Fragment> = ArrayList()
    var titles: MutableList<String> = ArrayList()

    override fun getViewBinding(
        inflater: LayoutInflater?,
        container: ViewGroup?
    ): FragmentPlayerRecentBinding {
        return FragmentPlayerRecentBinding.inflate(inflater!!, container, false)
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun initView(view: View) {
        formatArrayAd = ViewPagerFragmentAdapter(requireActivity())
        binding!!.playerRecentViewPager.adapter = formatArrayAd
        binding!!.playerRecentViewPager.isSaveEnabled = true

        if (playerRecent.t20 != null && !playerRecent.t20.isEmpty()) {
            titles.add("T20")
            mFragmentList.add(PlayerRecentFormat(playerRecent.t20))
        }
        if (playerRecent.odi != null && !playerRecent.odi.isEmpty()) {
            titles.add("ODI")
            mFragmentList.add(PlayerRecentFormat(playerRecent.odi))
        }
        if (playerRecent.t20Domestic != null && !playerRecent.t20Domestic.isEmpty()) {
            titles.add("T20S")
            mFragmentList.add(PlayerRecentFormat(playerRecent.t20Domestic))
        }
        if (playerRecent.test != null && !playerRecent.test.isEmpty()) {
            titles.add("TEST")
            mFragmentList.add(PlayerRecentFormat(playerRecent.test))
        }


        if (!titles.isEmpty()) {
            TabLayoutMediator(
                binding!!.tabLayout,
                binding!!.playerRecentViewPager
            ) { tab: TabLayout.Tab, position: Int ->
                tab.setText(
                    titles[position]
                )
            }.attach()
            formatArrayAd!!.notifyDataSetChanged()
        }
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
