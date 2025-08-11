/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/16/24, 12:20 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/16/24, 12:20 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.fragments.match_details

import android.animation.ObjectAnimator
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nextzen.cricketbuzz.MvpApplication.isPackageExisted
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel.LastFiveMatch
import com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel.MatchDetailsModel
import com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel.PlayingXI
import com.nextzen.cricketbuzz.databinding.FragmentMatchInfoDetailsBinding
import com.nextzen.cricketbuzz.databinding.ItemMatchInfoTeamRecentPerformanceBinding
import com.nextzen.cricketbuzz.databinding.ItemTeamRecentFormMatchCardBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.SeriesDetails.ActivitySeriesDetails
import com.nextzen.cricketbuzz.ui.activity.matchDetails.ActivityLiveMatch
import com.nextzen.cricketbuzz.ui.fragments.match_details.teamSquad.BottomSheetTeamSquad
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.utils.ColorTemplate
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import es.dmoral.toasty.Toasty
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class FragmentMatchDetails: BaseFragment<FragmentMatchInfoDetailsBinding>() {

    override fun getViewBinding(
        inflater: LayoutInflater?,
        container: ViewGroup?
    ): FragmentMatchInfoDetailsBinding {
        return FragmentMatchInfoDetailsBinding.inflate(inflater!!, container, false)
    }

    override fun initView(view: View?) {

        binding.nativeAds.loadNativeAd(Constants.HOME_NATIVE_AD_ID)

        if (SharedHelper.getKey(requireContext(), Constants.adsNetworkType, "Facebook") == "AdMob") {
            binding.adMobNativeAds.visibility = View.VISIBLE
            binding.nativeAds.visibility = View.GONE
            binding.adMobNativeAds.loadNativeAd(Constants.HOME_NATIVE_BANNER_AD_ID)
        } else {
            binding.adMobNativeAds.visibility = View.GONE
            binding.nativeAds.visibility = View.VISIBLE
            binding.nativeAds.loadNativeAd(Constants.HOME_NATIVE_AD_ID)
        }

        venueChart()
    }
    private fun convertDate(startDate: Long): String {
        val sdf = SimpleDateFormat("dd LLL yyyy h:mm a", Locale.getDefault())
        return sdf.format(Date(startDate))
    }

    @SuppressLint("SetTextI18n", "NotifyDataSetChanged", "ResourceType")
    fun setData(matchDetails: MatchDetailsModel?){

        if (matchDetails != null){

            if (matchDetails.seriesName != null){
                binding.layoutSeriesCard.seriesCardParent.visibility = View.VISIBLE
                binding.layoutSeriesCard.seriesName.text = matchDetails.seriesName
                binding.layoutSeriesCard.matchNo.text = matchDetails.homeTeamShortName.replace("-", "") + " vs " + matchDetails.awayTeamShortName.replace("-", "")

                Glide.with(this)
                    .load(Constants.mSeriesLogo + matchDetails.seriesID)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.placeholder)
                            .dontAnimate()
                            .error(R.drawable.placeholder)
                    )
                    .into(binding.layoutSeriesCard.seriesImage)

                binding.matchInfoSeries.matchInfoSeriesCardParent.visibility = View.VISIBLE
                val startDateCurrent: Long = matchDetails.date.toLong() - 19800000
                binding.matchInfoSeries.infoDate.text = convertDate(startDateCurrent)
                binding.matchInfoSeries.infoVenueName.text = matchDetails.venue
                binding.matchInfoSeries.infoMatchNumber.text = matchDetails.matchOrder

                binding.layoutSeriesCard.seriesName.setOnClickListener {
                    val intent = Intent(context, ActivitySeriesDetails::class.java)
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    intent.putExtra("seriesDate", "")
                    intent.putExtra("seriesId", matchDetails.seriesID)
                    intent.putExtra("toolbarTitle", matchDetails.seriesName)
                    requireContext().startActivity(intent)
                }
            }

            if (!matchDetails.homePlayingXI.isNullOrEmpty() && !matchDetails.awayPlayingXI.isNullOrEmpty()){

                binding.matchInfoTeamSquad.matchInfoTeamSquadParent.visibility = View.VISIBLE

                Glide.with(this)
                    .load(Constants.mTeamLogo + matchDetails.homeTeamID)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.placeholder)
                            .dontAnimate()
                            .error(R.drawable.placeholder)
                    )
                    .into(binding.matchInfoTeamSquad.matchInfoTeam1Flag)

                Glide.with(this)
                    .load(Constants.mTeamLogo + matchDetails.awayTeamID)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.placeholder)
                            .dontAnimate()
                            .error(R.drawable.placeholder)
                    )
                    .into(binding.matchInfoTeamSquad.matchInfoTeam2Flag)


                binding.matchInfoTeamSquad.infoTeam1PlayingXIText.text = matchDetails.homeTeamName
                binding.matchInfoTeamSquad.infoTeam2PlayingXIText.text = matchDetails.awayTeamName

                binding.matchInfoTeamSquad.homeTeamXiLayout.setOnClickListener {

                    Log.d("SQUADSS - ${matchDetails.homeTeamShortName}", Gson().toJson(matchDetails.homePlayingXI))

                    if (matchDetails.homePlayingXI == null || matchDetails.homePlayingXI.isEmpty()) {
                        Toasty.error(requireContext(), "No Squad").show()
                    } else {
                        val gson = Gson()
                        val listType = object : TypeToken<List<PlayingXI?>?>() {}.type
                        val json1 = gson.toJson(matchDetails.homePlayingXI, listType)
                        val json2 = gson.toJson(matchDetails.awayPlayingXI, listType)

                        val bottomSheetSquads = BottomSheetTeamSquad().newInstance(
                            json1,
                            json2,
                            matchDetails.homeTeamShortName.replace("-", ""),
                            matchDetails.awayTeamShortName.replace("-", "")
                        )
                        bottomSheetSquads.show(
                            (requireContext() as FragmentActivity).supportFragmentManager,
                            bottomSheetSquads.tag
                        )
                    }
                }
                binding.matchInfoTeamSquad.awayTeamXiLayout.setOnClickListener {
                    if (matchDetails.awayPlayingXI == null || matchDetails.awayPlayingXI.isEmpty()) {
                        Toasty.error(requireContext(), "No Squad").show()
                    } else {
                        val gson = Gson()
                        val listType = object : TypeToken<List<PlayingXI?>?>() {}.type
                        val json1 = gson.toJson(matchDetails.homePlayingXI, listType)
                        val json2 = gson.toJson(matchDetails.awayPlayingXI, listType)

                        val bottomSheetSquads = BottomSheetTeamSquad().newInstance(
                            json2,
                            json1,
                            matchDetails.awayTeamShortName.replace("-", ""),
                            matchDetails.homeTeamShortName.replace("-", "")
                        )
                        bottomSheetSquads.show(
                            (requireContext() as FragmentActivity).supportFragmentManager,
                            bottomSheetSquads.tag
                        )
                    }
                }
            }

            if (!matchDetails.recentPerformance.isNullOrEmpty()){

                binding.matchInfoTeamForm.matchInfoTeamFormParent.visibility = View.VISIBLE

                binding.matchInfoTeamForm.infoTeam1Name.text = matchDetails.homeTeamShortName.replace("-", "")
                Glide.with(this)
                    .load(Constants.mTeamLogo + matchDetails.homeTeamID)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.placeholder)
                            .dontAnimate()
                            .error(R.drawable.placeholder)
                    )
                    .into(binding.matchInfoTeamForm.matchInfoTeam1Flag)

                val lastFiveRowAdapter = LastFiveRowAdapter(requireContext(), matchDetails.homeTeamID, matchDetails.recentPerformance.filter { it.id ==  matchDetails.homeTeamID}.first().lastFiveMatches)

                val mLayoutManager: RecyclerView.LayoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
                binding.matchInfoTeamForm.recentFormTeamRecycler1.setLayoutManager(mLayoutManager)
                binding.matchInfoTeamForm.recentFormTeamRecycler1.setItemAnimator(DefaultItemAnimator())
                binding.matchInfoTeamForm.recentFormTeamRecycler1.setAdapter(lastFiveRowAdapter)
                binding.matchInfoTeamForm.recentFormTeamRecycler1.setHasFixedSize(false)
                binding.matchInfoTeamForm.recentFormTeamRecycler1.isNestedScrollingEnabled = true
                lastFiveRowAdapter.notifyDataSetChanged()

                val lastFiveMatchAdapter = LastFiveMatchAdapter(requireContext(),matchDetails.homeTeamShortName.replace("-", ""), matchDetails.homeTeamID, matchDetails.recentPerformance.filter { it.id ==  matchDetails.homeTeamID}.first().lastFiveMatches)

                val mLayoutManager3: RecyclerView.LayoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
                binding.matchInfoTeamForm.infoTeamRecycler1.setLayoutManager(mLayoutManager3)
                binding.matchInfoTeamForm.infoTeamRecycler1.setItemAnimator(DefaultItemAnimator())
                binding.matchInfoTeamForm.infoTeamRecycler1.setAdapter(lastFiveMatchAdapter)
                binding.matchInfoTeamForm.infoTeamRecycler1.setHasFixedSize(false)
                binding.matchInfoTeamForm.infoTeamRecycler1.isNestedScrollingEnabled = true
                lastFiveMatchAdapter.notifyDataSetChanged()

                binding.matchInfoTeamForm.homeTeamLayout.setOnClickListener {

                    if (binding.matchInfoTeamForm.infoTeamRecycler1.visibility == View.GONE) {
                        binding.matchInfoTeamForm.infoTeamRecycler1.visibility = View.VISIBLE
                        binding.matchInfoTeamForm.infoTeamRecycler1.visibility = View.VISIBLE
                        binding.matchInfoTeamForm.infoViewLine1.visibility = View.VISIBLE

                        ObjectAnimator.ofFloat(
                            binding.matchInfoTeamForm.infoIconDown,
                            "rotation",
                            90.0f,
                            0.0f
                        ).setDuration(600L).start()
                    } else {
                        binding.matchInfoTeamForm.infoTeamRecycler1.visibility = View.GONE
                        binding.matchInfoTeamForm.infoTeamRecycler1.visibility = View.GONE
                        ObjectAnimator.ofFloat(
                            binding.matchInfoTeamForm.infoIconDown,
                            "rotation",
                            0.0f,
                            90.0f
                        ).setDuration(600L).start()
                        binding.matchInfoTeamForm.infoViewLine1.visibility = View.GONE
                    }

                }




                binding.matchInfoTeamForm.infoTeam2Name.text = matchDetails.awayTeamShortName.replace("-", "")
                Glide.with(this)
                    .load(Constants.mTeamLogo + matchDetails.awayTeamID)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.placeholder)
                            .dontAnimate()
                            .error(R.drawable.placeholder)
                    )
                    .into(binding.matchInfoTeamForm.matchInfoTeam2Flag)

                val lastFiveRowAdapter2 = LastFiveRowAdapter(requireContext(), matchDetails.awayTeamID, matchDetails.recentPerformance.filter { it.id ==  matchDetails.awayTeamID}.first().lastFiveMatches)

                val mLayoutManager2: RecyclerView.LayoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
                binding.matchInfoTeamForm.recentFormTeamRecycler2.setLayoutManager(mLayoutManager2)
                binding.matchInfoTeamForm.recentFormTeamRecycler2.setItemAnimator(DefaultItemAnimator())
                binding.matchInfoTeamForm.recentFormTeamRecycler2.setAdapter(lastFiveRowAdapter2)
                binding.matchInfoTeamForm.recentFormTeamRecycler2.setHasFixedSize(false)
                binding.matchInfoTeamForm.recentFormTeamRecycler2.isNestedScrollingEnabled = true
                lastFiveRowAdapter2.notifyDataSetChanged()


                val lastFiveMatchAdapter2 = LastFiveMatchAdapter(requireContext(),matchDetails.awayTeamShortName.replace("-", ""), matchDetails.awayTeamID, matchDetails.recentPerformance.filter { it.id ==  matchDetails.awayTeamID}.first().lastFiveMatches)

                val mLayoutManager4: RecyclerView.LayoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
                binding.matchInfoTeamForm.infoTeamRecycler2.setLayoutManager(mLayoutManager4)
                binding.matchInfoTeamForm.infoTeamRecycler2.setItemAnimator(DefaultItemAnimator())
                binding.matchInfoTeamForm.infoTeamRecycler2.setAdapter(lastFiveMatchAdapter2)
                binding.matchInfoTeamForm.infoTeamRecycler2.setHasFixedSize(false)
                binding.matchInfoTeamForm.infoTeamRecycler2.isNestedScrollingEnabled = true
                lastFiveMatchAdapter.notifyDataSetChanged()

                binding.matchInfoTeamForm.awayTeamLayout.setOnClickListener {

                    if (binding.matchInfoTeamForm.infoTeamRecycler2.visibility == View.GONE) {
                        binding.matchInfoTeamForm.infoTeamRecycler2.visibility = View.VISIBLE
                        binding.matchInfoTeamForm.infoTeamRecycler2.visibility = View.VISIBLE
                        binding.matchInfoTeamForm.infoViewLine2.visibility = View.VISIBLE

                        ObjectAnimator.ofFloat(
                            binding.matchInfoTeamForm.infoIconDown2,
                            "rotation",
                            90.0f,
                            0.0f
                        ).setDuration(600L).start()
                    } else {
                        binding.matchInfoTeamForm.infoTeamRecycler2.visibility = View.GONE
                        ObjectAnimator.ofFloat(
                            binding.matchInfoTeamForm.infoIconDown2,
                            "rotation",
                            0.0f,
                            90.0f
                        ).setDuration(600L).start()
                        binding.matchInfoTeamForm.infoViewLine2.visibility = View.GONE
                    }

                }
            }

            if (!matchDetails.head2head.isNullOrEmpty()){
                binding.matchInfoHeadToHead.matchInfoHeadToHeadParent.visibility = View.VISIBLE

                Glide.with(this)
                    .load(Constants.mTeamLogo + matchDetails.homeTeamID)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.placeholder)
                            .dontAnimate()
                            .error(R.drawable.placeholder)
                    )
                    .into(binding.matchInfoHeadToHead.matchInfoH2hTeam1Img)

                Glide.with(this)
                    .load(Constants.mTeamLogo + matchDetails.awayTeamID)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.placeholder)
                            .dontAnimate()
                            .error(R.drawable.placeholder)
                    )
                    .into(binding.matchInfoHeadToHead.matchInfoH2hTeam2Image)

                binding.matchInfoHeadToHead.matchInfoH2hTeam1Won.text = matchDetails.head2head.filter { it.winnerTeamId == matchDetails.homeTeamID }.size.toString()
                binding.matchInfoHeadToHead.matchInfoH2hTeam1Name.text = matchDetails.homeTeamShortName.replace("-","")

                binding.matchInfoHeadToHead.matchInfoH2hTeam2Won.text = matchDetails.head2head.filter { it.winnerTeamId == matchDetails.awayTeamID }.size.toString()
                binding.matchInfoHeadToHead.matchInfoH2hTeam2Name.text = matchDetails.awayTeamShortName.replace("-","")

            }

            if (matchDetails.weatherConditions != null && !matchDetails.weatherConditions.weatherId.isNullOrEmpty()){

                binding.matchInfoWeather.weatherInfoParent.visibility = View.VISIBLE

                binding.matchInfoWeather.infoHumidity.text = "${matchDetails.weatherConditions.humidity} (Humidity)"
                binding.matchInfoWeather.infoWind.text = "Windspeed: ${matchDetails.weatherConditions.windSpeed}"
                binding.matchInfoWeather.infoWeatherTypeTxt.text = matchDetails.weatherConditions.description.capitalized()
                binding.matchInfoWeather.infoTemperature.text = matchDetails.weatherConditions.temperature
                binding.matchInfoWeather.infoTodayAt.text = matchDetails.venue

                if (matchDetails.weatherConditions.weatherId == "1"){
                    binding.matchInfoWeather.infoWeatherTypeImg.setImageResource(R.drawable.ic_thunderstorm)
                } else if (matchDetails.weatherConditions.weatherId == "2"){
                    binding.matchInfoWeather.infoWeatherTypeImg.setImageResource(R.drawable.ic_drizzle)
                } else if (matchDetails.weatherConditions.weatherId == "3"){
                    binding.matchInfoWeather.infoWeatherTypeImg.setImageResource(R.drawable.ic_rain)
                } else if (matchDetails.weatherConditions.weatherId == "4"){
                    binding.matchInfoWeather.infoWeatherTypeImg.setImageResource(R.drawable.ic_snow)
                } else if (matchDetails.weatherConditions.weatherId == "5"){
                    binding.matchInfoWeather.infoWeatherTypeImg.setImageResource(R.drawable.ic_mist)
                } else if (matchDetails.weatherConditions.weatherId == "6"){
                    binding.matchInfoWeather.infoWeatherTypeImg.setImageResource(R.drawable.ic_smoke)
                } else if (matchDetails.weatherConditions.weatherId == "7"){
                    binding.matchInfoWeather.infoWeatherTypeImg.setImageResource(R.drawable.ic_haze)
                } else if (matchDetails.weatherConditions.weatherId == "8"){
                    binding.matchInfoWeather.infoWeatherTypeImg.setImageResource(R.drawable.ic_sand_dust)
                } else if (matchDetails.weatherConditions.weatherId == "9"){
                    binding.matchInfoWeather.infoWeatherTypeImg.setImageResource(R.drawable.ic_mist)
                } else if (matchDetails.weatherConditions.weatherId == "10"){
                    binding.matchInfoWeather.infoWeatherTypeImg.setImageResource(R.drawable.ic_sand_dust)
                } else if (matchDetails.weatherConditions.weatherId == "11"){
                    binding.matchInfoWeather.infoWeatherTypeImg.setImageResource(R.drawable.ic_sand_dust)
                } else if (matchDetails.weatherConditions.weatherId == "12"){
                    binding.matchInfoWeather.infoWeatherTypeImg.setImageResource(R.drawable.ic_volcanic_weather)
                } else if (matchDetails.weatherConditions.weatherId == "13"){
                    binding.matchInfoWeather.infoWeatherTypeImg.setImageResource(R.drawable.ic_wind)
                } else if (matchDetails.weatherConditions.weatherId == "14"){
                    binding.matchInfoWeather.infoWeatherTypeImg.setImageResource(R.drawable.windstorm)
                } else if (matchDetails.weatherConditions.weatherId == "15"){
                    binding.matchInfoWeather.infoWeatherTypeImg.setImageResource(R.drawable.ic_clear)
                } else if (matchDetails.weatherConditions.weatherId == "16"){
                    binding.matchInfoWeather.infoWeatherTypeImg.setImageResource(R.drawable.ic_clouds)
                }

            }

            if (!matchDetails.umpires.isNullOrEmpty()){
                binding.matchInfoUmpires.matchInfoUmpireParent.visibility = View.VISIBLE
                binding.matchInfoUmpires.matchInfoUmpireUmpireNames.text = matchDetails.umpires
                binding.matchInfoUmpires.matchInfoUmpireThirdUmpireNames.text = matchDetails.thirdUmpire
                binding.matchInfoUmpires.matchInfoUmpireRefereeNames.text = matchDetails.matchReferee
            }


            if (matchDetails.teamHub != null && matchDetails.teamHub.teamRecords != null){

                val records = matchDetails.teamHub

                binding.matchInfoTeamComparision.teamComparisonParent.visibility = View.VISIBLE

                Glide.with(this)
                    .load(Constants.mTeamLogo + records.teamRecords.homeTeamID)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.placeholder)
                            .dontAnimate()
                            .error(R.drawable.placeholder)
                    )
                    .into(binding.matchInfoTeamComparision.teamComparisonTeam1Flag)

                Glide.with(this)
                    .load(Constants.mTeamLogo + records.teamRecords.awayTeamID)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.placeholder)
                            .dontAnimate()
                            .error(R.drawable.placeholder)
                    )
                    .into(binding.matchInfoTeamComparision.teamComparisonTeam2Flag)

                binding.matchInfoTeamComparision.teamComparisonTeam1Name.text = records.teamRecords.homeTeamShortName.replace("-", "")

                binding.matchInfoTeamComparision.teamComparisonMatchPlayedTeam1.text = records.teamRecords.overAllRecord.homeData.totalMatches
                binding.matchInfoTeamComparision.teamComparisonWinTeam1.text = records.teamRecords.overAllRecord.homeData.wins
                binding.matchInfoTeamComparision.teamComparisonAvgScoreTeam1.text = records.teamRecords.overAllRecord.homeData.avgTeamRuns
                binding.matchInfoTeamComparision.teamComparisonHighestScoreTeam1.text = records.teamRecords.overAllRecord.homeData.highestScore
                binding.matchInfoTeamComparision.teamComparisonLowestScoreTeam1.text = records.teamRecords.overAllRecord.homeData.lowestScore


                binding.matchInfoTeamComparision.teamComparisonTeam2Name.text = records.teamRecords.awayTeamShortName.replace("-", "")

                binding.matchInfoTeamComparision.teamComparisonMatchPlayedTeam2.text = records.teamRecords.overAllRecord.awayData.totalMatches
                binding.matchInfoTeamComparision.teamComparisonWinTeam2.text = records.teamRecords.overAllRecord.awayData.wins
                binding.matchInfoTeamComparision.teamComparisonAvgScoreTeam2.text = records.teamRecords.overAllRecord.awayData.avgTeamRuns
                binding.matchInfoTeamComparision.teamComparisonHighestScoreTeam2.text = records.teamRecords.overAllRecord.awayData.highestScore
                binding.matchInfoTeamComparision.teamComparisonLowestScoreTeam2.text = records.teamRecords.overAllRecord.awayData.lowestScore


            }

            if (matchDetails.venueDetails != null){

                if (matchDetails.venueDetails.overall != null){

                    binding.matchInfoVenue.infoVenueScore.visibility = View.VISIBLE
                    binding.matchInfoVenue.venueHeaderName.text = matchDetails.venueDetails.name

                    val overallVenue = matchDetails.venueDetails.overall
                    binding.matchInfoVenue.winBatFirstValue.text = overallVenue.batFirst.winPercentage + "%"
                    binding.matchInfoVenue.winBowlFirstValue.text = overallVenue.bowlFirst.winPercentage + "%"

                    if (overallVenue.batFirst != null && overallVenue.bowlFirst != null){
                        binding.matchInfoVenue.pieChart.visibility = View.VISIBLE
                        val entries: ArrayList<PieEntry> = ArrayList()

                        entries.add(PieEntry(overallVenue.batFirst.winPercentage.toFloat()))
                        entries.add(PieEntry(overallVenue.bowlFirst.winPercentage.toFloat()))

                        val dataSet = PieDataSet(entries, "")

                        dataSet.setDrawIcons(false)
                        dataSet.isHighlightEnabled = false
                        dataSet.valueLinePart1OffsetPercentage
                        dataSet.selectionShift = 10f
                        // add colors
                        val colors: ArrayList<Int> = ArrayList()

                        colors.add(ColorTemplate.rgb(getString(R.color.team_1)))
                        colors.add(ColorTemplate.rgb(getString(R.color.team_2)))
                        colors.add(ColorTemplate.getHoloBlue())
                        dataSet.colors = colors
                        val data = PieData(dataSet)
                        data.setValueTextSize(0f)
                        data.setValueTextColor(-1)
                        binding.matchInfoVenue.pieChart.setData(data)
                        binding.matchInfoVenue.pieChart.centerText = overallVenue.batFirst.matchesPlayed
                        binding.matchInfoVenue.pieChart.setCenterTextColor(requireContext().resources.getColor(R.color.primary_text))
                        binding.matchInfoVenue.pieChart.setCenterTextOffset(0f, -5f)
                        binding.matchInfoVenue.pieChart.highlightValues(null)
                        binding.matchInfoVenue.pieChart.invalidate()
                    } else {
                        binding.matchInfoVenue.pieChart.visibility = View.GONE
                    }

                    binding.matchInfoVenue.infoAvgInningScore.text = overallVenue.averageInningsScore
                    binding.matchInfoVenue.infoHighestInningScore.text = overallVenue.highestScoreAtVenue
                    binding.matchInfoVenue.infoAvg1InningScore.text = overallVenue.averageFirstInningsScore
                    binding.matchInfoVenue.infoAvg2InningScore.text = overallVenue.averageSecondInningsScore

                    binding.matchInfoVenue.venueHeaderName.setOnClickListener {
                        if (!matchDetails.venueDetails.venueLat.isNullOrEmpty() && !matchDetails.venueDetails.venueLong.isNullOrEmpty()) {
                            val mapIntent = Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("http://maps.google.com/maps?q=loc:${matchDetails.venueDetails.venueLat},${matchDetails.venueDetails.venueLong}")
                            )
                            mapIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) // Only if initiating from a Broadcast Receiver
                            val mapsPackageName = "com.google.android.apps.maps"
                            if (isPackageExisted(requireContext(), mapsPackageName)) {
                                mapIntent.setClassName(
                                    mapsPackageName,
                                    "com.google.android.maps.MapsActivity"
                                )
                                mapIntent.setPackage(mapsPackageName)
                            }
                            requireContext().startActivity(mapIntent)
                        }
                    }
                }
            } else {

                binding.matchInfoVenue.infoVenueScore.visibility = View.GONE
            }

        }

    }

    private fun venueChart(){
        binding.matchInfoVenue.pieChart.description.isEnabled = false
        binding.matchInfoVenue.pieChart.legend.isEnabled = false
        binding.matchInfoVenue.pieChart.background = null
        binding.matchInfoVenue.pieChart.setUsePercentValues(false)
        binding.matchInfoVenue.pieChart.holeRadius = 80.0f
        binding.matchInfoVenue.pieChart.setHoleColor(Color.parseColor("#00000000"))
        binding.matchInfoVenue.pieChart.isRotationEnabled = false
        binding.matchInfoVenue.pieChart.dragDecelerationFrictionCoef = 0.9f
        binding.matchInfoVenue.pieChart.rotationAngle = 10.0f
        binding.matchInfoVenue.pieChart.isHighlightPerTapEnabled = true
    }

    private fun String.capitalized(): String {
        return this.replaceFirstChar {
            if (it.isLowerCase())
                it.titlecase(Locale.getDefault())
            else it.toString()
        }
    }
    inner class LastFiveRowAdapter(var context: Context, var teamId: String, list: List<LastFiveMatch>) : RecyclerView.Adapter<LastFiveRowAdapter.MyViewHolder>() {
        private var lastFiveHomeList: List<LastFiveMatch>

        init {
            this.lastFiveHomeList = list
        }

        fun setList(list: List<LastFiveMatch>, teamId: String) {
            this.lastFiveHomeList = list
            this.teamId = teamId
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
            val inflater = LayoutInflater.from(parent.context)
            val binding: ItemMatchInfoTeamRecentPerformanceBinding = ItemMatchInfoTeamRecentPerformanceBinding.inflate(inflater, parent, false)
            return MyViewHolder(binding)

        }

        @SuppressLint("UseCompatLoadingForDrawables", "SetTextI18n")
        override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
            val lastFiveHome: LastFiveMatch = lastFiveHomeList[position]

            if (teamId.isNotEmpty()) {
                if (teamId == lastFiveHome.winnerTeamId) {
                    holder.binding.teamForm.text = "W"
                    holder.binding.teamForm.setBackgroundDrawable(context.getDrawable(R.drawable.corner_rounded_win))
                } else if (lastFiveHome.winnerTeamId.isEmpty() && lastFiveHome.resultShort.contains("drew")) {
                    holder.binding.teamForm.text = "D"
                    holder.binding.teamForm.setBackgroundDrawable(context.getDrawable(R.drawable.corner_rounded_draw))
                } else if (lastFiveHome.winnerTeamId.isNotEmpty() && lastFiveHome.resultShort.contains("Abandoned")) {
                    holder.binding.teamForm.text = "-"
                    holder.binding.teamForm.setBackgroundDrawable(context.getDrawable(R.drawable.corner_rounded_no_result))
                } else {
                    holder.binding.teamForm.text = "L"
                    holder.binding.teamForm.setBackgroundDrawable(context.getDrawable(R.drawable.corner_rounded_loss))
                }
            }
        }

        override fun getItemCount(): Int {
            return lastFiveHomeList.size
        }

        inner class MyViewHolder internal constructor(binding: ItemMatchInfoTeamRecentPerformanceBinding) : RecyclerView.ViewHolder(binding.root) {

            val binding: ItemMatchInfoTeamRecentPerformanceBinding = binding
        }
    }

    inner class LastFiveMatchAdapter(var context: Context, teamName: String, teamId: String, list: List<LastFiveMatch>) : RecyclerView.Adapter<LastFiveMatchAdapter.MyViewHolder>() {
        private var lastFiveHomeList: List<LastFiveMatch>
        var teamName: String
        var teamId: String

        init {
            this.lastFiveHomeList = list
            this.teamName = teamName
            this.teamId = teamId
        }

        fun setList(list: List<LastFiveMatch>, teamName: String) {
            this.lastFiveHomeList = list
            this.teamName = teamName
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
            val inflater = LayoutInflater.from(parent.context)
            val binding: ItemTeamRecentFormMatchCardBinding = ItemTeamRecentFormMatchCardBinding.inflate(inflater, parent, false)
            return MyViewHolder(binding)
        }

        @SuppressLint("UseCompatLoadingForDrawables", "SetTextI18n")
        override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
            val lastFiveHome: LastFiveMatch = lastFiveHomeList[position]

            holder.binding.teamFormMatchCardTeam1Name.text = lastFiveHome.againstTeamShortName.replace("-", "")
            holder.binding.teamFormMatchCardTeam2Name.text = teamName.replace("-", "")

            Glide.with(requireContext())
                .load(Constants.mTeamLogo + teamId)
                .apply(
                    RequestOptions
                        .placeholderOf(R.drawable.placeholder)
                        .dontAnimate()
                        .error(R.drawable.placeholder)
                )
                .into(holder.binding.teamFormMatchCardTeam2Flag)

            Glide.with(requireContext())
                .load(Constants.mTeamLogo + lastFiveHome.againstTeamId)
                .apply(
                    RequestOptions
                        .placeholderOf(R.drawable.placeholder)
                        .dontAnimate()
                        .error(R.drawable.placeholder)
                )
                .into(holder.binding.teamFormMatchCardTeam1Flag)


            val score1 = lastFiveHome.innings.filter { it.battingTeam == lastFiveHome.againstTeamId }
            val score2 = lastFiveHome.innings.filter { it.battingTeam == teamId }

            if (score1.size > 1){
                holder.binding.teamFormMatchCardTeam1Score.text = score1[0].total + "-" + score1[0].wickets + " & " +score1[1].total + "-" + score1[1].wickets
            } else {
                if (score1.isNotEmpty()){
                    holder.binding.teamFormMatchCardTeam1Score.text = score1[0].total + "-" + score1[0].wickets
                    holder.binding.teamFormMatchCardTeam1Overs.text = score1[0].overs + " Ov"
                } else {
                    holder.binding.teamFormMatchCardTeam1Score.text = "-/-"
                    holder.binding.teamFormMatchCardTeam1Overs.text = "-"
                }
            }

            if (score2.size > 1){
                holder.binding.teamFormMatchCardTeam2Score.text = score2[0].total + "-" + score2[0].wickets + " & " +score2[1].total + "-" + score2[1].wickets
            } else {
                if (score2.isNotEmpty()){
                    holder.binding.teamFormMatchCardTeam2Score.text = score2[0].total + "-" + score2[0].wickets
                    holder.binding.teamFormMatchCardTeam2Overs.text = score2[0].overs + " Ov"
                } else {
                    holder.binding.teamFormMatchCardTeam2Score.text = "-/-"
                    holder.binding.teamFormMatchCardTeam2Overs.text = "-"
                }

            }


            if (teamId == lastFiveHome.winnerTeamId) {
                holder.binding.teamFormMatchCardForm.text = "W"
                holder.binding.teamFormMatchCardForm.setBackgroundDrawable(context.getDrawable(R.drawable.corner_rounded_win))
            } else if (lastFiveHome.winnerTeamId.isEmpty() && lastFiveHome.resultShort.contains("drew")) {
                holder.binding.teamFormMatchCardForm.text = "D"
                holder.binding.teamFormMatchCardForm.setBackgroundDrawable(context.getDrawable(R.drawable.corner_rounded_draw))
            } else if (lastFiveHome.winnerTeamId.isNotEmpty() && lastFiveHome.resultShort.contains("Abandoned")) {
                holder.binding.teamFormMatchCardForm.text = "-"
                holder.binding.teamFormMatchCardForm.setBackgroundDrawable(context.getDrawable(R.drawable.tab_bg_unselected))
            } else {
                holder.binding.teamFormMatchCardForm.text = "L"
                holder.binding.teamFormMatchCardForm.setBackgroundDrawable(context.getDrawable(R.drawable.corner_rounded_loss))
            }

            holder.binding.teamFormMatchCardMatchNo.text = lastFiveHome.matchNumber
            holder.binding.teamFormMatchCardSeriesName.text = lastFiveHome.matchStartDate

            holder.binding.teamFormMatchCardParent.setOnClickListener {
                val intent = Intent(context, ActivityLiveMatch::class.java)
                intent.putExtra("matchID", lastFiveHome.id)
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
            }
        }

        override fun getItemCount(): Int {
            return lastFiveHomeList.size
        }

        inner class MyViewHolder internal constructor(binding: ItemTeamRecentFormMatchCardBinding) : RecyclerView.ViewHolder(binding.root) {
            val binding: ItemTeamRecentFormMatchCardBinding = binding
        }
    }


}
