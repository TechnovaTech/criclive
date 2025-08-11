/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/18/24, 9:36 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/18/24, 9:36 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.fragments.match_details

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.data.models.matchDetails.scorecard.Batting
import com.nextzen.cricketbuzz.data.models.matchDetails.scorecard.ScorecardModel
import com.nextzen.cricketbuzz.databinding.FragmentMatchScorecardBinding
import com.nextzen.cricketbuzz.databinding.FragmentScorecardItemCardBinding
import com.nextzen.cricketbuzz.databinding.ItemScorecardTeamTabCardBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.global.adapter.ScorecardBatsmanAdapter
import com.nextzen.cricketbuzz.ui.global.adapter.ScorecardBowlerAdapter
import com.nextzen.cricketbuzz.ui.global.adapter.ScorecardFowAdapter
import com.nextzen.cricketbuzz.ui.global.adapter.ScorecardNextBatsmanAdapter

class FragmentMatchScorecard: BaseFragment<FragmentMatchScorecardBinding>() {

    private var teamAdapter: TeamAdapter? = null
    private var scorecardAdapter: ScorecardAdapter? = null
    private var isInitialLoad = true
    var responseList: List<ScorecardModel> = ArrayList<ScorecardModel>()

    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): FragmentMatchScorecardBinding {
      return FragmentMatchScorecardBinding.inflate(inflater!!, container, false)
    }

    override fun initView(view: View?) {
        //loading.setVisibility(View.VISIBLE);

        val layoutManager: RecyclerView.LayoutManager = LinearLayoutManager(requireContext())
        binding.teamNamesTabRecycler.setLayoutManager(layoutManager)
        binding.teamNamesTabRecycler.setHasFixedSize(true)
        val horizontalLayout = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.teamNamesTabRecycler.setLayoutManager(horizontalLayout)
        binding.teamNamesTabRecycler.isNestedScrollingEnabled = true

        teamAdapter = TeamAdapter(responseList, requireContext()) { response: ScorecardModel? ->
            scorecardAdapter = ScorecardAdapter(response!!, requireContext())
            binding.scorecardViewPager.setAdapter(scorecardAdapter)
        }
        binding.teamNamesTabRecycler.setAdapter(teamAdapter)
        binding.teamNamesTabRecycler.addOnScrollListener(OnScrollListener())
    }

    @SuppressLint("NotifyDataSetChanged")
    fun setScorecard(list: List<ScorecardModel>){

        if (teamAdapter == null) {
            teamAdapter = TeamAdapter(responseList, requireContext()) { response: ScorecardModel? ->
                scorecardAdapter = ScorecardAdapter(response!!, requireContext())
                binding.scorecardViewPager.setAdapter(scorecardAdapter)
            }
            binding.teamNamesTabRecycler.setAdapter(teamAdapter)
        } else {
            teamAdapter!!.setList(list)
        }

        //    teamAdapter.setList(scoreboard.getResponse());
        teamAdapter!!.notifyDataSetChanged()
        if (isInitialLoad) {
            binding.teamNamesTabRecycler.post {
                teamAdapter!!.clickLastItem()
                isInitialLoad = false
            }
            binding.teamNamesTabRecycler.addOnScrollListener(OnScrollListener())
            binding.teamNamesTabRecycler.scrollToPosition(responseList.size - 1)
        }
    }

    inner class OnScrollListener : RecyclerView.OnScrollListener() {
        override fun onScrollStateChanged(recyclerView: RecyclerView, i4: Int) {
            super.onScrollStateChanged(recyclerView, i4)
            binding.teamNamesTabRecycler.removeOnScrollListener(this)
        }
    }

    class TeamAdapter(list: List<ScorecardModel>, context: Context, listener: OnItemClickListener) :
        RecyclerView.Adapter<TeamAdapter.MyViewHolder>() {
        var responseList: List<ScorecardModel>
        var thisContext: Context
        private val listener: OnItemClickListener

        fun interface OnItemClickListener {
            fun onItemClick(response: ScorecardModel?)
        }

        init {
            this.responseList = list
            this.thisContext = context
            this.listener = listener
        }

        fun setList(list: List<ScorecardModel>) {
            this.responseList = list
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
            val inflater = LayoutInflater.from(parent.context)
            var binding: ItemScorecardTeamTabCardBinding = ItemScorecardTeamTabCardBinding.inflate(inflater, parent, false)
            return MyViewHolder(binding)
        }

        fun clickLastItem() {
            val lastPosition = itemCount - 1
            if (lastPosition >= 0) {
                selectedPosition = lastPosition
                notifyItemChanged(selectedPosition)
                listener.onItemClick(responseList[selectedPosition])
            }
        }

        @SuppressLint("SetTextI18n", "UseCompatLoadingForDrawables", "NotifyDataSetChanged")
        override fun onBindViewHolder(holder: MyViewHolder, @SuppressLint("RecyclerView") position: Int) {
            val response: ScorecardModel = responseList[position]
            holder.bind(response, position, thisContext)
            //  holder.itemView.setOnClickListener(v -> listener.onItemClick(response));
            holder.itemView.setOnClickListener { v: View? ->
                val previousPosition = selectedPosition
                selectedPosition = position
                notifyItemChanged(previousPosition)
                notifyItemChanged(selectedPosition)
                listener.onItemClick(response)
            }
        }

        override fun getItemCount(): Int {
            return responseList.size
        }

        class MyViewHolder internal constructor(binding: ItemScorecardTeamTabCardBinding) : RecyclerView.ViewHolder(binding.root) {
            val binding: ItemScorecardTeamTabCardBinding = binding

            @SuppressLint("SetTextI18n", "NotifyDataSetChanged", "UseCompatLoadingForDrawables")
            fun bind(response: ScorecardModel, position: Int, thisContext: Context) {
                if (position == selectedPosition) {
                    binding.elementScorecardTeamContainer.background = ContextCompat.getDrawable(binding.elementScorecardTeamContainer.context, R.drawable.tab_bg_selected_fill)
                } else {
                    binding.elementScorecardTeamContainer.background = ContextCompat.getDrawable(binding.elementScorecardTeamContainer.context, R.drawable.tab_bg_unselected)
                }
                binding.elementScorecardTeamName.text = (response.battingTeamShortName + " - " + response.total.runsScored).toString() + "/" + response.total.wickets
            }
        }

        companion object {
            private var selectedPosition = RecyclerView.NO_POSITION // Initialize with no selection
        }
    }


    class ScorecardAdapter(scorecard: ScorecardModel, context: Context) : RecyclerView.Adapter<ScorecardAdapter.ViewHolder>() {
        private val scorecard: ScorecardModel = scorecard
        var thisContext: Context = context

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val inflater = LayoutInflater.from(parent.context)
            var binding: FragmentScorecardItemCardBinding = FragmentScorecardItemCardBinding.inflate(inflater, parent, false)

            return ViewHolder(binding)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            holder.bind(scorecard, thisContext)
        }

        override fun getItemCount(): Int {
            return 1
        }

        class ViewHolder(binding: FragmentScorecardItemCardBinding) : RecyclerView.ViewHolder(binding.root) {
            val binding: FragmentScorecardItemCardBinding = binding

            @SuppressLint("SetTextI18n", "NotifyDataSetChanged", "UseCompatLoadingForDrawables")
            internal fun bind(response: ScorecardModel, thisContext: Context) {

                if (SharedHelper.getKey(thisContext, Constants.adsNetworkType, "Facebook") == "AdMob") {
                    binding.adMobNativeAdsBanner.visibility = View.VISIBLE
                    binding.nativeAdsBanner.visibility = View.GONE
                    binding.adMobNativeAdsBanner.loadNativeAd(Constants.HOME_NATIVE_BANNER_AD_ID)
                } else {
                    binding.adMobNativeAdsBanner.visibility = View.GONE
                    binding.nativeAdsBanner.visibility = View.VISIBLE
                    binding.nativeAdsBanner.loadNativeBannerAd(Constants.HOME_NATIVE_BANNER_AD_ID)
                }


                if (response.extras != null) {
                    binding.extraValue.text = response.extras.totalExtras
                    binding.extraTypes.text = ((((("(" + response.extras.byes).toString() + "B, " + response.extras.legByes).toString() + "LB, " + response.extras.wides).toString() + "WD, " + response.extras.noBalls).toString() + "NB, " + response.extras.penalties).toString() + "P)"
                }

                if (response.batting != null && response.batting.isNotEmpty()) {
                    val battingList: MutableList<Batting> = java.util.ArrayList<Batting>()

                    val batsmanAdapter = ScorecardBatsmanAdapter(battingList,response.impactPlayer, thisContext)
                    binding.scorecardBatsman.layoutManager = LinearLayoutManager(thisContext, LinearLayoutManager.VERTICAL, false)
                    binding.scorecardBatsman.itemAnimator = DefaultItemAnimator()
                    binding.scorecardBatsman.adapter = batsmanAdapter
                    binding.scorecardBatsman.setHasFixedSize(true)
                    binding.scorecardBatsman.isNestedScrollingEnabled = false

                    for (i in 0 until response.batting.size) {
                        if (response.batting[i].playerDismissalInfo.isNotEmpty() || response.batting[i].playerHowOut.equals("Batting")) {
                            battingList.add(response.batting[i])
                        }
                    }

                    batsmanAdapter.setList(battingList,response.impactPlayer)
                    batsmanAdapter.notifyDataSetChanged()

                    binding.scorecardBatsman.visibility = View.VISIBLE
                } else {
                    binding.scorecardBatsman.visibility = View.GONE
                }

                if (response.bowling != null && response.bowling.isNotEmpty()) {

                    val bowlerAdapter = ScorecardBowlerAdapter(response.bowling, thisContext)
                    binding.scorecardBowler.layoutManager = LinearLayoutManager(thisContext, LinearLayoutManager.VERTICAL, false)
                    binding.scorecardBowler.itemAnimator = DefaultItemAnimator()
                    binding.scorecardBowler.adapter = bowlerAdapter
                    binding.scorecardBowler.setHasFixedSize(true)
                    binding.scorecardBowler.isNestedScrollingEnabled = false
                    bowlerAdapter.notifyDataSetChanged()

                    binding.layoutBowler.visibility = View.VISIBLE
                } else {
                    binding.layoutBowler.visibility = View.GONE
                }

                if (response.nextBatsmans != null && response.nextBatsmans.isNotEmpty()) {

                    val nextBatsmanAdapter = ScorecardNextBatsmanAdapter(response.nextBatsmans, thisContext)
                    binding.yetToBatRecycler.layoutManager = LinearLayoutManager(thisContext, LinearLayoutManager.HORIZONTAL, false)
                    binding.yetToBatRecycler.itemAnimator = DefaultItemAnimator()
                    binding.yetToBatRecycler.adapter = nextBatsmanAdapter
                    binding.yetToBatRecycler.setHasFixedSize(true)
                    binding.yetToBatRecycler.isNestedScrollingEnabled = false
                    nextBatsmanAdapter.notifyDataSetChanged()

                    binding.layoutNextBatsman.visibility = View.VISIBLE
                } else {
                    binding.layoutNextBatsman.visibility = View.GONE
                }

                if (response.fow != null && response.fow.isNotEmpty()) {

                    val scorecardFowAdapter = ScorecardFowAdapter(response.fow, thisContext)
                    binding.scorecardFow.layoutManager = LinearLayoutManager(thisContext, LinearLayoutManager.VERTICAL, false)
                    binding.scorecardFow.itemAnimator = DefaultItemAnimator()
                    binding.scorecardFow.adapter = scorecardFowAdapter
                    binding.scorecardFow.setHasFixedSize(true)
                    binding.scorecardFow.isNestedScrollingEnabled = false
                    scorecardFowAdapter.notifyDataSetChanged()

                    binding.layoutFow.visibility = View.VISIBLE
                } else {
                    binding.layoutFow.visibility = View.GONE
                }

            }
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        binding.teamNamesTabRecycler.clearOnScrollListeners()

    }


}