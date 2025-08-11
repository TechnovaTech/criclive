/*
 * *********************************************************************
 *  * CrickTime
 *  * 
 *  * Created by Pronab Sen Gupta on 8/17/24, 9:59 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/17/24, 9:59 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.fragments.match_details

import android.animation.ObjectAnimator
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.work.WorkRequest
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.data.models.matchDetails.commentary.CommentaryModel
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.Batting
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.Datum
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.Last12Ball
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.MatchLiveModel
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.Over
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.TeamsWinProbability
import com.nextzen.cricketbuzz.databinding.FragmentMatchLiveBinding
import com.nextzen.cricketbuzz.databinding.ItemMatchInfoBattingPlayerCardBinding
import com.nextzen.cricketbuzz.databinding.ItemRecentBallCardBinding
import com.nextzen.cricketbuzz.databinding.ItemRecentBallParentBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.PlayerProfile.ActivityPlayerProfile
import com.nextzen.cricketbuzz.ui.global.adapter.CommentaryAdapter


class FragmentMatchLive: BaseFragment<FragmentMatchLiveBinding>() {
    

    private var recentBallParentAdapter: RecentBallParentAdapter? = null
    private var batsmanAdapter: BatsmanAdapter? = null
    private var scrolTime: Long = 0
    private var commentaryAdapter: CommentaryAdapter? = null
    private var datum: Datum? = null

    override fun getViewBinding(
        inflater: LayoutInflater?,
        container: ViewGroup?
    ): FragmentMatchLiveBinding {
        return FragmentMatchLiveBinding.inflate(inflater!!, container, false)
    }

    override fun initView(view: View?) {


        if (SharedHelper.getKey(requireContext(), Constants.adsNetworkType, "Facebook") == "AdMob") {
            binding.adMobNativeAdsBanner.visibility = View.VISIBLE
            binding.nativeAdsBanner.visibility = View.GONE
            binding.adMobNativeAdsBanner.loadNativeAd(Constants.HOME_NATIVE_BANNER_AD_ID)
        } else {
            binding.adMobNativeAdsBanner.visibility = View.GONE
            binding.nativeAdsBanner.visibility = View.VISIBLE
            binding.nativeAdsBanner.loadNativeBannerAd(Constants.HOME_NATIVE_BANNER_AD_ID)
        }


        recentBallParentAdapter = RecentBallParentAdapter(ArrayList(), requireContext())
     //   val mLayoutManager: RecyclerView.LayoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.liveRecentRecycler.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.liveRecentRecycler.itemAnimator = DefaultItemAnimator()
        binding.liveRecentRecycler.adapter = recentBallParentAdapter
        binding.liveRecentRecycler.setHasFixedSize(false)
        binding.liveRecentRecycler.isNestedScrollingEnabled = true


        batsmanAdapter = BatsmanAdapter(ArrayList(), requireContext())
        binding.liveBattingRecycler.setLayoutManager(LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false))
        binding.liveBattingRecycler.setItemAnimator(DefaultItemAnimator())
        binding.liveBattingRecycler.setAdapter(batsmanAdapter)
        binding.liveBattingRecycler.setHasFixedSize(true)

        commentaryAdapter = CommentaryAdapter(requireContext(), ArrayList())
        binding.commentaryRv.setLayoutManager(LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false))
        binding.commentaryRv.setItemAnimator(DefaultItemAnimator())
        binding.commentaryRv.setAdapter(commentaryAdapter)
        binding.commentaryRv.setHasFixedSize(false)

        /* binding.liveRecentRecycler.addOnLayoutChangeListener { _, _, _, _, _, _, _, _, _ ->
             binding.liveRecentRecycler.scrollToPosition(recentBallParentAdapter!!.itemCount - 1)
             binding.liveRecentRecycler.removeOnLayoutChangeListener(this)
         }*/
    }

    @SuppressLint("NotifyDataSetChanged", "ClickableViewAccessibility", "SetTextI18n")
    fun setData(liveModel: MatchLiveModel?){

        try {
            if (liveModel != null){

                if (liveModel.miniScoreCard != null && !liveModel.miniScoreCard.data.isNullOrEmpty()){
                    datum = liveModel.miniScoreCard.data.first()
                }

                if (liveModel.miniScoreCard != null && !liveModel.miniScoreCard.batting.isNullOrEmpty()) {
                    binding.liveBattingRecycler.visibility = View.VISIBLE
                    binding.liveViewBatting.visibility = View.VISIBLE
                    batsmanAdapter!!.setList(liveModel.miniScoreCard.batting)
                    batsmanAdapter!!.notifyDataSetChanged()
                    binding.livePartnership.text = liveModel.miniScoreCard.partnership

                } else {
                    binding.liveBattingRecycler.visibility = View.GONE
                    binding.liveViewBatting.visibility = View.GONE
                }

                if (datum != null && datum!!.playerOfTheMatchdDetails != null && !datum!!.playerOfTheMatch.isNullOrEmpty()){
                    binding.liveViewManOfTheMatchLayout.visibility = View.VISIBLE

                    Glide.with(requireContext())
                        .load(Constants.mPlayerLogo + datum!!.playerOfTheMatchdDetails.playerID)
                        .apply(
                            RequestOptions()
                                .placeholder(R.drawable.player_placeholder)
                                .error(R.drawable.player_placeholder)
                                .dontAnimate()
                        )
                        .into(binding.liveViewManOfTheMatchPlayerImage)
                    binding.liveViewManOfTheMatchPlayerName.setOnClickListener {
                        val intent = Intent(requireContext(), ActivityPlayerProfile::class.java)
                        intent.putExtra("playerId", datum!!.playerOfTheMatchdDetails.playerID)
                        intent.putExtra("playerName", datum!!.playerOfTheMatchdDetails.playerName)
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        requireContext().startActivity(intent)
                    }


                    binding.liveViewManOfTheMatchPlayerName.text = datum!!.playerOfTheMatchdDetails.playerName
                    binding.liveViewManOfTheMatchPlayerTeamName.text = datum!!.matchScore.filter { it.teamID == datum!!.playerOfTheMatchdDetails.playerTeamID }.first().teamFullName
                } else {
                    binding.liveViewManOfTheMatchLayout.visibility = View.GONE
                }


                if (liveModel.miniScoreCard != null && !liveModel.miniScoreCard.bowling.isNullOrEmpty()){
                    binding.livePlayerBowlingLayout.visibility = View.VISIBLE
                    binding.liveBowlerName.text = liveModel.miniScoreCard.bowling[0].playerName
                    binding.liveBowlerWicketsRuns.text = liveModel.miniScoreCard.bowling[0].wickets + "-" + liveModel.miniScoreCard.bowling[0].runsConceeded
                    binding.liveBowlerEconomy.text = liveModel.miniScoreCard.bowling[0].economy
                    binding.liveBowlerOvers.text = liveModel.miniScoreCard.bowling[0].overs
                    Glide.with(requireContext())
                        .load(Constants.mPlayerLogo + liveModel.miniScoreCard.bowling[0].playerID)
                        .apply(
                            RequestOptions()
                                .placeholder(R.drawable.player_placeholder)
                                .error(R.drawable.player_placeholder)
                                .dontAnimate()
                        )
                        .into(binding.liveBowlingPlayerImage)


                    binding.liveBowlerName.setOnClickListener {
                        val intent = Intent(requireContext(), ActivityPlayerProfile::class.java)
                        intent.putExtra("playerId", liveModel.miniScoreCard.bowling[0].playerID)
                        intent.putExtra("playerName", liveModel.miniScoreCard.bowling[0].playerName)
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        requireContext().startActivity(intent)
                    }

                } else {
                    binding.livePlayerBowlingLayout.visibility = View.GONE
                }


                if (liveModel.last12Balls != null && liveModel.last12Balls.isNotEmpty()){
                    binding.liveRecentRecycler.visibility = View.VISIBLE
                    recentBallParentAdapter!!.setList(liveModel.last12Balls)
                    recentBallParentAdapter!!.notifyDataSetChanged()


                    binding.liveRecentRecycler.setOnTouchListener { view, motionEvent ->
                        val scrollTo: Boolean = scrollToLast(view, motionEvent)
                        scrollTo
                    }
                    if (System.currentTimeMillis() - scrolTime > WorkRequest.MIN_BACKOFF_MILLIS && liveModel.last12Balls.isNotEmpty()) {
                        binding.liveRecentRecycler.scrollToPosition(liveModel.last12Balls.size - 1)
                    }
                } else {
                    binding.liveRecentRecycler.visibility = View.GONE
                    // binding.liveRecentRecycler.scrollToPosition(last12Ball.size -1)
                }


                if (liveModel.miniScoreCard != null &&liveModel.miniScoreCard.data.isNotEmpty() && liveModel.miniScoreCard.data.first().matchStatus == "live"){

                    val datum = liveModel.miniScoreCard.data.first();

                    if(datum.superOver){
                        binding.liveViewSuperover.visibility = View.VISIBLE

                        binding.liveTeam1SuperoverName.text = datum.matchScore.first().teamShortName.replace("-", "")
                        binding.liveTeam1SuperoverScore.text = datum.matchScore.first().teamScore.first().runsScored + "-" + datum.matchScore.first().teamScore.first().wickets
                        binding.liveTeam1SuperoverOver.text = datum.matchScore.first().teamScore.first().overs

                        binding.liveTeam2SuperoverName.text = datum.matchScore.last().teamShortName.replace("-", "")
                        binding.liveTeam2SuperoverScore.text = datum.matchScore.last().teamScore.first().runsScored + "-" + datum.matchScore.last().teamScore.first().wickets
                        binding.liveTeam2SuperoverOver.text = datum.matchScore.last().teamScore.first().overs
                    } else {
                        binding.liveViewSuperover.visibility = View.GONE
                    }
                } else {
                    binding.liveViewSuperover.visibility = View.GONE
                }


                if (liveModel.miniScoreCard != null && datum != null && datum!!.matchStatus == "live"){
                    if (datum!!.teamsWinProbability != null){

                        val teamsWinProbability: TeamsWinProbability = datum!!.teamsWinProbability

                        if (!teamsWinProbability.homeTeamPercentage.isNullOrEmpty() && !teamsWinProbability.awayTeamPercentage.isNullOrEmpty()){
                            binding.matchLiveWinPercentage.visibility = View.VISIBLE
                            binding.matchLiveWinPercentage.setWinPercentages(teamsWinProbability.homeTeamShortName,
                                teamsWinProbability.homeTeamPercentage, teamsWinProbability.awayTeamShortName,
                                teamsWinProbability.awayTeamPercentage, teamsWinProbability.tiePercentage)
                        } else {
                            binding.matchLiveWinPercentage.visibility = View.GONE
                        }
                    } else {
                        binding.matchLiveWinPercentage.visibility = View.GONE
                    }
                } else {
                    binding.matchLiveWinPercentage.visibility = View.GONE
                }

            }
        } catch (e: Exception){
            e.printStackTrace()
        }

    }



    @SuppressLint("NotifyDataSetChanged")
    fun setCommentary(commentaryList: List<CommentaryModel>, type: String){


        if (commentaryList.isEmpty()){
            binding.commentaryRv.visibility = View.GONE

            if (datum != null && datum!!.matchStatus == "live" && datum!!.toss.isNotEmpty()){
                binding.layoutMatchInfoTossLayout.tossCardLay.visibility = View.VISIBLE
                binding.layoutMatchInfoTossLayout.tossComment.text = datum!!.toss
            }


        } else {

            if (commentaryList.first().ballType == "extra" && commentaryList.first().commentary == "Commentary will be available at the start of the match."){
                if (datum != null && datum!!.matchStatus == "live" && datum!!.toss.isNotEmpty()){
                    binding.layoutMatchInfoTossLayout.tossCardLay.visibility = View.VISIBLE
                    binding.layoutMatchInfoTossLayout.tossComment.text = datum!!.toss
                }
            } else {
                binding.layoutMatchInfoTossLayout.tossCardLay.visibility = View.GONE
            }

            binding.commentaryRv.visibility = View.VISIBLE
            commentaryAdapter!!.setList(commentaryList, type)
            commentaryAdapter!!.notifyDataSetChanged()
        }

    }





/*    inner class liveWinPercent : Runnable{

        var percent1: String? = null
        var percent2: String? = null
        var team1: String? = null
        var team2: String? = null

        fun liveWinPercent(percent1: String, percent2: String, team1: String, team2: String){
            this.percent1 = percent1
            this.percent2 = percent2
            this.team1 = team1
            this.team2 = team2
        }


        override fun run() {
           try {

               val width: Float = binding.matchLiveWinPercentage.liveWinProbabBar.width.toFloat()
               val width1: Int = (width * (percent1!!.toInt()/ 100)).toInt()

               try {
                   binding.matchLiveWinPercentage.liveWinProbabBar.layoutTransition.enableTransitionType(4);
               } catch (e2: Exception){
                   e2.printStackTrace()
               }

               val layoutParams: LinearLayout.LayoutParams = LinearLayout.LayoutParams(width1, -1)
               layoutParams.setMargins(0,0,2,0)
               binding.matchLiveWinPercentage.liveWinProbTeam1PerBar.layoutParams = layoutParams




           } catch (e: Exception){
               e.printStackTrace()
           }
        }

    }*/

    private fun scrollToLast(view: View?, motionEvent: MotionEvent?): Boolean {
        scrolTime = System.currentTimeMillis()
        return false
    }

    override fun onDestroyView() {
        super.onDestroyView()
      //  recentBallParentAdapter!!.unregisterAdapterDataObserver(adapterDataObserver)
    }

    inner class RecentBallParentAdapter(list: List<Last12Ball>, context: Context) : RecyclerView.Adapter<RecentBallParentAdapter.MyViewHolder>() {
        private var responseList: List<Last12Ball>
        var overs: List<Over>? = null
        var thisContext: Context


        init {
            this.responseList = list
            this.thisContext = context
        }
        fun setList(list: List<Last12Ball>) {
            this.responseList = list
        }
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
            val inflater = LayoutInflater.from(parent.context)
            val binding: ItemRecentBallParentBinding = ItemRecentBallParentBinding.inflate(inflater, parent, false)
            return MyViewHolder(binding)
        }

        @SuppressLint("SetTextI18n", "NotifyDataSetChanged")
        override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
            val response: Last12Ball = responseList[position]

            holder.binding.last12ballOverName.text = response.overNumber.toString() + "\nOver"
            
            val adapter = RecentBallRunsAdapter(ArrayList(), thisContext)
            
            val mLayoutManager: RecyclerView.LayoutManager = LinearLayoutManager(thisContext, LinearLayoutManager.HORIZONTAL, false)
            holder.binding.last12BallRvRuns.layoutManager = mLayoutManager
            holder.binding.last12BallRvRuns.itemAnimator = DefaultItemAnimator()
            holder.binding.last12BallRvRuns.adapter = adapter
            holder.binding.last12BallRvRuns.setHasFixedSize(false)
            holder.binding.last12BallRvRuns.isNestedScrollingEnabled = true

            if (response.over.isNotEmpty() && response.over != null) {
                adapter.setList(response.over)
                adapter.notifyDataSetChanged()
            }

        }

        override fun getItemCount(): Int {
            return responseList.size
        }

        inner class MyViewHolder internal constructor(binding: ItemRecentBallParentBinding) : RecyclerView.ViewHolder(binding.root) {
           val binding: ItemRecentBallParentBinding = binding
        }
    }

    inner class RecentBallRunsAdapter(private var overList: List<Over>, var thisContext: Context) : RecyclerView.Adapter<RecentBallRunsAdapter.MyViewHolderOver>() {
      
        fun setList(list: List<Over>) {
            this.overList = list
        }

        private fun translation(targetView: View) {
            val ofFloat = ObjectAnimator.ofFloat(targetView, "translationY", -100.0f, 30.0f, 0.0f)
            ofFloat.startDelay = 100L
            ofFloat.setDuration(1500L)
            ofFloat.repeatCount = 0
            ofFloat.start()
        }
        
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolderOver {
            val inflater = LayoutInflater.from(parent.context)
            val binding: ItemRecentBallCardBinding = ItemRecentBallCardBinding.inflate(inflater, parent, false)
            return MyViewHolderOver(binding)
        }

        @SuppressLint("UseCompatLoadingForDrawables", "SetTextI18n")
        override fun onBindViewHolder(holder: MyViewHolderOver, position: Int) {
            val over = overList[position]

            if (over.type == "four") {
                holder.binding.last24BallsOverTv.text = over.runs
                holder.binding.last24BallsOverTv.setTextColor(thisContext.resources.getColor(R.color.white))
                holder.binding.last24BallsOverTv.background = thisContext.resources.getDrawable(R.drawable.green_circle)
            } else if (over.type == "six") {
                holder.binding.last24BallsOverTv.text = over.runs
                holder.binding.last24BallsOverTv.setTextColor(thisContext.resources.getColor(R.color.white))
                holder.binding.last24BallsOverTv.background = thisContext.resources.getDrawable(R.drawable.orange_circle)
            } else if (over.type == "leg bye") {
                holder.binding.last24BallsOverTv.text = "LB"
                holder.binding.last24BallsOverTv.setTextColor(thisContext.resources.getColor(R.color.primary_recent_ball_text))
                holder.binding.last24BallsOverTv.background = thisContext.resources.getDrawable(R.drawable.primary_circle)
            } else if (over.type == "wide") {
                holder.binding.last24BallsOverTv.text = "WD"
                holder.binding.last24BallsOverTv.setTextColor(thisContext.resources.getColor(R.color.primary_recent_ball_text))
                holder.binding.last24BallsOverTv.background = thisContext.resources.getDrawable(R.drawable.primary_circle)
            } else if (over.type == "no ball") {
                holder.binding.last24BallsOverTv.text = over.runs + "NB"
                holder.binding.last24BallsOverTv.setTextColor(thisContext.resources.getColor(R.color.primary_recent_ball_text))
                holder.binding.last24BallsOverTv.background = thisContext.resources.getDrawable(R.drawable.primary_circle)
            } else if (over.isWicket.equals("true")) {
                holder.binding.last24BallsOverTv.text = "W"
                holder.binding.last24BallsOverTv.setTextColor(thisContext.resources.getColor(R.color.white))
                holder.binding.last24BallsOverTv.background = thisContext.resources.getDrawable(R.drawable.red_circle)
            } else if (over.type.isEmpty()) {
                holder.binding.last24BallsOverTv.text = over.runs
                holder.binding.last24BallsOverTv.setTextColor(thisContext.resources.getColor(R.color.primary_recent_ball_text))
                holder.binding.last24BallsOverTv.background = thisContext.resources.getDrawable(R.drawable.primary_circle)
            } else {
                holder.binding.last24BallsOverTv.text = over.runs
                holder.binding.last24BallsOverTv.setTextColor(thisContext.resources.getColor(R.color.primary_recent_ball_text))
                holder.binding.last24BallsOverTv.background = thisContext.resources.getDrawable(R.drawable.primary_circle)
            }

            if (over.isLastBall.equals("true")) {
                holder.binding.last24BallsOverSeparatorView.visibility = View.VISIBLE
            } else {
                holder.binding.last24BallsOverSeparatorView.visibility = View.GONE
            }

           /* if (overList[position].isLastBall !== "true" && position + 7 >= overList.size) {
                translation(holder.binding.last24BallsOverTv)
            } else {
                holder.binding.last24BallsOverTv.clearAnimation()
            }*/
        }

        override fun getItemCount(): Int {
            return overList.size
        }

        inner class MyViewHolderOver internal constructor(binding: ItemRecentBallCardBinding) : RecyclerView.ViewHolder(binding.root) {
            val binding: ItemRecentBallCardBinding = binding
        }
    }

    inner class BatsmanAdapter(list: List<Batting>, context: Context) : RecyclerView.Adapter<BatsmanAdapter.MyViewHolder>() {
        private var battingList: List<Batting>
        var thisContext: Context

        init {
            this.battingList = list
            this.thisContext = context
        }

        fun setList(list: List<Batting>) {
            this.battingList = list
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
            val inflater = LayoutInflater.from(parent.context)
            val binding: ItemMatchInfoBattingPlayerCardBinding = ItemMatchInfoBattingPlayerCardBinding.inflate(inflater, parent, false)
            return MyViewHolder(binding)
        }

        @SuppressLint("SetTextI18n")
        override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
            val batting: Batting = battingList[position]

            holder.binding.livePlayerName.text = batting.playerName
            holder.binding.livePlayerRuns.text = batting.runs
            holder.binding.livePlayerBalls.text = "(${batting.playerMatchBalls})"
            holder.binding.livePlayerSix.text = batting.sixes
            holder.binding.livePlayerFour.text = batting.fours
            holder.binding.livePlayerSr.text = batting.playerMatchStrikeRate

            if (batting.playerOnStrike) {
                holder.binding.livePlayer1BatIcon.visibility = View.VISIBLE
            } else {
                holder.binding.livePlayer1BatIcon.visibility = View.GONE
            }
            Glide.with(context!!)
                .load(Constants.mPlayerLogo + batting.playerID)
                .apply(
                    RequestOptions()
                        .placeholder(R.drawable.player_placeholder)
                        .error(R.drawable.player_placeholder)
                        .dontAnimate()
                )
                .into(holder.binding.livePlayerImage)

            holder.binding.livePlayerLayout.setOnClickListener {
                val intent = Intent(thisContext, ActivityPlayerProfile::class.java)
                intent.putExtra("playerId", batting.playerID)
                intent.putExtra("playerName", batting.playerName)
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                thisContext.startActivity(intent)
            }

            if (itemCount > 1 && position == 0){
                holder.binding.batsmanLayoutDivider.visibility = View.VISIBLE
            } else {
                holder.binding.batsmanLayoutDivider.visibility = View.GONE
            }

        }

        override fun getItemCount(): Int {
            return battingList.size
        }

        inner class MyViewHolder internal constructor(binding: ItemMatchInfoBattingPlayerCardBinding) : RecyclerView.ViewHolder(binding.root) {

            val binding: ItemMatchInfoBattingPlayerCardBinding = binding
        }
    }


}