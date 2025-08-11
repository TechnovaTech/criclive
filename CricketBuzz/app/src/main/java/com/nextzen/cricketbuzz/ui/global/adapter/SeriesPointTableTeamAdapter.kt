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
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.data.models.seriesDetails.point_tables.Team
import com.nextzen.cricketbuzz.databinding.ItemSeriesPointsTableCardBinding
import com.nextzen.cricketbuzz.shared.Constants

class SeriesPointTableTeamAdapter(var teamsList: List<Team>, var thisContext: Context) :
    RecyclerView.Adapter<SeriesPointTableTeamAdapter.MyViewHolder?>() {
    fun setList(list: List<Team>) {
        this.teamsList = list
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding: ItemSeriesPointsTableCardBinding = ItemSeriesPointsTableCardBinding.inflate(inflater, parent, false)

        return MyViewHolder(binding)
    }

    @SuppressLint("SetTextI18n", "NotifyDataSetChanged")
    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val response = teamsList[position]

        if (response.isQualified) {
            holder.binding.layoutQualified.visibility = View.VISIBLE
        } else {
            holder.binding.layoutQualified.visibility = View.GONE
        }

        holder.binding.teamName.text = response.teamShortName

        //   holder.pos.setText(String.valueOf(response.getPos()));
        Glide.with(thisContext)
            .load(Constants.mTeamLogo + response.teamID)
            .apply(
                RequestOptions
                    .placeholderOf(R.drawable.placeholder)
                    .dontAnimate()
                    .error(R.drawable.placeholder)
            )
            .into(holder.binding.teamFlag)

        holder.binding.played.text = response.all
        holder.binding.wins.text = response.wins
        holder.binding.loss.text = response.lost
        holder.binding.points.text = response.points
        holder.binding.noResults.text = response.noResult
        holder.binding.nrr.text = response.nrr
    }

    override fun getItemCount(): Int {
        return teamsList.size
    }

    class MyViewHolder internal constructor(binding: ItemSeriesPointsTableCardBinding) : RecyclerView.ViewHolder(binding.root) {

        var binding: ItemSeriesPointsTableCardBinding = binding

    }
}

