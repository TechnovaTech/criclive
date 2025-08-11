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
import com.nextzen.cricketbuzz.data.models.matchDetails.scorecard.Fow
import com.nextzen.cricketbuzz.databinding.ItemScorecardFowCardBinding
import com.nextzen.cricketbuzz.ui.activity.PlayerProfile.ActivityPlayerProfile


class ScorecardFowAdapter(list: List<Fow>, context: Context) :
    RecyclerView.Adapter<ScorecardFowAdapter.MyViewHolder>() {
    private var fowList: List<Fow>
    var thisContext: Context


    init {
        this.fowList = list
        this.thisContext = context
    }

    fun setList(list: List<Fow>) {
        this.fowList = list
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {

        val inflater = LayoutInflater.from(parent.context)
        val binding: ItemScorecardFowCardBinding = ItemScorecardFowCardBinding.inflate(inflater, parent, false)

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

        if (position == fowList.size - 1) {
            holder.binding.playerListFooter.visibility = View.VISIBLE
        } else {
            holder.binding.playerListFooter.visibility = View.GONE
        }

        val fow: Fow = fowList[position]

        val capWK = StringBuilder()

        if (fow.isCaptain) {
            capWK.append("(C)")
        }

        holder.binding.playerName.text = fow.playerName + " " + capWK
        holder.binding.runsOvers.text = fow.runs
        holder.binding.ballsMaidens.text = fow.overBall


        holder.binding.playerContainer.setOnClickListener {
            val intent = Intent(thisContext, ActivityPlayerProfile::class.java)
            intent.putExtra("playerId", fow.playerID)
            intent.putExtra("playerName", fow.playerName)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            thisContext.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return fowList.size
    }

    class MyViewHolder internal constructor(binding: ItemScorecardFowCardBinding) : RecyclerView.ViewHolder(binding.root) {
        val binding: ItemScorecardFowCardBinding = binding
    }
}
