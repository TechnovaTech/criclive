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
import com.nextzen.cricketbuzz.data.models.seriesDetails.point_tables.PointTableModel
import com.nextzen.cricketbuzz.data.models.seriesDetails.point_tables.Team
import com.nextzen.cricketbuzz.databinding.ItemSeriesPointTableLayoutBinding

class SeriesPointTableAdapter(var responseList: List<PointTableModel>, var thisContext: Context) :
    RecyclerView.Adapter<SeriesPointTableAdapter.MyViewHolder>() {
    var teamsList: MutableList<Team> = ArrayList()


    fun setList(list: List<PointTableModel>) {
        this.responseList = list
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {

        val inflater = LayoutInflater.from(parent.context)
        val binding: ItemSeriesPointTableLayoutBinding = ItemSeriesPointTableLayoutBinding.inflate(inflater, parent, false)
        return MyViewHolder(binding)
    }

    @SuppressLint("SetTextI18n", "NotifyDataSetChanged")
    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val response = responseList[position]

        holder.binding.groupName.text = response.name
        val seriesPointTableTeamAdapter = SeriesPointTableTeamAdapter(teamsList, thisContext)


        val mLayoutManager: RecyclerView.LayoutManager =
            LinearLayoutManager(thisContext, LinearLayoutManager.VERTICAL, false)
        holder.binding.seriesPointTableRv.layoutManager = mLayoutManager
        holder.binding.seriesPointTableRv.itemAnimator = DefaultItemAnimator()
        holder.binding.seriesPointTableRv.adapter = seriesPointTableTeamAdapter
        holder.binding.seriesPointTableRv.setHasFixedSize(false)
        holder.binding.seriesPointTableRv.isNestedScrollingEnabled = true

        if (response.teams.isNotEmpty() && response.teams != null) {
            teamsList.addAll(response.teams)
            seriesPointTableTeamAdapter.setList(response.teams)
            seriesPointTableTeamAdapter.notifyDataSetChanged()
        }
    }

    override fun getItemCount(): Int {
        return responseList.size
    }
    class MyViewHolder internal constructor(binding: ItemSeriesPointTableLayoutBinding) : RecyclerView.ViewHolder(binding.root) {
        val binding: ItemSeriesPointTableLayoutBinding = binding
    }

}

