/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/9/24, 5:04 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/9/24, 5:04 PM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.series_details

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.models.seriesDetails.team_squads.TeamSquadModel
import com.nextzen.cricketbuzz.databinding.FragmentSeriesTeamSquadBinding
import com.nextzen.cricketbuzz.ui.global.adapter.SeriesTeamsAdapter

class SeriesTeamSquadFragment : BaseFragment<FragmentSeriesTeamSquadBinding?>() {

    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): FragmentSeriesTeamSquadBinding {
        return FragmentSeriesTeamSquadBinding.inflate(inflater!!, container, false)
    }

    var adapter: SeriesTeamsAdapter? = null

    override fun initView(view: View) {
        adapter = SeriesTeamsAdapter(ArrayList(), ArrayList(), requireContext())

        binding!!.loading.visibility = View.VISIBLE
        binding!!.seriesTeamSquadRv.visibility = View.GONE
        val mLayoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        binding!!.seriesTeamSquadRv.layoutManager = mLayoutManager
        binding!!.seriesTeamSquadRv.itemAnimator = DefaultItemAnimator()
        binding!!.seriesTeamSquadRv.adapter = adapter
        binding!!.seriesTeamSquadRv.setHasFixedSize(true)
        binding!!.seriesTeamSquadRv.isSaveEnabled = false
        binding!!.seriesTeamSquadRv.isNestedScrollingEnabled = true
    }

    @SuppressLint("NotifyDataSetChanged")
    fun setPointTable(teamSquad: TeamSquadModel?) {
        binding!!.loading.visibility = View.GONE
        if (teamSquad != null) {
            adapter!!.setList(teamSquad.displayFormats, teamSquad.squadData, requireContext())
            adapter!!.notifyDataSetChanged()
            binding!!.seriesTeamSquadRv.visibility = View.VISIBLE
        } else {
            binding!!.noData.noDataFound.visibility = View.VISIBLE
            binding!!.seriesTeamSquadRv.visibility = View.GONE
        }
    }
}
