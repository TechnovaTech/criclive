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
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.nextzen.cricketbuzz.data.models.matchDetails.scorecard.NextBatsman
import com.nextzen.cricketbuzz.databinding.ItemScorecardYetToBatCardBinding
import com.nextzen.cricketbuzz.ui.activity.PlayerProfile.ActivityPlayerProfile


class ScorecardNextBatsmanAdapter(list: List<NextBatsman>, context: Context) :
    RecyclerView.Adapter<ScorecardNextBatsmanAdapter.MyViewHolder>() {
    private var nextBatsmanList: List<NextBatsman>
    var thisContext: Context


    init {
        this.nextBatsmanList = list
        this.thisContext = context
    }

    fun setList(list: List<NextBatsman>) {
        this.nextBatsmanList = list
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {

        val inflater = LayoutInflater.from(parent.context)
        val binding: ItemScorecardYetToBatCardBinding = ItemScorecardYetToBatCardBinding.inflate(inflater, parent, false)

        return MyViewHolder(binding)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {

        val batsman: NextBatsman = nextBatsmanList[position]

        holder.binding.scorecardPlayerName.text = batsman.playerName
        holder.binding.scorecardPlayerAvg.text = "Avg: ${batsman.playerMatchAvg}"
        holder.binding.scorecardPlayerSr.text = "SR: ${batsman.playerMatchStrikeRate}"


        holder.binding.playerContainer.setOnClickListener {
            val intent = Intent(thisContext, ActivityPlayerProfile::class.java)
            intent.putExtra("playerId", batsman.playerID)
            intent.putExtra("playerName", batsman.playerName)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            thisContext.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return nextBatsmanList.size
    }

    class MyViewHolder internal constructor(binding: ItemScorecardYetToBatCardBinding) : RecyclerView.ViewHolder(binding.root) {
        val binding: ItemScorecardYetToBatCardBinding = binding
    }
}
