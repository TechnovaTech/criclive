/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/7/24, 5:31 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/7/24, 5:31 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.home_fixtures

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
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
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.data.models.scheduleModel.Match
import com.nextzen.cricketbuzz.data.models.scheduleModel.ScheduleModel
import com.nextzen.cricketbuzz.databinding.FragmentFixturesMatchesBinding
import com.nextzen.cricketbuzz.databinding.ItemNativeAdsViewBinding
import com.nextzen.cricketbuzz.databinding.ItemHomeMatchCardBinding
import com.nextzen.cricketbuzz.databinding.ItemHomeSeriesWithMatchBinding
import com.nextzen.cricketbuzz.databinding.ItemLoadingBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.SeriesDetails.ActivitySeriesDetails
import com.nextzen.cricketbuzz.ui.activity.matchDetails.ActivityLiveMatch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class FixtureMatchesFragment : BaseFragment<FragmentFixturesMatchesBinding?>() {
    fun newInstance(someArg: String): FixtureMatchesFragment {
        val fragment = FixtureMatchesFragment()
        val args = Bundle()
        args.putString("KEY_ARG", someArg)
        fragment.arguments = args
        return fragment
    }

    var page: Int = 0
    var isLoading: Boolean = false
    var matchStatus: String? = ""
    var scrollListener: RecyclerViewLoadMoreScroll? = null

    //  NativeAdListener nativeAdListener;
    //  NativeAd nativeAd;
    var adapter: SeriesAdapter? = null


    interface OnLoadMoreData {
        fun onLoadMoreData(status: String?, page: Int)
    }

    private var loadMoreData: OnLoadMoreData? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is OnLoadMoreData) {
            loadMoreData = context
        } else {
            throw ClassCastException("$context must implement OnLoadMoreData")
        }
    }
    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): FragmentFixturesMatchesBinding {
        if (arguments !=  null){
            matchStatus = requireArguments().getString("KEY_ARG")
        }
        return FragmentFixturesMatchesBinding.inflate(inflater!!, container, false)
    }

    override fun initView(view: View) {

        adapter = SeriesAdapter(requireContext(), ArrayList(), matchStatus)
        val mLayoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        binding!!.homeMatchRV.layoutManager = mLayoutManager
        binding!!.homeMatchRV.itemAnimator = DefaultItemAnimator()
        binding!!.homeMatchRV.adapter = adapter
        binding!!.homeMatchRV.setHasFixedSize(true)
        binding!!.homeMatchRV.isSaveEnabled = false
        binding!!.homeMatchRV.isNestedScrollingEnabled = true

        binding!!.loading.visibility = View.VISIBLE


        scrollListener = RecyclerViewLoadMoreScroll(mLayoutManager)
        scrollListener!!.setOnLoadMoreListener(listener = {
            if (matchStatus!!.isNotEmpty() && matchStatus != "live") {
                if (!isLoading) {
                    page++
                    isLoading = true
                    adapter!!.addLoadingView()
                    loadMoreData!!.onLoadMoreData(matchStatus, page)
                }

            }
        })
        binding!!.homeMatchRV.addOnScrollListener(scrollListener!!)
    }

    fun onSuccess(schedule: List<ScheduleModel?>) {
        binding!!.loading.visibility = View.GONE
        if (isLoading) {
            adapter!!.removeLoadingView()
            isLoading = false
            scrollListener!!.setLoaded()
        }

        if (adapter!!.items.isNotEmpty() && schedule.isEmpty()) {
            binding!!.homeMatchRV.clearOnScrollListeners()
        }
        if (adapter!!.items.isEmpty() && schedule.isEmpty()) {
            binding!!.noData.noDataFound.visibility = View.VISIBLE
            binding!!.homeMatchRV.visibility = View.GONE
        } else {
            if (matchStatus == "live") {
                adapter!!.updateItems(ArrayList(schedule.filterNotNull()))
            } else {
                adapter!!.addData(ArrayList(schedule.filterNotNull()))
            }
            binding!!.noData.noDataFound.visibility = View.GONE
            binding!!.homeMatchRV.visibility = View.VISIBLE
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    class SeriesAdapter(private val context: Context,var items: ArrayList<ScheduleModel?>, private val matchStatus: String?) :
        RecyclerView.Adapter<RecyclerView.ViewHolder>() {


        fun addData(dataViews: ArrayList<ScheduleModel>?) {
            items.addAll(dataViews!!)
            notifyDataSetChanged()
        }
        fun updateItems(dataViews: ArrayList<ScheduleModel?>) {  // Renamed function
            this.items = dataViews
            notifyDataSetChanged()
        }

        fun getItemAtPosition(position: Int): ScheduleModel? {
            return items[position]
        }

        fun addLoadingView() {
            Handler().post {
                items.add(null)
                notifyItemInserted(items.size - 1)
            }
        }

        fun removeLoadingView() {
            if (items.isNotEmpty()) {
                items.removeAt(items.size - 1)
                notifyItemRemoved(items.size)
            }
        }

        override fun getItemCount(): Int {
            return items.size
        }

        override fun getItemViewType(position: Int): Int {
            return if (items[position] == null) {
                VIEW_TYPE_LOADING
            } else if (matchStatus == "live") {
                VIEW_TYPE_ITEM
            } else if (position > 1 && (position + 1) % 3 == 1) {
                VIEW_TYPE_AD
            } else {
                VIEW_TYPE_ITEM
            }

        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
            val inflater = LayoutInflater.from(parent.context)

            if (viewType == VIEW_TYPE_ITEM) {
                val view = ItemHomeSeriesWithMatchBinding.inflate(inflater, parent, false)
                return MyViewHolder(view)
            } else if (viewType == VIEW_TYPE_AD) {
                val adView = ItemNativeAdsViewBinding.inflate(inflater, parent, false)
                return AdsViewHolder(adView)
            } else {
                val view = ItemLoadingBinding.inflate(inflater, parent, false)
                return LoadingViewHolder(view)
            }
        }

        override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
            val viewType = getItemViewType(position)
            if (viewType == VIEW_TYPE_AD) {
                showAdsView(holder as AdsViewHolder)
            } else if (viewType == VIEW_TYPE_LOADING) {
                showLoadingView(holder as LoadingViewHolder, position)
            } else if (viewType == VIEW_TYPE_ITEM) {
                populateItemRows(holder as MyViewHolder, position)
            }
        }

        private fun populateItemRows(holder: MyViewHolder, position: Int) {
            val response = items[position]

            holder.binding.seriesName.text = response!!.seriesName
            val requestOptions = RequestOptions()
                .placeholder(R.drawable.placeholder)
                .error(R.drawable.placeholder)
                .dontAnimate()

            Glide.with(context)
                .load(Constants.mSeriesLogo + response.seriesID)
                .apply(requestOptions)
                .into(holder.binding.seriesIcon)

            holder.binding.seriesName.setOnClickListener { view: View? ->
                val intent = Intent(context, ActivitySeriesDetails::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                intent.putExtra("seriesDate", "")
                intent.putExtra("seriesId", response.seriesID)
                intent.putExtra("toolbarTitle", response.seriesName)
                context.startActivity(intent)
            }

            val liveAdapter = LiveAdapter(
                ArrayList(
                    response.matches
                ), context
            )

            val layoutManager: LinearLayoutManager =
                object : LinearLayoutManager(context, VERTICAL, false) {
                    override fun canScrollVertically(): Boolean {
                        return false
                    }
                }

            holder.binding.rvSeriesByMatch.layoutManager = layoutManager
            holder.binding.rvSeriesByMatch.itemAnimator = DefaultItemAnimator()
            holder.binding.rvSeriesByMatch.adapter = liveAdapter
            holder.binding.rvSeriesByMatch.setHasFixedSize(true)
            holder.binding.rvSeriesByMatch.isVerticalScrollBarEnabled = false
            holder.binding.rvSeriesByMatch.isNestedScrollingEnabled = false

            liveAdapter.setList(response.matches)
            liveAdapter.notifyDataSetChanged()
        }

        private fun showAdsView(viewHolder: AdsViewHolder) {

            if (SharedHelper.getKey(context, Constants.adsNetworkType, "Facebook") == "AdMob") {
                viewHolder.binding.adMobNativeAds.visibility = View.VISIBLE
                viewHolder.binding.nativeAds.visibility = View.GONE
                viewHolder.binding.adMobNativeAds.loadNativeAd(Constants.HOME_NATIVE_AD_ID)
            } else {
                viewHolder.binding.adMobNativeAds.visibility = View.GONE
                viewHolder.binding.nativeAds.visibility = View.VISIBLE
                viewHolder.binding.nativeAds.loadNativeAd(Constants.HOME_NATIVE_AD_ID)
            }
        }

        private fun showLoadingView(viewHolder: LoadingViewHolder, position: Int) {
        }

        internal class MyViewHolder(val binding: ItemHomeSeriesWithMatchBinding) :
            RecyclerView.ViewHolder(
                binding.root
            )

        internal class LoadingViewHolder(val binding: ItemLoadingBinding) : RecyclerView.ViewHolder(
            binding.root
        )

        internal class AdsViewHolder(val binding: ItemNativeAdsViewBinding) :
            RecyclerView.ViewHolder(
                binding.root
            )

        companion object {
            private const val VIEW_TYPE_AD = 2
            private const val VIEW_TYPE_ITEM = 0
            private const val VIEW_TYPE_LOADING = 1
        }
    }


    @SuppressLint("SetTextI18n")
    class LiveAdapter(private var matches: List<Match>, private val context: Context) :
        RecyclerView.Adapter<LiveAdapter.MyViewHolder>() {
        fun setList(list: List<Match>) {
            this.matches = list
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
            val inflater = LayoutInflater.from(parent.context)
            val binding = ItemHomeMatchCardBinding.inflate(inflater, parent, false)
            return MyViewHolder(binding)
        }

        override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
            val response = matches[position]

            val requestOptions = RequestOptions()
                .placeholder(R.drawable.placeholder)
                .error(R.drawable.placeholder)
                .dontAnimate()

            Glide.with(context)
                .load(Constants.mTeamLogo + response.matchScore[0].teamID)
                .apply(requestOptions)
                .into(holder.binding.homeTeamImg)

            Glide.with(context)
                .load(Constants.mTeamLogo + response.matchScore[1].teamID)
                .apply(requestOptions)
                .into(holder.binding.awayTeamImg)

            holder.binding.matchNumber.text = response.matchNumber
            holder.binding.matchVenue.text = response.venue
            holder.binding.matchStatus.text = response.statusMessage
            holder.binding.matchType.text = response.matchType

            holder.binding.matchCard.setOnClickListener {
                val intent = Intent(context, ActivityLiveMatch::class.java)
                intent.putExtra("matchID", response.matchID)
                intent.putExtra("status", response.matchStatus)
                context.startActivity(intent)
            }


            when (response.matchStatus) {
                "live" -> handleLiveMatch(response, holder)
                "upcoming" -> handleUpcomingMatch(response, holder)
                "completed" -> handleCompletedMatch(response, holder)
            }
        }

        override fun getItemCount(): Int {
            return matches.size
        }

        private fun handleLiveMatch(response: Match, holder: MyViewHolder) {
            holder.binding.matchLiveLayout.visibility = View.VISIBLE
            holder.binding.layoutWinChance.visibility = View.GONE
            holder.binding.matchStatus.visibility = View.VISIBLE

            holder.binding.homeTeamName.text = response.matchScore[0].teamShortName.replace("-", "")

            for (i in response.matchScore[0].teamScore.indices) {
                holder.binding.homeTeamOver.text =
                    "(" + response.matchScore[0].teamScore[i].overs.replace(".0", "") + " Ov)"
                if (response.matchScore[0].teamScore[i].runsScored != null && !response.matchScore[0].teamScore[i].runsScored.isEmpty()) {
                    holder.binding.homeTeamScore.text =
                        response.matchScore[0].teamScore[i].runsScored + "-" + response.matchScore[0].teamScore[i].wickets
                } else {
                    holder.binding.homeTeamScore.text = "0-0"
                }
            }

            if (response.matchScore[0].teamScore != null && !response.matchScore[0].teamScore.isEmpty()) {
                for (i in response.matchScore[0].teamScore.indices) {
                    if (response.currentinningsNo == response.matchScore[0].teamScore[i].inning.toString()) {
                        holder.binding.homeBallOrBat.visibility = View.VISIBLE
                        holder.binding.homeBallOrBat.setImageResource(R.drawable.ic_cricket_bat)

                        holder.binding.homeTeamScore.textSize = 17f
                        holder.binding.homeTeamScore.setTextColor(context.resources.getColor(R.color.live_team_score))

                        holder.binding.awayTeamScore.textSize = 14f
                        holder.binding.awayTeamScore.setTextColor(context.resources.getColor(R.color.primary_text))

                        holder.binding.awayBallOrBat.visibility = View.VISIBLE
                        holder.binding.awayBallOrBat.setImageResource(R.drawable.ic_cricket_ball)
                    }
                }
            }

            if (response.matchScore[1].teamScore != null && !response.matchScore[1].teamScore.isEmpty()) {
                for (i in response.matchScore[1].teamScore.indices) {
                    if (response.currentinningsNo == response.matchScore[1].teamScore[i].inning.toString()) {
                        holder.binding.awayBallOrBat.visibility = View.VISIBLE
                        holder.binding.awayBallOrBat.setImageResource(R.drawable.ic_cricket_bat)

                        holder.binding.awayTeamScore.textSize = 17f
                        holder.binding.awayTeamScore.setTextColor(context.resources.getColor(R.color.live_team_score))

                        holder.binding.homeTeamScore.textSize = 14f
                        holder.binding.homeTeamScore.setTextColor(context.resources.getColor(R.color.primary_text))

                        holder.binding.homeBallOrBat.visibility = View.VISIBLE
                        holder.binding.homeBallOrBat.setImageResource(R.drawable.ic_cricket_ball)
                    }
                }
            }

            holder.binding.awayTeamName.text = response.matchScore[1].teamShortName.replace("-", "")

            for (i in response.matchScore[1].teamScore.indices) {
                holder.binding.awayTeamOver.text =
                    "(" + response.matchScore[1].teamScore[i].overs.replace(".0", "") + " Ov)"
                if (response.matchScore[1].teamScore[i].runsScored != null && !response.matchScore[1].teamScore[i].runsScored.isEmpty()) {
                    holder.binding.awayTeamScore.text =
                        response.matchScore[1].teamScore[i].runsScored + "-" + response.matchScore[1].teamScore[i].wickets
                } else {
                    holder.binding.awayTeamScore.text = "0/0"
                }
            }
            if (response.statusMessage.contains("Stumps")) {
                holder.binding.matchLiveLayout.visibility = View.GONE
                holder.binding.winningCommentLine.visibility = View.VISIBLE
                holder.binding.winningCommentLine.text = "Stumps"
                holder.binding.winningCommentLine.setTextColor(context.resources.getColor(R.color.paletteDayRed))
            } else if (response.statusMessage.contains("Tea Break")) {
                holder.binding.matchLiveLayout.visibility = View.GONE
                holder.binding.winningCommentLine.visibility = View.VISIBLE
                holder.binding.winningCommentLine.text = "Tea Break"
                holder.binding.winningCommentLine.setTextColor(context.resources.getColor(R.color.paletteDayRed))
            } else if (response.statusMessage.contains("Lunch Break")) {
                holder.binding.matchLiveLayout.visibility = View.GONE
                holder.binding.winningCommentLine.visibility = View.VISIBLE
                holder.binding.winningCommentLine.text = "Lunch Break"
                holder.binding.winningCommentLine.setTextColor(context.resources.getColor(R.color.paletteDayRed))
            } else if (response.statusMessage.contains("Innings Break")) {
                holder.binding.matchLiveLayout.visibility = View.GONE
                holder.binding.winningCommentLine.visibility = View.VISIBLE
                holder.binding.winningCommentLine.text = "Innings Break "
                holder.binding.winningCommentLine.setTextColor(context.resources.getColor(R.color.paletteDayRed))
            } else {
                holder.binding.matchLiveLayout.visibility = View.VISIBLE
            }
        }

        private fun handleUpcomingMatch(response: Match, holder: MyViewHolder) {
            holder.binding.matchStatus.visibility = View.GONE
            holder.binding.matchLiveLayout.visibility = View.GONE
            holder.binding.homeTeamName.text = response.matchScore[0].teamFullName
            holder.binding.awayTeamName.text = response.matchScore[1].teamFullName

            if ((response.teamsWinProbability.homeTeamPercentage == null || response.teamsWinProbability.homeTeamPercentage.isEmpty()) &&
                (response.teamsWinProbability.awayTeamPercentage == null || response.teamsWinProbability.awayTeamPercentage.isEmpty())
            ) {
                holder.binding.homeWinChance.text = "Will update soon..."
                holder.binding.homeWinChance.setTextColor(context.resources.getColor(R.color.grey))
                holder.binding.homeWinChance.isAllCaps = false
                holder.binding.homeWinChance.background = null

                holder.binding.homeWinChance.visibility = View.VISIBLE
                holder.binding.layoutWinChance.visibility = View.VISIBLE
                holder.binding.viewWinChance.visibility = View.GONE
                holder.binding.awayWinChance.visibility = View.GONE
            } else {
                holder.binding.layoutWinChance.visibility = View.VISIBLE
                holder.binding.homeWinChance.text =
                    response.teamsWinProbability.homeTeamShortName + " - " + response.teamsWinProbability.homeTeamPercentage + "%"

                holder.binding.awayWinChance.text =
                    response.teamsWinProbability.awayTeamShortName + " - " + response.teamsWinProbability.awayTeamPercentage + "%"
            }

            if (response.startDate != null && !response.startDate.isEmpty()) {
                val startDate = response.startDate.toLong() - 19800000
                holder.binding.matchStartTime.text = convertDate(startDate)
            } else {
                holder.binding.matchStartTime.text = "TBA"
            }
        }

        private fun handleCompletedMatch(response: Match, holder: MyViewHolder) {
            holder.binding.matchStatus.visibility = View.VISIBLE
            holder.binding.winningCommentLine.visibility = View.VISIBLE
            holder.binding.matchStatus.text = response.matchResult

            if (response.winningTeamID != null) {
                if (response.winningTeamID == response.matchScore[0].teamID) {
                    holder.binding.homeTeamName.setTextColor(context.resources.getColor(R.color.primary_text))
                    holder.binding.homeTeamScore.setTextColor(context.resources.getColor(R.color.primary_text))
                    holder.binding.homeTeamOver.setTextColor(context.resources.getColor(R.color.primary_text))
                } else {
                    holder.binding.homeTeamName.setTextColor(context.resources.getColor(R.color.secondary_txt))
                    holder.binding.homeTeamScore.setTextColor(context.resources.getColor(R.color.secondary_txt))
                    holder.binding.homeTeamOver.setTextColor(context.resources.getColor(R.color.secondary_txt))
                }

                if (response.winningTeamID == response.matchScore[1].teamID) {
                    holder.binding.awayTeamName.setTextColor(context.resources.getColor(R.color.primary_text))
                    holder.binding.awayTeamScore.setTextColor(context.resources.getColor(R.color.primary_text))
                    holder.binding.awayTeamOver.setTextColor(context.resources.getColor(R.color.primary_text))
                } else {
                    holder.binding.awayTeamName.setTextColor(context.resources.getColor(R.color.secondary_txt))
                    holder.binding.awayTeamScore.setTextColor(context.resources.getColor(R.color.secondary_txt))
                    holder.binding.awayTeamOver.setTextColor(context.resources.getColor(R.color.secondary_txt))
                }
            }

            if (response.winningTeamID != null && !response.winningTeamID.isEmpty() && !response.matchScore.isEmpty()) {
                for (score in response.matchScore) {
                    if (response.winningTeamID == score.teamID) {
                        holder.binding.winningCommentLine.text = score.teamShortName + " Won"
                        break
                    }
                }
            } else {
                if (response.matchResult.lowercase(Locale.getDefault()).contains("tied")) {
                    holder.binding.winningCommentLine.text = "Match Tied"
                    holder.binding.winningCommentLine.setTextColor(context.resources.getColor(R.color.primary_text))
                } else if (response.matchResult.lowercase(Locale.getDefault()).contains("draw")) {
                    holder.binding.winningCommentLine.text = "Match Draw"
                    holder.binding.winningCommentLine.setTextColor(context.resources.getColor(R.color.primary_text))
                } else if (response.isAbandoned != null && response.isAbandoned) {
                    holder.binding.winningCommentLine.text = "Abandoned"
                    holder.binding.winningCommentLine.setTextColor(context.resources.getColor(R.color.live_team_score))
                }
            }

            holder.binding.homeTeamName.text = response.matchScore[0].teamShortName.replace("-", "")
            for (i in response.matchScore[0].teamScore.indices) {
                holder.binding.homeTeamOver.text =
                    "(" + response.matchScore[0].teamScore[i].overs.replace(".0", "") + " Ov)"
                if (response.matchScore[0].teamScore[i].runsScored != null && !response.matchScore[0].teamScore[i].runsScored.isEmpty()) {
                    holder.binding.homeTeamScore.text =
                        response.matchScore[0].teamScore[i].runsScored + "-" + response.matchScore[0].teamScore[i].wickets
                } else {
                    holder.binding.homeTeamScore.text = "0-0"
                }
            }

            holder.binding.awayTeamName.text = response.matchScore[1].teamShortName.replace("-", "")
            for (i in response.matchScore[1].teamScore.indices) {
                holder.binding.awayTeamOver.text =
                    "(" + response.matchScore[1].teamScore[i].overs.replace(".0", "") + " Ov)"
                if (response.matchScore[1].teamScore[i].runsScored != null && !response.matchScore[1].teamScore[i].runsScored.isEmpty()) {
                    holder.binding.awayTeamScore.text =
                        response.matchScore[1].teamScore[i].runsScored + "-" + response.matchScore[1].teamScore[i].wickets
                } else {
                    holder.binding.awayTeamScore.text = "0/0"
                }
            }

            if (response.matchScore[0].teamScore == null || response.matchScore[0].teamScore.isEmpty()) {
                holder.binding.homeTeamScore.text = "Yet to Bat"
            }

            if (response.matchScore[1].teamScore == null || response.matchScore[1].teamScore.isEmpty()) {
                holder.binding.awayTeamScore.text = "Yet to Bat"
            }
        }

        class MyViewHolder(val binding: ItemHomeMatchCardBinding) : RecyclerView.ViewHolder(
            binding.root
        )

        private fun convertDate(startDate: Long): String {
            val sdf = SimpleDateFormat("dd LLL yyyy\nhh:mm a", Locale.getDefault())
            return sdf.format(Date(startDate))
        }
    }


    override fun onDetach() {
        super.onDetach()
    }

}
