/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/7/24, 4:45 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/7/24, 4:45 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.home_main

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RelativeLayout
import androidx.appcompat.widget.AppCompatImageView
import androidx.appcompat.widget.AppCompatTextView
import androidx.appcompat.widget.LinearLayoutCompat
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.models.featuredModel.FeaturedModel
import com.nextzen.cricketbuzz.data.models.news.NewsModel
import com.nextzen.cricketbuzz.data.models.shortsNews.ShortNewsModel
import com.nextzen.cricketbuzz.databinding.FragmentHomeIndexBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.matchDetails.ActivityLiveMatch
import com.nextzen.cricketbuzz.ui.global.adapter.NewsAdapter
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import de.hdodenhof.circleimageview.CircleImageView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HomeFragment : BaseFragment<FragmentHomeIndexBinding?>(), HomeFragmentIView {
    var newsAdapter: NewsAdapter? = null
    var newsList: MutableList<NewsModel> = ArrayList()
    private val presenter = HomeFragmentPresenter<HomeFragment>()

    override fun getViewBinding(
        inflater: LayoutInflater?,
        container: ViewGroup?
    ): FragmentHomeIndexBinding {
        return FragmentHomeIndexBinding.inflate(inflater!!, container, false)
    }

    override fun initView(view: View) {
        presenter.attachView(this)

        newsAdapter = NewsAdapter(ArrayList(), requireContext())


        val mLayoutManager: RecyclerView.LayoutManager = GridLayoutManager(requireActivity(), 2)
        binding!!.topStoriesRv.layoutManager = mLayoutManager
        binding!!.topStoriesRv.itemAnimator = DefaultItemAnimator()
        binding!!.topStoriesRv.adapter = newsAdapter
        binding!!.topStoriesRv.setHasFixedSize(true)

        binding!!.newsViewAll.setOnClickListener { newsAllClick!!.onNewsAllClick(3) }
        presenter.getFeaturedMatches()
        presenter.getShortNews(0, 10)
    }

    interface OnNewsAllClick {
        fun onNewsAllClick(page: Int)
    }

    private var newsAllClick: OnNewsAllClick? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is OnNewsAllClick) {
            newsAllClick = context
        } else {
            throw ClassCastException("$context must implement OnLoadMoreData")
        }
    }

    override fun onSuccess(featuredModelList: List<FeaturedModel>) {
        if (featuredModelList != null && !featuredModelList.isEmpty()) {
            val liveAdapter = LiveAdapter(featuredModelList, context)
            binding!!.featuredMatchesAtHomeRecycler.isSaveEnabled = false
            binding!!.featuredMatchesAtHomeRecycler.adapter = liveAdapter

            TabLayoutMediator(
                binding!!.tabLayout,
                binding!!.featuredMatchesAtHomeRecycler
            ) { tab: TabLayout.Tab?, i10: Int -> configTab(tab, i10) }.attach()
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onSuccessNews(newsModels: List<NewsModel>) {
    /*    if (newsModels.isEmpty()) {
            binding!!.topStoriesLL.visibility = View.GONE
            newsList.clear()
        } else {
            binding!!.topStoriesLL.visibility = View.VISIBLE
            newsList.clear()
            for (i in 0..9) {
                checkNotNull(newsModels)
                newsList.add(newsModels[i])
            }
            newsAdapter!!.setList(newsList)
            newsAdapter!!.notifyDataSetChanged()
        }*/
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onSuccessShortNews(newsModels: List<ShortNewsModel>) {
        if (newsModels.isEmpty()) {
            binding!!.topStoriesLL.visibility = View.GONE
        } else {
            binding!!.topStoriesLL.visibility = View.VISIBLE
            newsAdapter!!.setList(newsModels.toMutableList())
            newsAdapter!!.notifyDataSetChanged()
        }
    }

    @SuppressLint("SetTextI18n")
    class LiveAdapter(private var matches: List<FeaturedModel>, private val context: Context?) :
        RecyclerView.Adapter<LiveAdapter.MyViewHolder>() {
        fun setList(list: List<FeaturedModel>) {
            this.matches = list
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
            val itemView = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_home_fragment_match_card, parent, false)
            return MyViewHolder(itemView)
        }

        override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
            val response = matches[position]

            val requestOptions = RequestOptions()
                .placeholder(R.drawable.placeholder)
                .error(R.drawable.placeholder)
                .dontAnimate()

            Glide.with(context!!)
                .load(Constants.mTeamLogo + response.matchScore[0].teamID)
                .apply(requestOptions)
                .into(holder.homeTeamImg)

            Glide.with(context)
                .load(Constants.mTeamLogo + response.matchScore[1].teamID)
                .apply(requestOptions)
                .into(holder.awayTeamImg)

            holder.matchNumber.text = response.matchNumber
            holder.matchVenue.text = response.venue
            holder.matchStatus.text = response.statusMessage
            holder.matchType.text = response.matchType

            holder.matchCard.setOnClickListener {
                val intent = Intent(context, ActivityLiveMatch::class.java)
                intent.putExtra("matchID", response.matchID)
                intent.putExtra("status", response.matchStatus)
                context.startActivity(intent)
            }

            if (response.matchStatus == "upcoming") {
                holder.matchStatus.visibility = View.GONE
                holder.matchLiveLayout.visibility = View.GONE
                holder.homeTeamName.text = response.matchScore[0].teamFullName
                holder.awayTeamName.text = response.matchScore[1].teamFullName
                holder.layoutWinChance.visibility = View.GONE
                holder.homeTeamScore.visibility = View.GONE
                holder.homeTeamOver.visibility = View.GONE
                holder.awayTeamOver.visibility = View.GONE
                holder.awayTeamScore.visibility = View.GONE
                holder.winningCommentLine.visibility = View.GONE


                if ((response.teamsWinProbability.homeTeamPercentage == null || response.teamsWinProbability.homeTeamPercentage.isEmpty()) &&
                    (response.teamsWinProbability.awayTeamPercentage == null || response.teamsWinProbability.awayTeamPercentage.isEmpty())
                ) {
                    holder.homeWinChance.text = "Will update soon..."
                    holder.homeWinChance.setTextColor(context.resources.getColor(R.color.grey))
                    holder.homeWinChance.isAllCaps = false
                    holder.homeWinChance.background = null

                    holder.homeWinChance.visibility = View.VISIBLE
                    holder.layoutWinChance.visibility = View.VISIBLE
                    holder.viewWinChance.visibility = View.GONE
                    holder.awayWinChance.visibility = View.GONE
                } else {
                    holder.layoutWinChance.visibility = View.VISIBLE
                    holder.homeWinChance.text =
                        response.teamsWinProbability.homeTeamShortName + " - " + response.teamsWinProbability.homeTeamPercentage + "%"

                    holder.awayWinChance.text =
                        response.teamsWinProbability.awayTeamShortName + " - " + response.teamsWinProbability.awayTeamPercentage + "%"
                }
                holder.matchStartTime.visibility = View.VISIBLE
                if (response.startDate != null && !response.startDate.isEmpty()) {
                    val startDate = response.startDate.toLong() - 19800000
                    holder.matchStartTime.text = convertDate(startDate)
                } else {
                    holder.matchStartTime.text = "TBA"
                }
            }

            if (response.matchStatus == "completed") {
                holder.matchStatus.visibility = View.VISIBLE
                holder.matchStartTime.visibility = View.GONE
                holder.layoutWinChance.visibility = View.GONE
                holder.winningCommentLine.visibility = View.VISIBLE
                holder.matchStatus.text = response.matchResult

                if (response.winningTeamID != null) {
                    if (response.winningTeamID == response.matchScore[0].teamID) {
                        holder.homeTeamName.setTextColor(context.resources.getColor(R.color.primary_text))
                        holder.homeTeamScore.setTextColor(context.resources.getColor(R.color.primary_text))
                        holder.homeTeamOver.setTextColor(context.resources.getColor(R.color.primary_text))
                    } else {
                        holder.homeTeamName.setTextColor(context.resources.getColor(R.color.secondary_txt))
                        holder.homeTeamScore.setTextColor(context.resources.getColor(R.color.secondary_txt))
                        holder.homeTeamOver.setTextColor(context.resources.getColor(R.color.secondary_txt))
                    }

                    if (response.winningTeamID == response.matchScore[1].teamID) {
                        holder.awayTeamName.setTextColor(context.resources.getColor(R.color.primary_text))
                        holder.awayTeamScore.setTextColor(context.resources.getColor(R.color.primary_text))
                        holder.awayTeamOver.setTextColor(context.resources.getColor(R.color.primary_text))
                    } else {
                        holder.awayTeamName.setTextColor(context.resources.getColor(R.color.secondary_txt))
                        holder.awayTeamScore.setTextColor(context.resources.getColor(R.color.secondary_txt))
                        holder.awayTeamOver.setTextColor(context.resources.getColor(R.color.secondary_txt))
                    }
                }

                if (response.winningTeamID != null && !response.winningTeamID.isEmpty() && !response.matchScore.isEmpty()) {
                    for (score in response.matchScore) {
                        if (response.winningTeamID == score.teamID) {
                            holder.winningCommentLine.text = score.teamShortName + " Won"
                            break
                        }
                    }
                } else {
                    if (response.matchResult.lowercase(Locale.getDefault()).contains("tied")) {
                        holder.winningCommentLine.text = "Match Tied"
                        holder.winningCommentLine.setTextColor(context.resources.getColor(R.color.primary_text))
                    } else if (response.matchResult.lowercase(Locale.getDefault())
                            .contains("draw")
                    ) {
                        holder.winningCommentLine.text = "Match Draw"
                        holder.winningCommentLine.setTextColor(context.resources.getColor(R.color.primary_text))
                    } else if (response.isAbandoned != null && response.isAbandoned) {
                        holder.winningCommentLine.text = "Abandoned"
                        holder.winningCommentLine.setTextColor(context.resources.getColor(R.color.live_team_score))
                    }
                }

                holder.homeTeamName.text = response.matchScore[0].teamShortName.replace("-", "")
                for (i in response.matchScore[0].teamScore.indices) {
                    holder.homeTeamOver.text =
                        "(" + response.matchScore[0].teamScore[i].overs.replace(".0", "") + " Ov)"
                    if (response.matchScore[0].teamScore[i].runsScored != null && response.matchScore[0].teamScore[i].runsScored.isNotEmpty()) {
                        holder.homeTeamScore.text =
                            response.matchScore[0].teamScore[i].runsScored + "-" + response.matchScore[0].teamScore[i].wickets
                    } else {
                        holder.homeTeamScore.text = "0-0"
                    }
                }

                holder.awayTeamName.text = response.matchScore[1].teamShortName.replace("-", "")
                for (i in response.matchScore[1].teamScore.indices) {
                    holder.awayTeamOver.text =
                        "(" + response.matchScore[1].teamScore[i].overs.replace(".0", "") + " Ov)"
                    if (response.matchScore[1].teamScore[i].runsScored != null && response.matchScore[1].teamScore[i].runsScored.isNotEmpty()) {
                        holder.awayTeamScore.text =
                            response.matchScore[1].teamScore[i].runsScored + "-" + response.matchScore[1].teamScore[i].wickets
                    } else {
                        holder.awayTeamScore.text = "0/0"
                    }
                }

                if (response.matchScore[0].teamScore == null || response.matchScore[0].teamScore.isEmpty()) {
                    holder.homeTeamScore.text = "Yet to Bat"
                }

                if (response.matchScore[1].teamScore == null || response.matchScore[1].teamScore.isEmpty()) {
                    holder.awayTeamScore.text = "Yet to Bat"
                }
            }

            if (response.matchStatus == "live") {
                holder.matchLiveLayout.visibility = View.VISIBLE
                holder.layoutWinChance.visibility = View.GONE
                holder.matchStatus.visibility = View.VISIBLE
                holder.matchStartTime.visibility = View.GONE

                holder.homeTeamName.text = response.matchScore[0].teamShortName.replace("-", "")

                for (i in response.matchScore[0].teamScore.indices) {
                    holder.homeTeamOver.text =
                        "(" + response.matchScore[0].teamScore[i].overs.replace(".0", "") + " Ov)"
                    if (response.matchScore[0].teamScore[i].runsScored != null && !response.matchScore[0].teamScore[i].runsScored.isEmpty()) {
                        holder.homeTeamScore.text =
                            response.matchScore[0].teamScore[i].runsScored + "-" + response.matchScore[0].teamScore[i].wickets
                    } else {
                        holder.homeTeamScore.text = "0-0"
                    }
                }

                if (response.matchScore[0].teamScore != null && response.matchScore[0].teamScore.isNotEmpty()) {
                    for (i in response.matchScore[0].teamScore.indices) {
                        if (response.currentinningsNo == response.matchScore[0].teamScore[i].inning.toString()) {
                            holder.homeBallOrBat.visibility = View.VISIBLE
                            holder.homeBallOrBat.setImageResource(R.drawable.ic_cricket_bat)

                            holder.homeTeamScore.textSize = 17f
                            holder.homeTeamScore.setTextColor(context.resources.getColor(R.color.live_team_score))

                            holder.awayTeamScore.textSize = 14f
                            holder.awayTeamScore.setTextColor(context.resources.getColor(R.color.primary_text))

                            holder.awayBallOrBat.visibility = View.VISIBLE
                            holder.awayBallOrBat.setImageResource(R.drawable.ic_cricket_ball)
                        }
                    }
                }

                if (response.matchScore[1].teamScore != null && !response.matchScore[1].teamScore.isEmpty()) {
                    for (i in response.matchScore[1].teamScore.indices) {
                        if (response.currentinningsNo == response.matchScore[1].teamScore[i].inning.toString()) {
                            holder.awayBallOrBat.visibility = View.VISIBLE
                            holder.awayBallOrBat.setImageResource(R.drawable.ic_cricket_bat)

                            holder.awayTeamScore.textSize = 17f
                            holder.awayTeamScore.setTextColor(context.resources.getColor(R.color.live_team_score))

                            holder.homeTeamScore.textSize = 14f
                            holder.homeTeamScore.setTextColor(context.resources.getColor(R.color.primary_text))

                            holder.homeBallOrBat.visibility = View.VISIBLE
                            holder.homeBallOrBat.setImageResource(R.drawable.ic_cricket_ball)
                        }
                    }
                }

                holder.awayTeamName.text = response.matchScore[1].teamShortName.replace("-", "")

                for (i in response.matchScore[1].teamScore.indices) {
                    holder.awayTeamOver.text =
                        "(" + response.matchScore[1].teamScore[i].overs.replace(".0", "") + " Ov)"
                    if (response.matchScore[1].teamScore[i].runsScored != null && response.matchScore[1].teamScore[i].runsScored.isNotEmpty()) {
                        holder.awayTeamScore.text =
                            response.matchScore[1].teamScore[i].runsScored + "-" + response.matchScore[1].teamScore[i].wickets
                    } else {
                        holder.awayTeamScore.text = "0/0"
                    }
                }
                if (response.statusMessage.contains("Stumps")) {
                    holder.matchLiveLayout.visibility = View.GONE
                    holder.winningCommentLine.visibility = View.VISIBLE
                    holder.winningCommentLine.text = "Stumps"
                    holder.winningCommentLine.setTextColor(context.resources.getColor(R.color.paletteDayRed))
                } else if (response.statusMessage.contains("Tea Break")) {
                    holder.matchLiveLayout.visibility = View.GONE
                    holder.winningCommentLine.visibility = View.VISIBLE
                    holder.winningCommentLine.text = "Tea Break"
                    holder.winningCommentLine.setTextColor(context.resources.getColor(R.color.paletteDayRed))
                } else if (response.statusMessage.contains("Lunch Break")) {
                    holder.matchLiveLayout.visibility = View.GONE
                    holder.winningCommentLine.visibility = View.VISIBLE
                    holder.winningCommentLine.text = "Lunch Break"
                    holder.winningCommentLine.setTextColor(context.resources.getColor(R.color.paletteDayRed))
                } else {
                    holder.matchLiveLayout.visibility = View.VISIBLE
                }
            }
        }

        override fun getItemCount(): Int {
            return matches.size
        }

        class MyViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            var matchCard: RelativeLayout = view.findViewById(R.id.matchCard)
            var matchNumber: AppCompatTextView = view.findViewById(R.id.matchNumber)
            var matchVenue: AppCompatTextView = view.findViewById(R.id.matchVenue)
            var homeTeamName: AppCompatTextView = view.findViewById(R.id.homeTeamName)
            var homeTeamScore: AppCompatTextView = view.findViewById(R.id.homeTeamScore)
            var homeTeamOver: AppCompatTextView = view.findViewById(R.id.homeTeamOver)
            var awayTeamName: AppCompatTextView = view.findViewById(R.id.awayTeamName)
            var awayTeamScore: AppCompatTextView = view.findViewById(R.id.awayTeamScore)
            var awayTeamOver: AppCompatTextView = view.findViewById(R.id.awayTeamOver)
            var matchStatus: AppCompatTextView = view.findViewById(R.id.matchStatus)
            var matchType: AppCompatTextView = view.findViewById(R.id.matchType)
            var homeTeamImg: CircleImageView = view.findViewById(R.id.homeTeamImg)
            var awayTeamImg: CircleImageView = view.findViewById(R.id.awayTeamImg)
            var homeBallOrBat: AppCompatImageView = view.findViewById(R.id.homeBallOrBat)
            var awayBallOrBat: AppCompatImageView = view.findViewById(R.id.awayBallOrBat)
            var matchStartTime: AppCompatTextView = view.findViewById(R.id.matchStartTime)
            var homeWinChance: AppCompatTextView = view.findViewById(R.id.homeWinChance)
            var awayWinChance: AppCompatTextView = view.findViewById(R.id.awayWinChance)
            var winningCommentLine: AppCompatTextView = view.findViewById(R.id.winningCommentLine)
            var viewWinChance: View = view.findViewById(R.id.viewWinChance)
            var layoutWinChance: LinearLayoutCompat = view.findViewById(R.id.layoutWinChance)
            var matchLiveLayout: LinearLayoutCompat = view.findViewById(R.id.matchLiveLayout)
        }

        private fun convertDate(startDate: Long): String {
            val sdf = SimpleDateFormat("dd LLL yyyy\nhh:mm a", Locale.getDefault())
            return sdf.format(Date(startDate))
        }
    }

    companion object {
        fun configTab(tab: TabLayout.Tab?, i10: Int) {
        }
    }
}
