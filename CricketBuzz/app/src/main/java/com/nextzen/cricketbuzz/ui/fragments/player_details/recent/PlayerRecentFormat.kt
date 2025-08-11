/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/13/24, 3:21 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/13/24, 3:21 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.player_details.recent

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.models.player.recentModel.Matches
import com.nextzen.cricketbuzz.databinding.FragmentPlayerRecentFormatViewBinding
import com.nextzen.cricketbuzz.databinding.ItemPlayerRecentMatchesCardBinding

class PlayerRecentFormat(responseList: List<Matches>) :
    BaseFragment<FragmentPlayerRecentFormatViewBinding?>() {
    var playerRecentAdapter: PlayerRecentAdapter? = null

    var responseList: List<Matches> = ArrayList()

    init {
        this.responseList = responseList
    }
    override fun getViewBinding(
        inflater: LayoutInflater?,
        container: ViewGroup?
    ): FragmentPlayerRecentFormatViewBinding {
        return FragmentPlayerRecentFormatViewBinding.inflate(inflater!!, container, false)
    }


    @SuppressLint("NotifyDataSetChanged")
    override fun initView(view: View) {
        playerRecentAdapter = PlayerRecentAdapter(responseList, context)

        val mLayoutManager: RecyclerView.LayoutManager =
            LinearLayoutManager(requireActivity(), LinearLayoutManager.VERTICAL, false)
        binding!!.playerRecentRv.layoutManager = mLayoutManager
        binding!!.playerRecentRv.itemAnimator = DefaultItemAnimator()
        binding!!.playerRecentRv.adapter = playerRecentAdapter
        binding!!.playerRecentRv.setHasFixedSize(true)
        playerRecentAdapter!!.notifyDataSetChanged()
    }


    class PlayerRecentAdapter(var responseList: List<Matches>, var context: Context?) :
        RecyclerView.Adapter<PlayerRecentAdapter.MyViewHolder>() {
        var status: String? = null

        fun setList(list: List<Matches>) {
            this.responseList = list
        }


        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
            val inflater = LayoutInflater.from(parent.context)
            val binding = ItemPlayerRecentMatchesCardBinding.inflate(inflater, parent, false)
            return MyViewHolder(binding)
        }

        @SuppressLint("SetTextI18n", "UseCompatLoadingForDrawables")
        override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
            val response = responseList[position]
            holder.bind(context, response, position)
        }

        override fun getItemCount(): Int {
            return responseList.size
        }

        class MyViewHolder(private val binding: ItemPlayerRecentMatchesCardBinding) :
            RecyclerView.ViewHolder(binding.root) {
            fun bind(context: Context?, response: Matches, position: Int) {
                if (position == 0) {
                    binding.cardItemTop.visibility = View.VISIBLE
                    binding.cardItem.visibility = View.VISIBLE
                } else {
                    binding.cardItemTop.visibility = View.GONE
                    binding.cardItem.visibility = View.VISIBLE
                }

                binding.opposition.text = response.opposition
                binding.battingStats.text = response.battingStats.replace(" & ", "\n")
                binding.bowlingStats.text = response.bowlingStats.replace(" & ", "\n")

                if (response.matchDate.isNotEmpty() && response.matchDate != null) {
                    val startDate = response.matchDate.toLong() - 19800000
                    binding.matchDate.text = convertDate(startDate.toString(), "dd LLL")
                } else {
                    binding.matchDate.text = "TBA"
                }
                /*    binding.cardItem.setOnClickListener(view -> {
                    Intent intent = new Intent(context, MatchDetailsActivity.class);
                    intent.putExtra("matchID", response.getMatchID());
                    intent.putExtra("status", "completed");
                    intent.putExtra("toolbarTitle", response.getOpposition());
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                });*/
            }
        }
    }
}
