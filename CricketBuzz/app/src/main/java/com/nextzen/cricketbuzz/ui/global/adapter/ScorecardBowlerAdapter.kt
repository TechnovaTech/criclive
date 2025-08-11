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
import com.nextzen.cricketbuzz.data.models.matchDetails.scorecard.Bowling
import com.nextzen.cricketbuzz.databinding.ItemScorecardBolwerListCardBinding
import com.nextzen.cricketbuzz.ui.activity.PlayerProfile.ActivityPlayerProfile


class ScorecardBowlerAdapter(list: List<Bowling>, context: Context) :
    RecyclerView.Adapter<ScorecardBowlerAdapter.MyViewHolder>() {
    private var bowlerList: List<Bowling>
    var thisContext: Context


    init {
        this.bowlerList = list
        this.thisContext = context
    }

    fun setList(list: List<Bowling>) {
        this.bowlerList = list
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {

        val inflater = LayoutInflater.from(parent.context)
        val binding: ItemScorecardBolwerListCardBinding = ItemScorecardBolwerListCardBinding.inflate(inflater, parent, false)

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

        val bowler: Bowling = bowlerList[position]

        val capWK = StringBuilder()

        if (bowler.isCaptain) {
            capWK.append("(C)")
        }

        holder.binding.playerName.text = bowler.playerName + " " + capWK
        holder.binding.runsOvers.text = bowler.playerOversBowled
        holder.binding.ballsMaidens.text = bowler.playerMaidensBowled
        holder.binding.sixesWickets.text = bowler.playerWicketsTaken
        holder.binding.foursRuns.text = bowler.playerRunsConceeded
        holder.binding.strikerateEconomy.text = bowler.playerEconomyRate


        holder.binding.playerContainer.setOnClickListener {
            val intent = Intent(thisContext, ActivityPlayerProfile::class.java)
            intent.putExtra("playerId", bowler.playerID)
            intent.putExtra("playerName", bowler.playerName)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            thisContext.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return bowlerList.size
    }

    class MyViewHolder internal constructor(binding: ItemScorecardBolwerListCardBinding) : RecyclerView.ViewHolder(binding.root) {
        val binding: ItemScorecardBolwerListCardBinding = binding
    }
}
