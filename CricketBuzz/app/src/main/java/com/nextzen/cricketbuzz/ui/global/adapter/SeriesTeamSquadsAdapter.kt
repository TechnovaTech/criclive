/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */
package com.nextzen.cricketbuzz.ui.global.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.appcompat.widget.AppCompatTextView
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.data.models.seriesDetails.team_squads.PlayersArray
import com.nextzen.cricketbuzz.data.models.seriesDetails.team_squads.Squad
import com.nextzen.cricketbuzz.data.models.seriesDetails.team_squads.SquadDatum
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.fragments.series_details.bottom_sheet.BottomSheetSquads
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import de.hdodenhof.circleimageview.CircleImageView
import es.dmoral.toasty.Toasty

class SeriesTeamSquadsAdapter(
    var squadDataList: List<SquadDatum>,
    var matchType: String?,
    var thisContext: Context
) : RecyclerView.Adapter<SeriesTeamSquadsAdapter.MyViewHolder?>() {
    var squadList: List<Squad>? = null


    fun setList(list: List<SquadDatum>, format: String?, context: Context) {
        this.squadDataList = list
        this.matchType = format
        this.thisContext = context
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_series_team_squads_card, parent, false)

        return MyViewHolder(itemView)
    }

    @SuppressLint("SetTextI18n", "NotifyDataSetChanged")
    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val response = squadDataList[position]

        val playersArrays: MutableList<PlayersArray> = ArrayList()


        if (!matchType!!.isEmpty()) {
            for (i in response.squad.indices) {
                if (response.squad[i].matchType == matchType) {
                    playersArrays.addAll(response.squad[i].playersArray)
                }
            }
        }

        holder.teamName.text = response.name
        holder.totalPlayer.text = playersArrays.size.toString() + " Players"

        Glide.with(thisContext)
            .load(Constants.mTeamLogo + response.teamID)
            .apply(
                RequestOptions
                    .placeholderOf(R.drawable.placeholder)
                    .dontAnimate()
                    .error(R.drawable.placeholder)
            )
            .into(holder.teamImg)

        holder.cardItem.setOnClickListener { view: View? ->
            if (!playersArrays.isEmpty()) {
                val gson = Gson()
                val listType = object : TypeToken<List<PlayersArray?>?>() {}.type
                val json = gson.toJson(playersArrays, listType)

                val bottomSheetSquads =
                    BottomSheetSquads().newInstance(json, response.name, response.teamID)
                bottomSheetSquads.show(
                    (thisContext as FragmentActivity).supportFragmentManager,
                    bottomSheetSquads.tag
                )
            } else {
                Toasty.error(thisContext, "No Squads").show()
            }
        }
    }

    override fun getItemCount(): Int {
        return squadDataList.size
    }

    class MyViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val cardItem: LinearLayout = view.findViewById(R.id.card_item)
        val teamName: AppCompatTextView = view.findViewById(R.id.team_name)
        val totalPlayer: AppCompatTextView = view.findViewById(R.id.total_player)
        val teamImg: CircleImageView = view.findViewById(R.id.team_flag)
    }
}

