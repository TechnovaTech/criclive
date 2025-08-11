/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/16/24, 9:27 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/16/24, 9:27 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.match_details.teamSquad

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.appcompat.widget.AppCompatImageView
import androidx.appcompat.widget.AppCompatTextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel.PlayingXI
import com.nextzen.cricketbuzz.databinding.FragmentMatchDetailsPlayingXiBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.PlayerProfile.ActivityPlayerProfile

class FragmentPlayingXI(homePlaying: List<PlayingXI>) :
    BaseFragment<FragmentMatchDetailsPlayingXiBinding?>() {
    var playingXIS: List<PlayingXI> = ArrayList()

    init {
        this.playingXIS = homePlaying
    }

    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): FragmentMatchDetailsPlayingXiBinding? {
        return FragmentMatchDetailsPlayingXiBinding.inflate(inflater!!, container, false)
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun initView(view: View) {
        val bottomSheetSquadsAdapter = BottomSheetSquadsAdapter(
            this.playingXIS, requireContext()
        )
        binding!!.squadsRv.layoutManager =
            LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        binding!!.squadsRv.itemAnimator = DefaultItemAnimator()
        binding!!.squadsRv.adapter = bottomSheetSquadsAdapter
        binding!!.squadsRv.setHasFixedSize(true)
        bottomSheetSquadsAdapter.notifyDataSetChanged()
    }


    private class BottomSheetSquadsAdapter(
        var playingXIS: List<PlayingXI>,
        var thisContext: Context
    ) : RecyclerView.Adapter<BottomSheetSquadsAdapter.MyViewHolder>() {
        fun setList(list: List<PlayingXI>) {
            this.playingXIS = list
        }


        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
            val itemView = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_match_details_squads, parent, false)

            return MyViewHolder(itemView)
        }

        @SuppressLint("SetTextI18n")
        override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
            val homePlayingXI = playingXIS[position]

            Glide.with(thisContext)
                .load(Constants.mPlayerLogo + homePlayingXI.playerID)
                .apply(
                    RequestOptions
                        .placeholderOf(R.drawable.player_placeholder)
                        .dontAnimate()
                        .error(R.drawable.player_placeholder)
                )
                .into(holder.playerImg)

            if (homePlayingXI.captain) {
                holder.playerName.text = homePlayingXI.playerName + " (C)"
            } else {
                holder.playerName.text = homePlayingXI.playerName
            }

            holder.playerRole.text =
                homePlayingXI.playerRole.replace("_".toRegex(), " ").replace("-".toRegex(), " ")

            holder.playerLayout.setOnClickListener { view: View? ->
                val intent = Intent(thisContext, ActivityPlayerProfile::class.java)
                intent.putExtra("playerId", homePlayingXI.playerID)
                intent.putExtra("playerName", homePlayingXI.playerName)
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                thisContext.startActivity(intent)
            }
        }

        override fun getItemCount(): Int {
            return playingXIS.size
        }

        class MyViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val playerImg: AppCompatImageView = view.findViewById(R.id.playerImg)
            val playerName: AppCompatTextView = view.findViewById(R.id.playerName)
            val playerRole: AppCompatTextView = view.findViewById(R.id.playerRole)
            val playerLayout: LinearLayout = view.findViewById(R.id.playerLayout)
            var cardItem: ConstraintLayout? = null
        }
    }
}
