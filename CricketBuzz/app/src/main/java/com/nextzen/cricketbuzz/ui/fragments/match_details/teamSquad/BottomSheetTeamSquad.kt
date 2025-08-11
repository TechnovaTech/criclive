/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/16/24, 9:24 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/16/24, 9:24 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.match_details.teamSquad

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.nextzen.cricketbuzz.base.BaseBottomSheetDialogFragment
import com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel.PlayingXI
import com.nextzen.cricketbuzz.databinding.FragmentBottomSheetTeamSquadsBinding
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class BottomSheetTeamSquad : BaseBottomSheetDialogFragment<FragmentBottomSheetTeamSquadsBinding?>() {
    private var titles: Array<String>? = null
    private var homePlayingXIS: ArrayList<PlayingXI>? = ArrayList()
    private var awayPlayingXIS: ArrayList<PlayingXI>? = ArrayList()

    fun newInstance(homePlayingXIS: String?, awayPlayingXIS: String?, homeTeam: String?, awayTeam: String?): BottomSheetTeamSquad {
        val fragment = BottomSheetTeamSquad()
        val args = Bundle()
        args.putString("homePlayingXIS", homePlayingXIS)
        args.putString("awayPlayingXIS", awayPlayingXIS)
        args.putString("homeTeam", homeTeam)
        args.putString("awayTeam", awayTeam)

        fragment.arguments = args
        return fragment
    }

    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): FragmentBottomSheetTeamSquadsBinding {
        return FragmentBottomSheetTeamSquadsBinding.inflate(inflater!!, container, false)
    }

    override fun initView(view: View) {

        if (arguments != null) {
            val json1 = requireArguments().getString("homePlayingXIS")
            val json2 = requireArguments().getString("awayPlayingXIS")
            val gson = Gson()

            val listType1 = object : TypeToken<List<PlayingXI?>?>() {}.type
            val listType2 = object : TypeToken<List<PlayingXI?>?>() {}.type

            homePlayingXIS = gson.fromJson(json1, listType1)
            awayPlayingXIS = gson.fromJson(json2, listType2)

            val homeTeamName = requireArguments().getString("homeTeam")
            val awayTeamName = requireArguments().getString("awayTeam")

            titles = arrayOf(homeTeamName!!.uppercase(), awayTeamName!!.uppercase())


            Log.d("SQUADSS 1 - ", "newInstance: $homeTeamName")
            Log.d("SQUADSS 2 - ", "newInstance: $awayTeamName")
            Log.d("SQUADSS 3 - ", Gson().toJson(homePlayingXIS))
            Log.d("SQUADSS 4 - ", Gson().toJson(awayPlayingXIS))
        }


        binding!!.closeBtn.setOnClickListener { dismissAllowingStateLoss() }

        binding!!.closeLayout.setOnClickListener { dismissAllowingStateLoss() }

        binding!!.squadsVP2.adapter = ViewPagerFragmentAdapter(requireActivity())
        binding!!.squadsVP2.isSaveEnabled = false

        TabLayoutMediator(
            binding!!.squadsTab,
            binding!!.squadsVP2
        ) { tab: TabLayout.Tab, position: Int ->
            tab.setText(
                titles!![position]
            )
        }.attach()
    }


    private inner class ViewPagerFragmentAdapter(fragmentActivity: FragmentActivity) :
        FragmentStateAdapter(fragmentActivity) {
        override fun createFragment(position: Int): Fragment {
            when (position) {
                0 -> return FragmentPlayingXI(homePlayingXIS!!)
                1 -> return FragmentPlayingXI(awayPlayingXIS!!)
            }
            return FragmentPlayingXI(homePlayingXIS!!)
        }

        override fun getItemCount(): Int {
            return titles!!.size
        }
    }
}
