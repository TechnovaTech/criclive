/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/9/24, 4:13 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/9/24, 4:13 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.series_details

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
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.data.models.seriesDetails.series_matches.SeriesMatchModel
import com.nextzen.cricketbuzz.databinding.FragmentSeriesDetailsMatchesBinding
import com.nextzen.cricketbuzz.databinding.ItemHomeMatchCardBinding
import com.nextzen.cricketbuzz.databinding.ItemNativeBannerAdsViewBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.matchDetails.ActivityLiveMatch
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class SeriesMatchesFragment : BaseFragment<FragmentSeriesDetailsMatchesBinding?>() {
    var adapter: MatchListAdapter? = null
    private var currentDatePosition: Int = -1
    var responseList: List<SeriesMatchModel> = ArrayList()

    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): FragmentSeriesDetailsMatchesBinding {
        return FragmentSeriesDetailsMatchesBinding.inflate(inflater!!, container, false)
    }
    override fun initView(view: View) {
        adapter = MatchListAdapter(ArrayList(), requireContext())

        binding!!.loading.visibility = View.VISIBLE
        binding!!.recyclerView.visibility = View.GONE
        val mLayoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        binding!!.recyclerView.layoutManager = mLayoutManager
        binding!!.recyclerView.itemAnimator = DefaultItemAnimator()
        binding!!.recyclerView.adapter = adapter
        binding!!.recyclerView.setHasFixedSize(true)
        binding!!.recyclerView.isSaveEnabled = false
        binding!!.recyclerView.isNestedScrollingEnabled = true

        binding!!.moveToTopBtn.visibility = View.GONE
        val layoutManager = binding!!.recyclerView.layoutManager as LinearLayoutManager?

        binding!!.recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)

                checkNotNull(layoutManager)
                val firstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition()
                if (firstVisibleItemPosition > 5) {
                    binding!!.moveToTopBtn.visibility = View.VISIBLE
                } else {
                    binding!!.moveToTopBtn.visibility = View.GONE
                }
            }

            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
            }
        })

        binding!!.moveToTopBtn.setOnClickListener { view1: View? ->
            binding!!.recyclerView.smoothScrollToPosition(
                0
            )
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    fun setMatches(matches: List<SeriesMatchModel>) {
        binding!!.loading.visibility = View.GONE

        if (!matches.isEmpty()) {
            for (i in matches.indices) {
                if (!matches[i].startDate.isEmpty() && matches[i].startDate != null) {
                    val startDateCurrent = matches[i].startDate.toLong() - 19800000
                    val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH)

                    try {
                        val strDate = checkNotNull(
                            sdf.parse(
                                convertDate(
                                    startDateCurrent.toString(),
                                    "dd/MM/yyyy"
                                )
                            )
                        )
                        if (System.currentTimeMillis() >= strDate.time) {
                            currentDatePosition = i - 1
                        }
                    } catch (e: ParseException) {
                        throw RuntimeException(e)
                    }
                }
            }

            adapter!!.setList(matches)
            adapter!!.notifyDataSetChanged()

            if (currentDatePosition != -1) {
                binding!!.recyclerView.scrollToPosition(currentDatePosition)
            }
            binding!!.recyclerView.visibility = View.VISIBLE
            adapter!!.notifyDataSetChanged()
        } else {
            binding!!.noData.noDataFound.visibility = View.VISIBLE
            binding!!.recyclerView.visibility = View.GONE
        }
    }


    @SuppressLint("SetTextI18n")
    class MatchListAdapter(
        private var matches: List<SeriesMatchModel>,
        private val context: Context
    ) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
        fun setList(list: List<SeriesMatchModel>) {
            this.matches = list
        }

        override fun getItemViewType(position: Int): Int {
            return if (position > 1 && (position + 1) % 6 == 1) {
                VIEW_TYPE_AD
            } else {
                VIEW_TYPE_ITEM
            }

            //  return items.get(position) == null ? VIEW_TYPE_LOADING : position > 1 && (position + 1) % 3 == 1 ? VIEW_TYPE_AD : VIEW_TYPE_ITEM;
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
            val inflater = LayoutInflater.from(parent.context)

            if (viewType == VIEW_TYPE_ITEM) {
                val view = ItemHomeMatchCardBinding.inflate(inflater, parent, false)
                return MyViewHolder(view)
            } else if (viewType == VIEW_TYPE_AD) {
                val adView = ItemNativeBannerAdsViewBinding.inflate(inflater, parent, false)
                return AdsViewHolder(adView)
            } else {
                val view = ItemHomeMatchCardBinding.inflate(inflater, parent, false)
                return MyViewHolder(view)
            }
        }

        override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
            val viewType = getItemViewType(position)
            if (viewType == VIEW_TYPE_AD) {
                showAdsView(holder as AdsViewHolder)
            } else if (viewType == VIEW_TYPE_ITEM) {
                onItemBind(holder as MyViewHolder, position)
            }
        }

        private fun onItemBind(holder: MyViewHolder, position: Int) {
            val response = matches[position]

            holder.binding.matchCard.setOnClickListener { view: View? ->
                val intent = Intent(context, ActivityLiveMatch::class.java)
                intent.putExtra("matchID", response.matchID)
                intent.putExtra("status", response.matchStatus)
                context.startActivity(intent)
            }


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

            holder.binding.winningCommentLine.visibility = View.GONE

            holder.binding.homeTeamScore.visibility = View.GONE
            holder.binding.homeTeamOver.visibility = View.GONE
            holder.binding.awayTeamScore.visibility = View.GONE
            holder.binding.awayTeamOver.visibility = View.GONE

            holder.binding.matchLiveLayout.visibility = View.GONE
            holder.binding.layoutWinChance.visibility = View.GONE
            holder.binding.matchStartTime.visibility = View.GONE
            holder.binding.matchStatus.visibility = View.GONE

            if (response.matchStatus != "upcoming") {
                holder.binding.homeTeamName.text = response.matchScore[0].teamShortName

                for (i in response.matchScore[0].teamScore.indices) {
                    holder.binding.homeTeamOver.text =
                        "(" + response.matchScore[0].teamScore[i].overs.replace(".0", "") + " Ov)"
                    if (response.matchScore[0].teamScore[i].runsScored != null && response.matchScore[0].teamScore[i].runsScored.isNotEmpty()) {
                        holder.binding.homeTeamScore.text =
                            response.matchScore[0].teamScore[i].runsScored + "-" + response.matchScore[0].teamScore[i].wickets
                    } else {
                        holder.binding.homeTeamScore.text = "0-0"
                    }
                }

                holder.binding.awayTeamName.text = response.matchScore[1].teamShortName

                for (i in response.matchScore[1].teamScore.indices) {
                    holder.binding.awayTeamOver.text =
                        "(" + response.matchScore[1].teamScore[i].overs.replace(".0", "") + " Ov)"
                    if (response.matchScore[1].teamScore[i].runsScored != null && response.matchScore[1].teamScore[i].runsScored.isNotEmpty()) {
                        holder.binding.awayTeamScore.text =
                            response.matchScore[1].teamScore[i].runsScored + "-" + response.matchScore[1].teamScore[i].wickets
                    } else {
                        holder.binding.awayTeamScore.text = "0/0"
                    }
                }

                if (response.matchStatus == "live") {
                    if (response.matchScore[0].teamScore == null || response.matchScore[0].teamScore.isEmpty()) {
                        holder.binding.homeTeamScore.text = "Yet to Bat"
                    }

                    if (response.matchScore[1].teamScore == null || response.matchScore[1].teamScore.isEmpty()) {
                        holder.binding.awayTeamScore.text = "Yet to Bat"
                    }
                }
            }

            if (response.matchStatus == "live") {
                holder.binding.homeTeamScore.visibility = View.VISIBLE
                holder.binding.homeTeamOver.visibility = View.VISIBLE
                holder.binding.awayTeamScore.visibility = View.VISIBLE
                holder.binding.awayTeamOver.visibility = View.VISIBLE
                holder.binding.matchStatus.visibility = View.VISIBLE

                if (response.statusMessage.contains("Stumps")) {
                    holder.binding.matchLiveLayout.visibility = View.GONE
                    holder.binding.winningCommentLine.visibility = View.VISIBLE
                    holder.binding.winningCommentLine.text = "Stumps"
                    holder.binding.winningCommentLine.setTextColor(context.resources.getColor(R.color.paletteDayRed))
                } else {
                    holder.binding.matchLiveLayout.visibility = View.VISIBLE
                }

                holder.binding.homeTeamName.setTextColor(context.resources.getColor(R.color.primary_text))
                holder.binding.awayTeamName.setTextColor(context.resources.getColor(R.color.primary_text))

                if (response.matchScore[0].teamScore != null && response.matchScore[0].teamScore.isNotEmpty()) {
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
            } else if (response.matchStatus == "upcoming") {
                holder.binding.matchStartTime.visibility = View.VISIBLE
                if (response.matchScore[0].teamFullName == "T.B.C.") {
                    holder.binding.homeTeamName.text = "Team A(TBC)"
                } else {
                    holder.binding.homeTeamName.text = response.matchScore[0].teamFullName
                }

                holder.binding.homeTeamName.setTextColor(context.resources.getColor(R.color.primary_text))
                holder.binding.awayTeamName.setTextColor(context.resources.getColor(R.color.primary_text))

                if (response.matchScore[1].teamFullName == "T.B.C.") {
                    holder.binding.awayTeamName.text = "Team A(TBC)"
                } else {
                    holder.binding.awayTeamName.text = response.matchScore[1].teamFullName
                }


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

                if (response.startDate != null && response.startDate.isNotEmpty()) {
                    val startDate = response.startDate.toLong() - 19800000
                    holder.binding.matchStartTime.text = convertDate(startDate)
                } else {
                    holder.binding.matchStartTime.text = "TBA"
                }
            } else if (response.matchStatus == "completed") {
                holder.binding.homeTeamScore.visibility = View.VISIBLE
                holder.binding.homeTeamOver.visibility = View.VISIBLE
                holder.binding.awayTeamScore.visibility = View.VISIBLE
                holder.binding.awayTeamOver.visibility = View.VISIBLE
                holder.binding.matchStatus.visibility = View.VISIBLE
                holder.binding.winningCommentLine.visibility = View.VISIBLE

                if (response.winningTeamID != null && response.matchStatus == "completed") {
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

                if (response.winningTeamID != null && response.winningTeamID.isNotEmpty() && response.matchScore.isNotEmpty()) {
                    for (score in response.matchScore) {
                        if (response.winningTeamID == score.teamID) {
                            holder.binding.winningCommentLine.text = score.teamShortName + " Won"
                            holder.binding.winningCommentLine.setTextColor(
                                context.resources.getColor(
                                    R.color.item_match_type_venue
                                )
                            )
                            break
                        }
                    }
                } else {
                    if (response.matchResult.lowercase(Locale.getDefault()).contains("tied")) {
                        holder.binding.winningCommentLine.text = "Match Tied"
                        holder.binding.winningCommentLine.setTextColor(context.resources.getColor(R.color.primary_text))
                    } else if (response.isAbandoned != null && response.isAbandoned) {
                        holder.binding.winningCommentLine.text = "Abandoned"
                        holder.binding.winningCommentLine.setTextColor(context.resources.getColor(R.color.live_team_score))
                    }
                }
            }
        }

        private fun showAdsView(viewHolder: AdsViewHolder) {
            if (SharedHelper.getKey(context, Constants.adsNetworkType, "Facebook") == "AdMob") {
                viewHolder.binding.adMobNativeAdsBanner.visibility = View.VISIBLE
                viewHolder.binding.nativeAdsBanner.visibility = View.GONE
                viewHolder.binding.adMobNativeAdsBanner.loadNativeAd(Constants.HOME_NATIVE_BANNER_AD_ID)
            } else {
                viewHolder.binding.adMobNativeAdsBanner.visibility = View.GONE
                viewHolder.binding.nativeAdsBanner.visibility = View.VISIBLE
                viewHolder.binding.nativeAdsBanner.loadNativeBannerAd(Constants.HOME_NATIVE_BANNER_AD_ID)
            }
        }

        override fun getItemCount(): Int {
            return matches.size
        }


        class MyViewHolder(var binding: ItemHomeMatchCardBinding) : RecyclerView.ViewHolder(
            binding.root
        )

        class AdsViewHolder(var binding: ItemNativeBannerAdsViewBinding) :
            RecyclerView.ViewHolder(binding.root)

        private fun convertDate(startDate: Long): String {
            val sdf = SimpleDateFormat("dd LLL yyyy\nhh:mm a", Locale.getDefault())
            return sdf.format(Date(startDate))
        }

        companion object {
            private const val VIEW_TYPE_AD = 1
            private const val VIEW_TYPE_ITEM = 0
        }
    }
}
