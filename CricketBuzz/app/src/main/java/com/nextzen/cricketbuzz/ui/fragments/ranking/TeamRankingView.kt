/*
 * Created by Pronab Sen Gupta on 11/24/23, 8:36 PM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/24/23, 8:36 PM
 */
package com.nextzen.cricketbuzz.ui.fragments.ranking

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.models.ranking.teamRanking.Rank
import com.nextzen.cricketbuzz.data.models.ranking.teamRanking.Team
import com.nextzen.cricketbuzz.databinding.FragmentRankingViewLayoutBinding
import com.nextzen.cricketbuzz.databinding.ItemTeamRankingCardBinding
import com.nextzen.cricketbuzz.shared.Constants

@SuppressLint("NonConstantResourceId")
class TeamRankingView(private var teamRank: Team) : BaseFragment<FragmentRankingViewLayoutBinding?>() {
    private var teamRankingAdapter: TeamRankingAdapter? = null
    var thisContext: Context? = null


    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): FragmentRankingViewLayoutBinding {
        return FragmentRankingViewLayoutBinding.inflate(inflater!!, container, false)
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun initView(view: View) {
        thisContext = context

        teamRankingAdapter = TeamRankingAdapter(teamRank.rank, thisContext)

        val mLayoutManager: RecyclerView.LayoutManager =
            LinearLayoutManager(requireActivity(), LinearLayoutManager.VERTICAL, false)
        binding!!.rankingRv.layoutManager = mLayoutManager
        binding!!.rankingRv.itemAnimator = DefaultItemAnimator()
        binding!!.rankingRv.adapter = teamRankingAdapter
        binding!!.rankingRv.setHasFixedSize(true)
        teamRankingAdapter!!.notifyDataSetChanged()
    }


    class TeamRankingAdapter(var responseList: List<Rank>, var context: Context?) :
        RecyclerView.Adapter<TeamRankingAdapter.MyViewHolder>() {
        var status: String? = null

        fun setList(list: List<Rank>) {
            this.responseList = list
        }


        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
            val inflater = LayoutInflater.from(parent.context)
            val binding = ItemTeamRankingCardBinding.inflate(inflater, parent, false)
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

        class MyViewHolder(private val binding: ItemTeamRankingCardBinding) :
            RecyclerView.ViewHolder(binding.root) {
            fun bind(context: Context?, response: Rank, position: Int) {
                if (position == 0) {
                    binding.cardItemTop.visibility = View.VISIBLE
                    binding.cardItem.visibility = View.VISIBLE
                } else {
                    binding.cardItemTop.visibility = View.GONE
                    binding.cardItem.visibility = View.VISIBLE
                }

                if (response.position != null && !response.position.isEmpty()) {
                    binding.ranking.text = response.position
                } else {
                    binding.ranking.text = "-"
                }

                binding.teamName.text = response.teamName
                binding.rankingsRating.text = response.rating

                Glide.with(context!!)
                    .load(Constants.mTeamLogo + response.teamID)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.placeholder)
                            .dontAnimate()
                            .error(R.drawable.placeholder)
                    )
                    .into(binding.teamImage)

                /*
        holder.cardItem.setOnClickListener(view -> {
            Intent intent = new Intent(context, PlayerProfileActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            intent.putExtra("playerId", response.getPlayerID());
            intent.putExtra("playerName", response.getPlayerName());
            context.startActivity(intent);
        });*/
            }
        }
    }
}
