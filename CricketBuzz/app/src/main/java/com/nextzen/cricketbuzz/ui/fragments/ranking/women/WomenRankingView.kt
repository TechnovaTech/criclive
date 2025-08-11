/*
 * Created by Pronab Sen Gupta on 11/24/23, 8:36 PM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/24/23, 8:36 PM
 */
package com.nextzen.cricketbuzz.ui.fragments.ranking.women

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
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
import com.nextzen.cricketbuzz.data.models.ranking.womenRanking.Rank
import com.nextzen.cricketbuzz.databinding.FragmentRankingViewLayoutBinding
import com.nextzen.cricketbuzz.databinding.ItemPlayerRankingCardBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.PlayerProfile.ActivityPlayerProfile

@SuppressLint("NonConstantResourceId")
class WomenRankingView(var rankList: List<Rank>) :
    BaseFragment<FragmentRankingViewLayoutBinding?>() {
    var thisContext: Context? = null

    override fun getViewBinding(
        inflater: LayoutInflater?,
        container: ViewGroup?
    ): FragmentRankingViewLayoutBinding {
        return FragmentRankingViewLayoutBinding.inflate(inflater!!, container, false)
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun initView(view: View) {
        thisContext = context

        val rankingAdapter = WomenRankingAdapter(rankList, thisContext)

        val mLayoutManager: RecyclerView.LayoutManager =
            LinearLayoutManager(requireActivity(), LinearLayoutManager.VERTICAL, false)
        binding!!.rankingRv.layoutManager = mLayoutManager
        binding!!.rankingRv.itemAnimator = DefaultItemAnimator()
        binding!!.rankingRv.adapter = rankingAdapter
        binding!!.rankingRv.setHasFixedSize(true)
        rankingAdapter.notifyDataSetChanged()
    }


    private class WomenRankingAdapter(var responseList: List<Rank>, var context: Context?) :
        RecyclerView.Adapter<WomenRankingAdapter.MyViewHolder>() {
        var status: String? = null

        fun setList(list: List<Rank>) {
            this.responseList = list
        }


        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
            val inflater = LayoutInflater.from(parent.context)
            val binding = ItemPlayerRankingCardBinding.inflate(inflater, parent, false)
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

        class MyViewHolder(private val binding: ItemPlayerRankingCardBinding) :
            RecyclerView.ViewHolder(binding.root) {
            fun bind(context: Context?, response: Rank, position: Int) {
                if (position == 0) {
                    binding.cardItemTop.visibility = View.VISIBLE
                    binding.cardItem.visibility = View.VISIBLE
                } else {
                    binding.cardItemTop.visibility = View.GONE
                    binding.cardItem.visibility = View.VISIBLE
                }

                if (response.position != null) {
                    binding.ranking.text = response.position.toString()
                } else {
                    binding.ranking.text = "-"
                }

                binding.playerTeam.text = response.teamName
                binding.playerName.text = response.playerName
                binding.rankingsRating.text = response.points

                Glide.with(context!!)
                    .load(Constants.mPlayerLogo + response.playerID)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.player_placeholder)
                            .dontAnimate()
                            .error(R.drawable.player_placeholder)
                    )
                    .into(binding.playerImage)

                binding.cardItem.setOnClickListener { view: View? ->
                    val intent = Intent(context, ActivityPlayerProfile::class.java)
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    intent.putExtra("playerId", response.playerID)
                    intent.putExtra("playerName", response.playerName)
                    context.startActivity(intent)
                }
            }
        }
    }
}
