/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/9/24, 2:50 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/9/24, 2:50 AM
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
import com.nextzen.cricketbuzz.MvpApplication
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.data.models.seriesModel.SeriesModel
import com.nextzen.cricketbuzz.databinding.ItemNativeBannerAdsViewBinding
import com.nextzen.cricketbuzz.databinding.ItemSeriesListViewBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.SeriesDetails.ActivitySeriesDetails


class SeriesAdapter(var responseList: List<SeriesModel>, var context: Context) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val VIEW_ITEM = 0
    private val VIEW_AD = 1

    fun setList(list: List<SeriesModel>) {
        this.responseList = list
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {

        val inflater = LayoutInflater.from(parent.context)
        if (viewType == VIEW_AD) {
            val itemView : ItemNativeBannerAdsViewBinding = ItemNativeBannerAdsViewBinding.inflate(inflater, parent, false)
            return MyAdsView(itemView)
        } else {
            val itemView : ItemSeriesListViewBinding = ItemSeriesListViewBinding.inflate(inflater, parent, false)
            return MyViewHolder(itemView)
        }

    }

    override fun getItemViewType(position: Int): Int {
        return if (position > 1 && (position + 1) % 4 == 1) {
            VIEW_AD
        } else {
            VIEW_ITEM
        }
    }

    override fun getItemCount(): Int {
        return responseList.size
    }

    @SuppressLint("SetTextI18n", "UseCompatLoadingForDrawables")
    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {

        return if (holder.itemViewType == VIEW_ITEM){
            showListCard((holder as MyViewHolder), position)
        } else {
            showFanAds((holder as MyAdsView), position)
        }


    }


    inner class MyViewHolder(binding: ItemSeriesListViewBinding) : RecyclerView.ViewHolder(binding.root) {
        var binding: ItemSeriesListViewBinding = binding
    }

    @SuppressLint("UseCompatLoadingForDrawables", "SetTextI18n")
    fun showListCard(holder: RecyclerView.ViewHolder, position: Int){
        val binding = (holder as MyViewHolder).binding
        val response = responseList[position]

        Glide.with(context)
            .load(Constants.mSeriesLogo + response.tourID)
            .apply(
                RequestOptions()
                    .placeholder(R.drawable.placeholder)
                    .error(R.drawable.placeholder)
                    .dontAnimate()
            )
            .into(holder.binding.ivFlagSeries)

        holder.binding.titleTv.text = response.tourName

        var seriesMatches = 0
        var seriesDate = ""

        if (response.testcount != null) {
            seriesMatches += response.testcount
        }
        if (response.odicount != null) {
            seriesMatches += response.odicount
        }
        if (response.t20count != null) {
            seriesMatches += response.t20count
        }

        holder.binding.noOfMatchesTv.text = "$seriesMatches Matches"

        if (response.seriesStatus == "completed") {
            holder.binding.statusTv.text = "Finished"
            holder.binding.statusTv.setTextColor(context.resources.getColor(R.color.series_finished_status_color))
            holder.binding.statusTv.setBackgroundDrawable(context.resources.getDrawable(R.drawable.series_finished_status_bg))
        }
        if (response.seriesStatus == "upcoming") {
            holder.binding.statusTv.text = "Upcoming"
            holder.binding.statusTv.setTextColor(context.resources.getColor(R.color.series_upcoming_status_color))
            holder.binding.statusTv.setBackgroundDrawable(context.resources.getDrawable(R.drawable.series_upcoming_status_bg))
        }
        if (response.seriesStatus == "live") {
            holder.binding.statusTv.text = "Ongoing"
            holder.binding.statusTv.setTextColor(context.resources.getColor(R.color.series_live_status_color))
            holder.binding.statusTv.setBackgroundDrawable(context.resources.getDrawable(R.drawable.series_live_status_bg))
        }

        if (response.seriesStartDate.isNotEmpty() && response.seriesStartDate != null) {
            val startDate = response.seriesStartDate.toLong() - 19800000
            seriesDate = MvpApplication.convertDate(startDate.toString(), "dd MMMM yyyy")
        } else {
            seriesDate = "TBA"
        }
        if (response.seriesEndDate.isNotEmpty() && response.seriesEndDate != null) {
            val endDate = response.seriesEndDate.toLong() - 19800000
            seriesDate =
                seriesDate + " - " + MvpApplication.convertDate(endDate.toString(), "dd MMMM yyyy")
        } else {
            seriesDate = "$seriesDate - TBA"
        }
        holder.binding.dateTv.text = seriesDate

        holder.binding.itemHolder.setOnClickListener {
            val intent = Intent(context, ActivitySeriesDetails::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            intent.putExtra("seriesDate", holder.binding.dateTv.text.toString())
            intent.putExtra("seriesId", response.tourID)
            intent.putExtra("toolbarTitle", response.tourName)
            context.startActivity(intent)
        }
    }

    inner class MyAdsView(binding: ItemNativeBannerAdsViewBinding) : RecyclerView.ViewHolder(binding.root) {
        var binding: ItemNativeBannerAdsViewBinding = binding
    }

    private fun showFanAds(holder: RecyclerView.ViewHolder, position: Int){
        val binding = (holder as MyAdsView).binding

        if (SharedHelper.getKey(context, Constants.adsNetworkType, "Facebook") == "AdMob") {
            holder.binding.adMobNativeAdsBanner.visibility = View.VISIBLE
            holder.binding.nativeAdsBanner.visibility = View.GONE
            holder.binding.adMobNativeAdsBanner.loadNativeAd(Constants.HOME_NATIVE_BANNER_AD_ID)
        } else {
            holder.binding.adMobNativeAdsBanner.visibility = View.GONE
            holder.binding.nativeAdsBanner.visibility = View.VISIBLE
            holder.binding.nativeAdsBanner.loadNativeBannerAd(Constants.HOME_NATIVE_BANNER_AD_ID)
        }


    }
}