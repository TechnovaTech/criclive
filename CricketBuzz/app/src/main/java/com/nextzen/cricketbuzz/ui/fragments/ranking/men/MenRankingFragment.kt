/*
 * Created by Pronab Sen Gupta on 11/24/23, 10:13 PM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/24/23, 9:45 PM
 */
package com.nextzen.cricketbuzz.ui.fragments.ranking.men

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
class MenRankingFragment(type: Int) : BaseFragment<FragmentPlayerRankingBinding?>(), RankingIView {
    var mType: Int = 0

    var adapter: ViewPagerFragmentAdapter? = null

    var mFragmentList: MutableList<Fragment> = ArrayList()
    var titles: MutableList<String> = ArrayList()

    private val presenter = RankingPresenter<MenRankingFragment>()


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

        presenter.getMenPlayerRanking()
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onSuccess(menRanking: MenRankingModel) {
        binding!!.loading.visibility = View.GONE


        if (mType == 1) {
            if (menRanking != null) {
                if (menRanking.t20.men.bat.rank != null) {
                    titles.add("T20")
                    mFragmentList.add(MenRankingView(menRanking.t20.men.bat.rank))
                }

                if (menRanking.odi.men.bat.rank != null) {
                    titles.add("ODI")
                    mFragmentList.add(MenRankingView(menRanking.odi.men.bat.rank))
                }
                if (menRanking.test.men.bat.rank != null) {
                    titles.add("Test")
                    mFragmentList.add(MenRankingView(menRanking.test.men.bat.rank))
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
            if (menRanking != null) {
                if (menRanking.t20.men.bowl.rank != null) {
                    titles.add("T20")
                    mFragmentList.add(MenRankingView(menRanking.t20.men.bowl.rank))
                }

                if (menRanking.odi.men.bowl.rank != null) {
                    titles.add("ODI")
                    mFragmentList.add(MenRankingView(menRanking.odi.men.bowl.rank))
                }
                if (menRanking.test.men.bowl.rank != null) {
                    titles.add("Test")
                    mFragmentList.add(MenRankingView(menRanking.test.men.bowl.rank))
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
            if (menRanking != null) {
                if (menRanking.t20.men.allrounder.rank != null) {
                    titles.add("T20")
                    mFragmentList.add(MenRankingView(menRanking.t20.men.allrounder.rank))
                }

                if (menRanking.odi.men.allrounder.rank != null) {
                    titles.add("ODI")
                    mFragmentList.add(MenRankingView(menRanking.odi.men.allrounder.rank))
                }
                if (menRanking.test.men.allrounder.rank != null) {
                    titles.add("Test")
                    mFragmentList.add(MenRankingView(menRanking.test.men.allrounder.rank))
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

    override fun onSuccessWomen(womenRanking: WomenRankingModel) {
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
