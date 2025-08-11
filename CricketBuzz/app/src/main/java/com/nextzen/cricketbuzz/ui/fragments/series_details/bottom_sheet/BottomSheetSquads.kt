/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/9/24, 6:24 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/9/24, 6:24 PM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.series_details.bottom_sheet

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatTextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.base.BaseBottomSheetDialogFragment
import com.nextzen.cricketbuzz.data.models.seriesDetails.team_squads.PlayersArray
import com.nextzen.cricketbuzz.databinding.FragmentBottomSheetTeamSquadBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.PlayerProfile.ActivityPlayerProfile
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import de.hdodenhof.circleimageview.CircleImageView

class BottomSheetSquads : BaseBottomSheetDialogFragment<FragmentBottomSheetTeamSquadBinding?>() {
    private var playersArrays: ArrayList<PlayersArray>? = ArrayList()
    private var batsmanArrays: MutableList<PlayersArray> = ArrayList()
    private var allRounderArrays: MutableList<PlayersArray> = ArrayList()
    private var bowlerArrays: MutableList<PlayersArray> = ArrayList()
    private var keeperArrays: MutableList<PlayersArray> = ArrayList()
    private var totalCount: List<String> = mutableListOf("Batsman", "Keeper", "All Rounder", "Bowler")
    private var adapter: BottomSheetSquadsAdapter? = null

    fun newInstance(someArg: String?, teamName: String?, teamId: String?): BottomSheetSquads {
        val fragment = BottomSheetSquads()
        val args = Bundle()
        args.putString("playersArrays", someArg)
        args.putString("teamName", teamName)
        args.putString("teamId", teamId)
        fragment.arguments = args
        return fragment
    }


    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): FragmentBottomSheetTeamSquadBinding {
        return FragmentBottomSheetTeamSquadBinding.inflate(inflater!!, container, false)
    }
    @SuppressLint("NotifyDataSetChanged")
    override fun initView(view: View) {
        if (arguments != null) {
            val json = requireArguments().getString("playersArrays")
            val gson = Gson()
            val listType = object : TypeToken<List<PlayersArray?>?>() {}.type
            playersArrays = gson.fromJson(json, listType)

            binding!!.teamNameTv.text = requireArguments().getString("teamName")

            Glide.with(this)
                .load(Constants.mTeamLogo + requireArguments().getString("teamId"))
                .apply(
                    RequestOptions
                        .placeholderOf(R.drawable.placeholder)
                        .dontAnimate()
                        .error(R.drawable.placeholder)
                )
                .into(binding!!.teamImageIv)
        }

        binding!!.closeBtn.setOnClickListener { dismissAllowingStateLoss() }

        if (playersArrays != null) {
            for (i in playersArrays!!.indices) {
                if (playersArrays!![i].playerRole == "BATSMAN") {
                    batsmanArrays.add(playersArrays!![i])
                }
                if (playersArrays!![i].playerRole == "ALL_ROUNDER") {
                    allRounderArrays.add(playersArrays!![i])
                }
                if (playersArrays!![i].playerRole == "KEEPER") {
                    keeperArrays.add(playersArrays!![i])
                }
                if (playersArrays!![i].playerRole == "BOWLER") {
                    bowlerArrays.add(playersArrays!![i])
                }
            }
        }

        adapter = BottomSheetSquadsAdapter(
            totalCount,
            batsmanArrays,
            allRounderArrays,
            bowlerArrays,
            keeperArrays,
            requireContext()
        )

        val mLayoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        binding!!.squadsRv.layoutManager = mLayoutManager
        binding!!.squadsRv.itemAnimator = DefaultItemAnimator()
        binding!!.squadsRv.adapter = adapter
        binding!!.squadsRv.setHasFixedSize(true)
        binding!!.squadsRv.isSaveEnabled = false
        binding!!.squadsRv.isNestedScrollingEnabled = true

        adapter!!.setList(totalCount)
        adapter!!.notifyDataSetChanged()
    }

    class BottomSheetSquadsAdapter(
        private var playingXIS: List<String>, batsman: List<PlayersArray>, allRounder: List<PlayersArray>,
        bowler: List<PlayersArray>, keeper: List<PlayersArray>, context: Context
    ) : RecyclerView.Adapter<BottomSheetSquadsAdapter.MyViewHolder>() {
        private var batsmanArrays: List<PlayersArray> = ArrayList()
        private var allRounderArrays: List<PlayersArray> = ArrayList()
        private var bowlerArrays: List<PlayersArray> = ArrayList()
        private var keeperArrays: List<PlayersArray> = ArrayList()
        var thisContext: Context

        init {
            this.batsmanArrays = batsman
            this.allRounderArrays = allRounder
            this.bowlerArrays = bowler
            this.keeperArrays = keeper
            this.thisContext = context
        }

        fun setList(list: List<String>) {
            this.playingXIS = list
        }


        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
            val itemView = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_squad_group_player_layout, parent, false)

            return MyViewHolder(itemView)
        }

        @SuppressLint("SetTextI18n", "NotifyDataSetChanged")
        override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
            val playersArray = playingXIS[position]

            holder.squad_team_title_tv.text = playersArray

            val gridLayoutManager = GridLayoutManager(thisContext, 2)
            holder.squad_team_recycler_view.layoutManager = gridLayoutManager
            holder.squad_team_recycler_view.itemAnimator = DefaultItemAnimator()

            if (playersArray == "Batsman") {
                val customAdapter = SquadsAdapter(batsmanArrays, thisContext)
                holder.squad_team_recycler_view.adapter = customAdapter
                customAdapter.notifyDataSetChanged()
            } else if (playersArray == "Keeper") {
                val customAdapter = SquadsAdapter(keeperArrays, thisContext)
                holder.squad_team_recycler_view.adapter = customAdapter
                customAdapter.notifyDataSetChanged()
            } else if (playersArray == "All Rounder") {
                val customAdapter = SquadsAdapter(allRounderArrays, thisContext)
                holder.squad_team_recycler_view.adapter = customAdapter
                customAdapter.notifyDataSetChanged()
            } else if (playersArray == "Bowler") {
                val customAdapter = SquadsAdapter(bowlerArrays, thisContext)
                holder.squad_team_recycler_view.adapter = customAdapter
                customAdapter.notifyDataSetChanged()
            }
        }

        override fun getItemCount(): Int {
            return playingXIS.size
        }

        class MyViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val squad_team_title_tv: AppCompatTextView = view.findViewById(R.id.squad_team_title_tv)
            val squad_team_recycler_view: RecyclerView =
                view.findViewById(R.id.squad_team_recycler_view)
        }
    }

    class SquadsAdapter(var playingXIS: List<PlayersArray>, var thisContext: Context) :
        RecyclerView.Adapter<SquadsAdapter.MyViewHolder>() {
        fun setList(list: List<PlayersArray>) {
            this.playingXIS = list
        }


        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
            val itemView = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_squad_player_view_card, parent, false)

            return MyViewHolder(itemView)
        }

        @SuppressLint("SetTextI18n")
        override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
            val playersArray = playingXIS[position]

            if (playersArray.iscap) {
                holder.playerName.text = playersArray.playerName + " (C)"
            } else {
                holder.playerName.text = playersArray.playerName
            }

            holder.playerRole.text = playersArray.playerRole.replace("_", " ")

            Glide.with(thisContext)
                .load(Constants.mPlayerLogo + playersArray.playerID)
                .apply(
                    RequestOptions
                        .placeholderOf(R.drawable.player_placeholder)
                        .dontAnimate()
                        .error(R.drawable.player_placeholder)
                )
                .into(holder.playerImage)

            holder.cardItem.setOnClickListener {
                val intent = Intent(thisContext, ActivityPlayerProfile::class.java)
                intent.putExtra("playerId", playersArray.playerID)
                intent.putExtra("playerName", playersArray.playerName)
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                thisContext.startActivity(intent)
            }
        }

        override fun getItemCount(): Int {
            return playingXIS.size
        }

        class MyViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val playerImage: CircleImageView = view.findViewById(R.id.squad_player_iv)
            val playerName: AppCompatTextView = view.findViewById(R.id.squad_player_name_tv)
            val playerRole: AppCompatTextView = view.findViewById(R.id.squad_player_role_tv)
            val cardItem: ConstraintLayout = view.findViewById(R.id.card_item)
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
    }
}


