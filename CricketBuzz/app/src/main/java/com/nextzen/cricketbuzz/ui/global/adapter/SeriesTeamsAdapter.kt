/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */
package com.nextzen.cricketbuzz.ui.global.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nextzen.cricketbuzz.data.models.seriesDetails.team_squads.SquadDatum
import com.nextzen.cricketbuzz.databinding.ItemSeriesTeamSquadsLayoutBinding

class SeriesTeamsAdapter(
    var displayFormats: List<String>,
    var squadData: List<SquadDatum>,
    var thisContext: Context
) : RecyclerView.Adapter<SeriesTeamsAdapter.MyViewHolder?>() {
    fun setList(list: List<String>, dataList: List<SquadDatum>, context: Context) {
        this.displayFormats = list
        this.squadData = dataList
        this.thisContext = context
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding: ItemSeriesTeamSquadsLayoutBinding = ItemSeriesTeamSquadsLayoutBinding.inflate(inflater, parent, false)

        return MyViewHolder(binding)
    }

    @SuppressLint("SetTextI18n", "NotifyDataSetChanged")
    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val response = displayFormats[position]


        if (response.isNotEmpty()) {
            holder.binding.groupName.text = response
        }


        val seriesTeamSquadsAdapter = SeriesTeamSquadsAdapter(squadData, response, thisContext)

        val mLayoutManager: RecyclerView.LayoutManager =
            LinearLayoutManager(thisContext, LinearLayoutManager.VERTICAL, false)
        holder.binding.seriesTeamRv.layoutManager = mLayoutManager
        holder.binding.seriesTeamRv.itemAnimator = DefaultItemAnimator()
        holder.binding.seriesTeamRv.adapter = seriesTeamSquadsAdapter
        holder.binding.seriesTeamRv.setHasFixedSize(false)
        holder.binding.seriesTeamRv.isNestedScrollingEnabled = true

        if (response.isNotEmpty()) {
            seriesTeamSquadsAdapter.setList(squadData, response, thisContext)
            seriesTeamSquadsAdapter.notifyDataSetChanged()
        }
    }

    override fun getItemCount(): Int {
        return displayFormats.size
    }

    class MyViewHolder(binding: ItemSeriesTeamSquadsLayoutBinding) : RecyclerView.ViewHolder(binding.root) {
        val binding: ItemSeriesTeamSquadsLayoutBinding = binding;
    }
}

