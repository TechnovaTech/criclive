/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/18/24, 10:02 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/18/24, 10:02 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.global.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.data.models.matchDetails.commentary.CommentaryModel
import com.nextzen.cricketbuzz.databinding.ItemCommentaryBallTypeBinding
import com.nextzen.cricketbuzz.databinding.ItemCommentaryExtraCardBinding
import com.nextzen.cricketbuzz.databinding.ItemCommentaryNoItemBinding
import com.nextzen.cricketbuzz.databinding.ItemCommentaryPlayerDismissalCardBinding
import com.nextzen.cricketbuzz.databinding.ItemCommentarySummaryBinding
import com.nextzen.cricketbuzz.databinding.ItemCommentaryTeamInngsCardBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.PlayerProfile.ActivityPlayerProfile

class CommentaryAdapter(private var context: Context, private var list: List<CommentaryModel>) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var items: List<CommentaryModel> = list
    private var type: String = ""

    fun setList(list: List<CommentaryModel>, type: String) {
        this.items = list
        this.type = type
    }

    override fun getItemCount(): Int {
        return items.size
    }

    override fun getItemViewType(position: Int): Int {
        return if (items[position].ballType == "extra"){
            1
        } else if (items[position].ballType == "summary"){
            2
        } else if (items[position].ballType == "ball"){
            3
        } else if (items[position].ballType == "wicketWidget"){
            4
        } else if (items[position].ballType == "IS"){
            5
        } else {
            6
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        if (viewType == 1){
            val binding = ItemCommentaryExtraCardBinding.inflate(inflater, parent, false)
            return CommentaryExtraCardViewHolder(binding)
        } else if (viewType == 2){
            val binding = ItemCommentarySummaryBinding.inflate(inflater, parent, false)
            return CommentarySummaryViewHolder(binding)
        }  else if (viewType == 3){
            val binding = ItemCommentaryBallTypeBinding.inflate(inflater, parent, false)
            return CommentaryBallTypeViewHolder(binding)
        }  else if (viewType == 4){
            val binding = ItemCommentaryPlayerDismissalCardBinding.inflate(inflater, parent, false)
            return CommentaryPlayerDismissalCardViewHolder(binding)
        }  else if (viewType == 5){
            val binding = ItemCommentaryTeamInngsCardBinding.inflate(inflater, parent, false)
            return CommentaryTeamInngsCardViewHolder(binding)
        }
        val binding = ItemCommentaryNoItemBinding.inflate(inflater, parent, false)
        return NoItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {

        if (holder.itemViewType == 1){
            return showExtraCard((holder as CommentaryExtraCardViewHolder), position)
        } else if (holder.itemViewType == 2){
            return showSummaryCard((holder as CommentarySummaryViewHolder), position)
        }  else if (holder.itemViewType == 3){
            return showBallType((holder as CommentaryBallTypeViewHolder), position)
        }  else if (holder.itemViewType == 4){
            return showPlayerDismissalCard((holder as CommentaryPlayerDismissalCardViewHolder), position)
        } else if (holder.itemViewType == 5){
            return showTeamInngsCard((holder as CommentaryTeamInngsCardViewHolder), position)
        }

    }

    private fun onPlayerClick(playerId: String, playerName: String){
        val intent = Intent(context, ActivityPlayerProfile::class.java)
        intent.putExtra("playerId", playerId)
        intent.putExtra("playerName", playerName)
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)
    }

    private fun getOrdinalNumber(number: Int): String {
        return when {
            number % 100 in 11..13 -> "${number}th"
            number % 10 == 1 -> "${number}st"
            number % 10 == 2 -> "${number}nd"
            number % 10 == 3 -> "${number}rd"
            else -> "${number}th"
        }
    }
    // 1 EXTRA CARD
    class CommentaryExtraCardViewHolder(binding: ItemCommentaryExtraCardBinding) : RecyclerView.ViewHolder(binding.root) {
        val binding: ItemCommentaryExtraCardBinding = binding
    }
    private fun showExtraCard(holder: RecyclerView.ViewHolder, position: Int){
        val binding = (holder as CommentaryExtraCardViewHolder).binding

        binding.commentaryTxt.text = items[position].commentary
    }

    // 2 EXTRA CARD
    class CommentarySummaryViewHolder(binding: ItemCommentarySummaryBinding) : RecyclerView.ViewHolder(binding.root) {
        val binding: ItemCommentarySummaryBinding = binding
    }
    @SuppressLint("SetTextI18n")
    private fun showSummaryCard(holder: RecyclerView.ViewHolder, position: Int){
        val binding = (holder as CommentarySummaryViewHolder).binding
        if (type == "Hundred" && items[position].over.contains(".5")){
            val over = items[position].over.toFloat() + 0.5
            holder.binding.cmtryOverOver.text = over.toString().replace(".0", "") + "th FIVE"
        } else {
            holder.binding.cmtryOverOver.text = items[position].over.replace(".6", " th")
        }
        holder.binding.cmtryOverRuns.text = items[position].balls.filter { it.runs.toIntOrNull() != null  }.sumOf { it.runs.toInt() }.toString() + " Runs"
        holder.binding.teamScore.text = items[position].score.toString()
        if (items[position].batsmen.size > 1){
            holder.binding.cmtryOverP1Name.text = items[position].batsmen.first().batsmanName
            holder.binding.cmtryOverP1Score.text = items[position].batsmen.first().runs + "(${items[position].batsmen.first().balls})"

            holder.binding.cmtryOverP2Name.text = items[position].batsmen.last().batsmanName
            holder.binding.cmtryOverP2Score.text = items[position].batsmen.last().runs + "(${items[position].batsmen.last().balls})"
        } else {
            holder.binding.cmtryOverP1Name.text = items[position].batsmen.first().batsmanName
            holder.binding.cmtryOverP1Score.text = items[position].batsmen.first().runs + "(${items[position].batsmen.first().balls})"
        }

        holder.binding.cmtryOverBowler.text = items[position].bowler.first().bowlerName
        holder.binding.cmtryOverBowlerStat.text = items[position].bowler.first().wickets + "-" + items[position].bowler.first().runs + "(${items[position].bowler.first().overs} Ov)"

    }

    // 3 BALL TYPE
    class CommentaryBallTypeViewHolder(binding: ItemCommentaryBallTypeBinding) : RecyclerView.ViewHolder(binding.root) {
        val binding: ItemCommentaryBallTypeBinding = binding
    }
    @SuppressLint("SetTextI18n", "UseCompatLoadingForDrawables")
    private fun showBallType(holder: RecyclerView.ViewHolder, position: Int){
        val binding = (holder as CommentaryBallTypeViewHolder).binding
        if (items[position].runs == "4") {
            holder.binding.cmtryBallScore.text = items[position].runs
            holder.binding.cmtryBallScore.setTextColor(context.resources.getColor(R.color.white))
            holder.binding.cmtryBallScore.background = context.resources.getDrawable(R.drawable.green_circle)
        } else if (items[position].runs == "6") {
            holder.binding.cmtryBallScore.text = items[position].runs
            holder.binding.cmtryBallScore.setTextColor(context.resources.getColor(R.color.white))
            holder.binding.cmtryBallScore.background = context.resources.getDrawable(R.drawable.orange_circle)
        } else if (items[position].runs == "0W") {
            holder.binding.cmtryBallScore.text = "W"
            holder.binding.cmtryBallScore.setTextColor(context.resources.getColor(R.color.white))
            holder.binding.cmtryBallScore.background = context.resources.getDrawable(R.drawable.red_circle)
        } else {
            holder.binding.cmtryBallScore.text = items[position].runs
            holder.binding.cmtryBallScore.setTextColor(context.resources.getColor(R.color.primary_recent_ball_text))
            holder.binding.cmtryBallScore.background = context.resources.getDrawable(R.drawable.primary_circle)
        }

        if (type == "Hundred"){
            holder.binding.cmtryBallOver.text = items[position].over + "b"
        } else {
            holder.binding.cmtryBallOver.text = items[position].over
        }

        holder.binding.cmtryBallC2.text = items[position].commentary
    }

    // 4 PLAYER DISMISSAL CARD
    class CommentaryPlayerDismissalCardViewHolder(binding: ItemCommentaryPlayerDismissalCardBinding) : RecyclerView.ViewHolder(binding.root) {
        val binding: ItemCommentaryPlayerDismissalCardBinding = binding
    }
    @SuppressLint("SetTextI18n")
    private fun showPlayerDismissalCard(holder: RecyclerView.ViewHolder, position: Int){
        val binding = (holder as CommentaryPlayerDismissalCardViewHolder).binding

        if (items[position].playerDetails != null && items[position].playerDetails.playerID != null){

            holder.binding.playerDismissalLayoutParent.visibility = View.VISIBLE


            holder.binding.dismissalNameScoreLayout.setOnClickListener {
                onPlayerClick(items[position].playerDetails.playerID, items[position].playerDetails.playerShortName)
            }

            Glide.with(context)
                .load(Constants.mPlayerLogo + items[position].playerDetails.playerID)
                .apply(
                    RequestOptions()
                        .placeholder(R.drawable.player_placeholder)
                        .error(R.drawable.player_placeholder)
                        .dontAnimate()
                )
                .into(holder.binding.playerDismissalImg)

            holder.binding.dismissalPlayerName.text = items[position].playerDetails.playerShortName
            holder.binding.dismissalPlayerScore.text = items[position].playerDetails.playerMatchRuns + "(${items[position].playerDetails.playerMatchBalls})"
            holder.binding.wicketNumberTxt.text = getOrdinalNumber(items[position].playerDetails.wicketNo.toString().toInt())
            holder.binding.dismissedPlayerFourSix.text = items[position].playerDetails.playerMatchFours + "/" + items[position].playerDetails.playerMatchSixes
            holder.binding.dismissedPlayerSr.text = items[position].playerDetails.playerMatchStrikeRate.toString()
            holder.binding.bowledBy.text = items[position].playerDetails.playerHowOut
        } else {
            holder.binding.playerDismissalLayoutParent.visibility = View.VISIBLE
            Glide.with(context)
                .load(Constants.mPlayerLogo + items[position].batsmanID)
                .apply(
                    RequestOptions()
                        .placeholder(R.drawable.player_placeholder)
                        .error(R.drawable.player_placeholder)
                        .dontAnimate()
                )
                .into(holder.binding.playerDismissalImg)

            holder.binding.dismissalPlayerName.text = items[position].batsmanName
            holder.binding.bowledBy.text = "b " + items[position].bowlerName
        }



    }

    // 5 TEAM INNINGS CARD
    class CommentaryTeamInngsCardViewHolder(binding: ItemCommentaryTeamInngsCardBinding) : RecyclerView.ViewHolder(binding.root) {
        val binding: ItemCommentaryTeamInngsCardBinding = binding
    }
    @SuppressLint("SetTextI18n")
    private fun showTeamInngsCard(holder: RecyclerView.ViewHolder, position: Int) {
        val binding = (holder as CommentaryTeamInngsCardViewHolder).binding

        holder.binding.teamName.text = items[position].isBattingTeamName

        Glide.with(context)
            .load(Constants.mTeamLogo + items[position].isBattingTeamID)
            .apply(
                RequestOptions()
                    .placeholder(R.drawable.placeholder)
                    .error(R.drawable.placeholder)
                    .dontAnimate()
            )
            .into(holder.binding.teamFlag)

        holder.binding.teamScore.text =
            items[position].isRunsScored + "/" + items[position].isWickets
        holder.binding.teamOver.text = "(${items[position].isOvers})"

        if (!items[position].battingList.isNullOrEmpty()) {
            if (items[position].battingList.size > 1) {
                holder.binding.batting1Name.text = items[position].battingList.first().playerShortName
                holder.binding.batting1Score.text = items[position].battingList.first().playerMatchRuns.toString() + "(${items[position].battingList.first().playerMatchBalls})"
                holder.binding.batting2Name.text = items[position].battingList.last().playerShortName
                holder.binding.batting2Score.text = items[position].battingList.last().playerMatchRuns.toString() + "(${items[position].battingList.last().playerMatchBalls})"

                holder.binding.batting1Name.setOnClickListener {
                    onPlayerClick(items[position].battingList.first().playerID, items[position].battingList.first().playerName)
                }

                holder.binding.batting2Name.setOnClickListener {
                    onPlayerClick(items[position].battingList.last().playerID, items[position].battingList.last().playerName)
                }
            }
        }



        if (!items[position].bowlingList.isNullOrEmpty()) {
            if (items[position].bowlingList.size > 1) {
                holder.binding.bowling1Name.text = items[position].bowlingList.first().playerShortName
                holder.binding.bowling1Score.text = items[position].bowlingList.first().playerWicketsTaken.toString() + " -${items[position].bowlingList.first().playerOversBowled})"
                holder.binding.bowling2Name.text = items[position].bowlingList.last().playerShortName
                holder.binding.bowling2Score.text = items[position].bowlingList.last().playerWicketsTaken.toString() + " -${items[position].bowlingList.last().playerOversBowled})"


                holder.binding.bowling1Name.setOnClickListener {
                    onPlayerClick(items[position].bowlingList.first().playerID, items[position].bowlingList.first().playerName)
                }
                holder.binding.bowling2Name.setOnClickListener {
                    onPlayerClick(items[position].bowlingList.last().playerID, items[position].bowlingList.last().playerName)
                }
            }
        }
    }

    // 6 NO ITEM
    class NoItemViewHolder(binding: ItemCommentaryNoItemBinding) : RecyclerView.ViewHolder(binding.root) {
        val binding: ItemCommentaryNoItemBinding = binding
    }

}

