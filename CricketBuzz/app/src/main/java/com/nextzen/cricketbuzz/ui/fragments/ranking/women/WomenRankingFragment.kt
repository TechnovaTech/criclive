/*
 * Created by Pronab Sen Gupta on 11/24/23, 10:13 PM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/24/23, 9:45 PM
 */
package com.nextzen.cricketbuzz.ui.fragments.ranking.women

import android.annotation.SuppressLint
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
import com.nextzen.cricketbuzz.databinding.FragmentPlayerRankingBinding
import com.nextzen.cricketbuzz.ui.activity.RankingActivity.RankingIView
import com.nextzen.cricketbuzz.ui.activity.RankingActivity.RankingPresenter
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

@SuppressLint("NonConstantResourceId")
class WomenRankingFragment(type: Int) : BaseFragment<FragmentPlayerRankingBinding?>(),
    RankingIView {
    var mType: Int = 0

    var adapter: ViewPagerFragmentAdapter? = null

    var mFragmentList: MutableList<Fragment> = ArrayList()
    var titles: MutableList<String> = ArrayList()

    private val presenter = RankingPresenter<WomenRankingFragment>()


    init {
        this.mType = type
    }

    override fun getViewBinding(
        inflater: LayoutInflater?,
        container: ViewGroup?
    ): FragmentPlayerRankingBinding {
        return FragmentPlayerRankingBinding.inflate(inflater!!, container, false)
    }

    override fun initView(view: View) {
        presenter.attachView(this)

        binding!!.loading.visibility = View.VISIBLE

        adapter = ViewPagerFragmentAdapter(requireActivity())
        binding!!.viewPager.adapter = adapter
        binding!!.viewPager.isSaveEnabled = true

        presenter.getWomenPlayerRanking()
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onSuccess(menRanking: MenRankingModel) {
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onSuccessWomen(womenRanking: WomenRankingModel) {
        binding!!.loading.visibility = View.GONE


        if (mType == 1) {
            if (womenRanking != null) {
                if (womenRanking.t20.women.bat.rank != null) {
                    titles.add("T20")
                    mFragmentList.add(WomenRankingView(womenRanking.t20.women.bat.rank))
                }

                if (womenRanking.odi.women.bat.rank != null) {
                    titles.add("ODI")
                    mFragmentList.add(WomenRankingView(womenRanking.odi.women.bat.rank))
                }
                if (womenRanking.test.women.bat.rank != null) {
                    titles.add("Test")
                    mFragmentList.add(WomenRankingView(womenRanking.test.women.bat.rank))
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
        } else if (mType == 2) {
            if (womenRanking != null) {
                if (womenRanking.t20.women.bowl.rank != null) {
                    titles.add("T20")
                    mFragmentList.add(WomenRankingView(womenRanking.t20.women.bowl.rank))
                }

                if (womenRanking.odi.women.bowl.rank != null) {
                    titles.add("ODI")
                    mFragmentList.add(WomenRankingView(womenRanking.odi.women.bowl.rank))
                }
                if (womenRanking.test.women.bowl.rank != null) {
                    titles.add("Test")
                    mFragmentList.add(WomenRankingView(womenRanking.test.women.bowl.rank))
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
        } else if (mType == 3) {
            if (womenRanking != null) {
                if (womenRanking.t20.women.allrounder.rank != null) {
                    titles.add("T20")
                    mFragmentList.add(WomenRankingView(womenRanking.t20.women.allrounder.rank))
                }

                if (womenRanking.odi.women.allrounder.rank != null) {
                    titles.add("ODI")
                    mFragmentList.add(WomenRankingView(womenRanking.odi.women.allrounder.rank))
                }
                if (womenRanking.test.women.allrounder.rank != null) {
                    titles.add("Test")
                    mFragmentList.add(WomenRankingView(womenRanking.test.women.allrounder.rank))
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
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onSuccessTeam(teamRanking: TeamRankingModel) {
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
