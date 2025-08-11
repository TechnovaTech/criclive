/*
 * Created by Pronab Sen Gupta on 11/24/23, 10:13 PM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/24/23, 10:06 PM
 */
package com.nextzen.cricketbuzz.ui.fragments.ranking.women

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.models.ranking.menRanking.MenRankingModel
import com.nextzen.cricketbuzz.data.models.ranking.teamRanking.TeamRankingModel
import com.nextzen.cricketbuzz.data.models.ranking.womenRanking.WomenRankingModel
import com.nextzen.cricketbuzz.databinding.FragmentTeamRankingBinding
import com.nextzen.cricketbuzz.ui.activity.RankingActivity.RankingIView
import com.nextzen.cricketbuzz.ui.activity.RankingActivity.RankingPresenter
import com.nextzen.cricketbuzz.ui.fragments.ranking.TeamRankingView
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class WomenTeamRankingFragment : BaseFragment<FragmentTeamRankingBinding?>(), RankingIView {
    var thisContext: Context? = null

    var adapter: ViewPagerFragmentAdapter? = null

    var mFragmentList: MutableList<Fragment> = ArrayList()
    var titles: MutableList<String> = ArrayList()

    private val presenter = RankingPresenter<WomenTeamRankingFragment>()

    override fun getViewBinding(
        inflater: LayoutInflater?,
        container: ViewGroup?
    ): FragmentTeamRankingBinding {
        return FragmentTeamRankingBinding.inflate(inflater!!, container, false)
    }

    override fun initView(view: View) {
        this.thisContext = context
        presenter.attachView(this)

        binding!!.loading.visibility = View.VISIBLE

        adapter = ViewPagerFragmentAdapter(requireActivity())
        binding!!.viewPager.adapter = adapter
        binding!!.viewPager.isSaveEnabled = true

        presenter.getTeamRanking()
    }

    override fun onSuccess(menRanking: MenRankingModel) {
    }

    override fun onSuccessWomen(womenRanking: WomenRankingModel) {
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onSuccessTeam(teamRanking: TeamRankingModel) {
        binding!!.loading.visibility = View.GONE

        if (teamRanking != null) {
            if (teamRanking.t20.women.team.rank != null) {
                titles.add("T20")
                mFragmentList.add(TeamRankingView(teamRanking.t20.women.team))
            }

            if (teamRanking.odi.women.team.rank != null) {
                titles.add("ODI")
                mFragmentList.add(TeamRankingView(teamRanking.odi.women.team))
            }
            if (teamRanking.test.women.team.rank != null) {
                titles.add("TEST")
                mFragmentList.add(TeamRankingView(teamRanking.test.women.team))
            }

            if (!titles.isEmpty()) {
                binding!!.viewPager.visibility = View.VISIBLE
                TabLayoutMediator(
                    binding!!.tabLayout,
                    binding!!.viewPager
                ) { tab: TabLayout.Tab, position: Int ->
                    tab.setText(
                        titles[position]
                    )
                }.attach()
                adapter!!.notifyDataSetChanged()
            }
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
