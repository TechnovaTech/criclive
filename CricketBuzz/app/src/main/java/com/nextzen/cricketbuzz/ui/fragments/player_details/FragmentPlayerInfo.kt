/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/13/24, 1:01 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/13/24, 1:01 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.player_details

import android.annotation.SuppressLint
import android.content.Context
import android.text.Html
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.local.SharedHelper.getNightMode
import com.nextzen.cricketbuzz.data.models.playerModel.PlayerModel
import com.nextzen.cricketbuzz.data.models.playerModel.Team
import com.nextzen.cricketbuzz.databinding.FragmentPlayerInfoBinding
import com.nextzen.cricketbuzz.databinding.ItemPlayerInfoTeamCardBinding
import com.nextzen.cricketbuzz.shared.Constants
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class FragmentPlayerInfo(playerModel: PlayerModel?) : BaseFragment<FragmentPlayerInfoBinding?>() {
    var playerModel: PlayerModel? = null

    init {
        this.playerModel = playerModel
    }

    override fun getViewBinding(
        inflater: LayoutInflater?,
        container: ViewGroup?
    ): FragmentPlayerInfoBinding {
        return FragmentPlayerInfoBinding.inflate(inflater!!, container, false)
    }
    @SuppressLint("NotifyDataSetChanged")
    override fun initView(view: View) {
        binding!!.playerRole.text = playerModel!!.role
        binding!!.playerBattingStyle.text = playerModel!!.battingStyle
        binding!!.playerBowlingStyle.text = playerModel!!.bowlingStyle

        binding!!.playerFullName.text = playerModel!!.fullName
        binding!!.playerBirthPlace.text = playerModel!!.birthPlace

        if (playerModel!!.dob != null) {
            val outputFormatDate: DateFormat = SimpleDateFormat("dd LLLL yyyy", Locale.ENGLISH)
            val inputFormat: DateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH)

            var dateInput: Date? = null
            try {
                dateInput = inputFormat.parse(playerModel!!.dob)
            } catch (e: ParseException) {
                throw RuntimeException(e)
            }
            if (dateInput != null) {
                binding!!.playerDateOfBirth.text = outputFormatDate.format(dateInput)
            }
        }

        binding!!.playerIntTeam.text = playerModel!!.intlTeam

        if (playerModel!!.description != null) {
            binding!!.playerDescription.text = Html.fromHtml(playerModel!!.description)
        }

        if (playerModel!!.teams != null && !playerModel!!.teams.isEmpty()) {
            binding!!.playerTeamsLayout.visibility = View.VISIBLE
            binding!!.aboutPlayerTeams.visibility = View.VISIBLE
            binding!!.playerTeamsRv.visibility = View.VISIBLE

            val gridLayoutManager =
                GridLayoutManager(context, 3, LinearLayoutManager.HORIZONTAL, false)
            binding!!.playerTeamsRv.layoutManager = gridLayoutManager
            binding!!.playerTeamsRv.itemAnimator = DefaultItemAnimator()
            val customAdapter = PlayerTeamsAdapter(playerModel!!.teams, context)
            binding!!.playerTeamsRv.adapter = customAdapter
            customAdapter.notifyDataSetChanged()
        }
    }


    private class PlayerTeamsAdapter(list: List<Team>, context: Context?) :
        RecyclerView.Adapter<PlayerTeamsAdapter.MyViewHolder>() {
        var teamsList: List<Team> = ArrayList()
        var thisContext: Context?


        init {
            this.teamsList = list
            this.thisContext = context
        }

        fun setList(list: List<Team>) {
            this.teamsList = list
        }


        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
            val inflater = LayoutInflater.from(parent.context)
            val binding = ItemPlayerInfoTeamCardBinding.inflate(inflater, parent, false)
            return MyViewHolder(binding)
        }

        @SuppressLint("SetTextI18n", "NotifyDataSetChanged")
        override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
            val response = teamsList[position]
            holder.bind(thisContext, response)
        }

        override fun getItemCount(): Int {
            return teamsList.size
        }

        class MyViewHolder(private val binding: ItemPlayerInfoTeamCardBinding) :
            RecyclerView.ViewHolder(binding.root) {
            fun bind(context: Context?, team: Team) {
                if (getNightMode(context!!) == 1) {
                    binding.teamBackground.alpha = 0.4f
                } else {
                    binding.teamBackground.alpha = 1f
                }

                binding.teamName.text = team.teamName

                Glide.with(context)
                    .load(Constants.mTeamLogo + team.teamId)
                    .apply(
                        RequestOptions()
                            .placeholder(R.drawable.placeholder)
                            .error(R.drawable.placeholder)
                            .dontAnimate()
                    )
                    .into(binding.teamFlag)
            }
        }
    }
}
