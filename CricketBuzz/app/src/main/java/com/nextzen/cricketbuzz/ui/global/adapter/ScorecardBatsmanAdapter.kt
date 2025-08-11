/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/18/24, 10:39 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/18/24, 10:39 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.global.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.data.models.matchDetails.scorecard.Batting
import com.nextzen.cricketbuzz.databinding.ItemScorecardPlayerListCardBinding
import com.nextzen.cricketbuzz.ui.activity.PlayerProfile.ActivityPlayerProfile


class ScorecardBatsmanAdapter(list: List<Batting>, impact: List<String>, context: Context) :
    RecyclerView.Adapter<ScorecardBatsmanAdapter.MyViewHolder>() {
    private var battingList: List<Batting>
    private var impactList: List<String>
    var thisContext: Context


    init {
        this.battingList = list
        this.impactList = impact
        this.thisContext = context
    }

    fun setList(list: List<Batting>, impact: List<String>) {
        this.battingList = list
        this.impactList = impact
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {

        val inflater = LayoutInflater.from(parent.context)
        val binding: ItemScorecardPlayerListCardBinding = ItemScorecardPlayerListCardBinding.inflate(inflater, parent, false)

        return MyViewHolder(binding)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {

        if (position == 0){
            holder.binding.playerHeader.playerListHeaderParent.visibility = View.VISIBLE
            holder.binding.playerContainer.visibility = View.VISIBLE
        } else {
            holder.binding.playerHeader.playerListHeaderParent.visibility = View.GONE
            holder.binding.playerContainer.visibility = View.VISIBLE
        }

        val batting: Batting = battingList[position]

        val capWK = StringBuilder()

        if (batting.isCaptain) {
            capWK.append("(C)")
        }

        if (impactList.filter { it == batting.playerName }.isNotEmpty()){
            holder.binding.playerBatImpact.visibility = View.VISIBLE
        } else {
            holder.binding.playerBatImpact.visibility = View.GONE
        }


        holder.binding.playerName.text = batting.playerName + " " + capWK
        holder.binding.runsOvers.text = batting.playerMatchRuns
        holder.binding.ballsMaidens.text = batting.playerMatchBalls
        holder.binding.sixesWickets.text = batting.playerMatchSixes
        holder.binding.foursRuns.text = batting.playerMatchFours
        holder.binding.strikerateEconomy.text = batting.playerMatchStrikeRate

        if (batting.playerDismissalInfo == "not out") {
            holder.binding.outstatus.setTextColor(thisContext.resources.getColor(R.color.primary_text))
            holder.binding.playerBatIcon.visibility = View.VISIBLE
        } else if (batting.playerHowOut.equals("Batting")) {
            holder.binding.outstatus.setTextColor(thisContext.resources.getColor(R.color.series_live_status_color))
            holder.binding.playerBatIcon.visibility = View.VISIBLE
        } else {
            holder.binding.outstatus.setTextColor(thisContext.resources.getColor(R.color.primary_text))
            holder.binding.playerBatIcon.visibility = View.GONE
        }

        holder.binding.outstatus.text = batting.playerHowOut

        holder.binding.playerContainer.setOnClickListener {
            val intent = Intent(thisContext, ActivityPlayerProfile::class.java)
            intent.putExtra("playerId", batting.playerID)
            intent.putExtra("playerName", batting.playerName)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            thisContext.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return battingList.size
    }

    class MyViewHolder internal constructor(binding: ItemScorecardPlayerListCardBinding) : RecyclerView.ViewHolder(binding.root) {
        val binding: ItemScorecardPlayerListCardBinding = binding
    }
}
