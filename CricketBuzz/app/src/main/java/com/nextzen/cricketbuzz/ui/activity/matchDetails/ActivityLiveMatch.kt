/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/14/24, 12:58 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/14/24, 12:58 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.activity.matchDetails

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.util.Log
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.core.graphics.ColorUtils
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.palette.graphics.Palette
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.bumptech.glide.request.target.SimpleTarget
import com.bumptech.glide.request.transition.Transition
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.base.BaseActivity
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.data.models.matchDetails.commentary.CommentaryModel
import com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel.MatchDetailsModel
import com.nextzen.cricketbuzz.data.models.matchDetails.graph.GraphModel
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.Datum
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.MatchLiveModel
import com.nextzen.cricketbuzz.data.models.matchDetails.scorecard.ScorecardModel
import com.nextzen.cricketbuzz.databinding.ActivityLiveMatchBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.ActivityDrawPermissionDemo
import com.nextzen.cricketbuzz.ui.custom.InterstitialAdManager
import com.nextzen.cricketbuzz.ui.fragments.match_details.FragmentMatchDetails
import com.nextzen.cricketbuzz.ui.fragments.match_details.FragmentMatchGraph
import com.nextzen.cricketbuzz.ui.fragments.match_details.FragmentMatchLive
import com.nextzen.cricketbuzz.ui.fragments.match_details.FragmentMatchScorecard
import com.nextzen.cricketbuzz.ui.widget.FloatingScoreWidgetService
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class ActivityLiveMatch : BaseActivity<ActivityLiveMatchBinding>(), MatchDetailsIView {
    private var interstitialAdManager: InterstitialAdManager? = null
    private val presenter = MatchDetailsPresenter<MatchDetailsIView>()
    var matchID: String? = null
    var status: String = ""
    var innings: String = "0"
    var toolbarTitle: String? = null
    var handler: Handler? = null
    var delay: Int = 5000 // TODO: Change Api Requests time from here
    private var datum: Datum = Datum()
    private var matchOverType: String = ""
    private var lastCommentaryID: Int = 0
    var adapter: MyFragmentStateAdapter? = null
    private var fragmentList: MutableList<Fragment> = ArrayList()
    private var tabTitles: MutableList<String> = ArrayList()

    private var fragmentMatchDetails: FragmentMatchDetails = FragmentMatchDetails()
    private var fragmentMatchLive: FragmentMatchLive = FragmentMatchLive()
    private var fragmentMatchScorecard: FragmentMatchScorecard = FragmentMatchScorecard()
    private var fragmentMatchGraph: FragmentMatchGraph = FragmentMatchGraph()

    companion object {
        var colorRandom: Array<String> = arrayOf("#B32D057F", "#B3055A7F", "#B305067F")
        var colorPalette: Int = 0

    }

    override fun getViewBinding(): ActivityLiveMatchBinding {
        return ActivityLiveMatchBinding.inflate(layoutInflater)
    }

    override fun initView() {
        setStatusBarTransparent()
        presenter.attachView(this)
        handler = Handler()
          val intent = intent
          val bundle = intent.extras
          if (bundle != null) {
              matchID = bundle.getString("matchID")
              if (bundle.getString("status") != null){
                  status = bundle.getString("status")!!
              }
          }
        fragmentList = ArrayList()
        tabTitles = ArrayList()

        fragmentList.add(fragmentMatchDetails)
        tabTitles.add("Info")

        fragmentList.add(fragmentMatchLive)
        tabTitles.add("Live")

        fragmentList.add(fragmentMatchScorecard)
        tabTitles.add("Scorecard")

        fragmentList.add(fragmentMatchGraph)
        tabTitles.add("Graph")

        adapter = MyFragmentStateAdapter(this, fragmentList)
        binding.viewPager.setAdapter(adapter)
        binding.viewPager.setOffscreenPageLimit(3)
        binding.viewPager.clearAnimation()

        Log.d("MATCH STATUS 1", "onSuccessLive: $status")
      //  binding.viewPager.currentItem = 0
        binding.viewPager.isSaveEnabled = false

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab: TabLayout.Tab, position: Int -> tab.setText(tabTitles[position]) }.attach()

        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                if (position == 3) {
                    presenter.getMatchGraph(matchID)
                }
            }
        })

        if (status == "live" || status == "completed"){
            binding.viewPager.currentItem = 1
        } else {
            binding.viewPager.currentItem = 0
        }

        disableLayoutTransitions(binding.viewPager.parent as View)

        binding.viewPager.post {
            enableLayoutTransitions(binding.viewPager.parent as View)
        }
        binding.RRTop.liveBackButton.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
            finish()
        }

        binding.bannerAds.setPlacementId(Constants.HOME_BANNER_AD_ID)

        binding.RRTop.pinBtn.setOnClickListener {
            createFloatingWidget()
        }

        interstitialAdManager = InterstitialAdManager(this, Constants.INTERSTITIAL_AD_ID)

        if (SharedHelper.getBoolKey(this, Constants.isShowInterstitialAdsToMatchDetails)){
            if (SharedHelper.getKey(this, Constants.adsNetworkType, "Facebook") == "AdMob"){
                interstitialAdManager?.showAdMob(this)
            }else{
                interstitialAdManager?.showAdFacebook()
            }
        } else if (status == "completed" && SharedHelper.getBoolKey(this, Constants.isShowInterstitialAds)){
            if (SharedHelper.getKey(this, Constants.adsNetworkType, "Facebook") == "AdMob"){
                interstitialAdManager?.showAdMob(this)
            }else{
                interstitialAdManager?.showAdFacebook()
            }
        }
    }

    private fun disableLayoutTransitions(view: View) {
        if (view is ViewGroup) {
            val layoutTransition = view.layoutTransition
            layoutTransition?.setAnimateParentHierarchy(false)
        }
    }

    private fun enableLayoutTransitions(view: View) {
        if (view is ViewGroup) {
            val layoutTransition = view.layoutTransition
            layoutTransition?.setAnimateParentHierarchy(true)
        }
    }

    @SuppressLint("SetTextI18n")
    override fun onSuccessLive(liveModel: MatchLiveModel?) {

        try {
            fragmentMatchLive.setData(liveModel)
        } catch (e: Exception){
            e.printStackTrace()
        }

        if (liveModel != null) {

            val scoreCard = liveModel.miniScoreCard
            datum = liveModel.miniScoreCard.data[0]
            innings = liveModel.miniScoreCard.data[0].currentinningsNo
            status = liveModel.miniScoreCard.data[0].matchStatus

            if (datum.seriesName.contains("Hundred")){
                matchOverType = "Hundred"
            }

            presenter.getLiveCommentary(matchID, innings, 0)

            Glide.with(this)
                .asBitmap()
                .load(Constants.mSeriesLogo + datum.seriesID)
                .apply(
                    RequestOptions()
                        .placeholder(R.drawable.placeholder)
                        .error(R.drawable.placeholder)
                        .dontAnimate()
                )
                .into(object : SimpleTarget<Bitmap?>() {
                    override fun onResourceReady(
                        resource: Bitmap,
                        transition: Transition<in Bitmap?>?
                    ) {
                       // binding.seriesIcon.setImageBitmap(resource)
                        Palette.from(resource).generate(PaletteAsyncListener(ArrayList()))
                    }
                })

            if (datum.matchStatus == "live") {

                if(datum.superOver){
                    binding.scoreToolbar.liveSuperover.visibility = View.VISIBLE
                }

                binding.scoreToolbar.liveMatchView.visibility = View.VISIBLE
                binding.scoreToolbar.liveUpcomingMatchView.visibility = View.GONE
                binding.scoreToolbar.liveFinishedMatchView.visibility = View.GONE

                binding.scoreToolbar.liveShortTeam1.text =
                    datum.matchScore.first { it.teamID == datum.currentInningteamID }.teamShortName.replace("-", "")
                binding.scoreToolbar.liveMain1Score.text =
                    datum.matchScore.first { it.teamID == datum.currentInningteamID }.teamScore.last().runsScored + " - " +
                            datum.matchScore.first { it.teamID == datum.currentInningteamID }.teamScore.last().wickets
                binding.scoreToolbar.liveMain1Over.text =
                    datum.matchScore.first { it.teamID == datum.currentInningteamID }.teamScore.last().overs.replace(".0", "") + " Ov"

                Glide.with(this)
                    .load(Constants.mTeamLogo + datum.currentInningteamID)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.placeholder)
                            .dontAnimate()
                            .error(R.drawable.placeholder)
                    )
                    .into(binding.scoreToolbar.liveTeam1Logo)

                binding.scoreToolbar.crrText.visibility = View.VISIBLE
                binding.scoreToolbar.crrVal.visibility = View.VISIBLE
                binding.scoreToolbar.crrVal.text = scoreCard.runRate

                if (scoreCard.rRunRate != "") {
                    binding.scoreToolbar.rrrTxt.visibility = View.VISIBLE
                    binding.scoreToolbar.rrrTxt.text = "RRR: "
                    binding.scoreToolbar.rrrVal.visibility = View.VISIBLE
                    binding.scoreToolbar.rrrVal.text = scoreCard.rRunRate
                }

                binding.RRTop.liveTeam1NameToolbar.text = binding.scoreToolbar.liveShortTeam1.text
                binding.RRTop.liveTeam1BattingTxtToolbar.visibility = View.VISIBLE
                binding.RRTop.liveTeam1BattingTxtToolbar.text = "Batting"

                binding.RRTop.liveVsIconToolbar.visibility = View.VISIBLE

                binding.RRTop.liveTeam2NameToolbar.text = datum.matchScore.first { it.teamID != datum.currentInningteamID }.teamShortName.replace("-", "")
                binding.RRTop.liveTeam2NameToolbar.visibility = View.VISIBLE

                binding.RRTop.liveTitleToolbarFinished.visibility = View.GONE

                if(datum.matchScore.first { it.teamID != datum.currentInningteamID }.teamScore.isNotEmpty()){

                    binding.RRTop.liveTeam2ScoreToolbar.visibility = View.VISIBLE
                    binding.RRTop.liveTeam2ScoreToolbar.text = datum.matchScore.first { it.teamID != datum.currentInningteamID }.teamScore.last().runsScored + " - " +
                            datum.matchScore.first { it.teamID != datum.currentInningteamID }.teamScore.last().wickets + " (" +
                            datum.matchScore.first { it.teamID != datum.currentInningteamID }.teamScore.last().overs.replace(".0", "") + ")"
                }

                binding.scoreToolbar.matchStatusLive.text = datum.statusMessage
            }

            if (datum.matchStatus == "upcoming"){
                binding.scoreToolbar.liveMatchView.visibility = View.GONE
                binding.scoreToolbar.liveUpcomingMatchView.visibility = View.VISIBLE
                binding.scoreToolbar.liveFinishedMatchView.visibility = View.GONE

                Glide.with(this)
                    .load(Constants.mTeamLogo + datum.matchScore.first().teamID)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.placeholder)
                            .dontAnimate()
                            .error(R.drawable.placeholder)
                    )
                    .into(binding.scoreToolbar.liveUpcomingTeam1Logo)

                Glide.with(this)
                    .load(Constants.mTeamLogo + datum.matchScore.last().teamID)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.placeholder)
                            .dontAnimate()
                            .error(R.drawable.placeholder)
                    )
                    .into(binding.scoreToolbar.liveUpcomingTeam2Logo)

                binding.scoreToolbar.liveUpcomingFullTeam1.text = datum.matchScore.first().teamFullName
                binding.scoreToolbar.liveUpcomingFullTeam2.text = datum.matchScore.last().teamFullName

                binding.RRTop.liveTitleToolbarFinished.visibility = View.VISIBLE
                binding.RRTop.liveTitleToolbarFinished.text = datum.matchNumber + " , " + datum.seriesName

                if (datum.startDate != null && datum.startDate.isNotEmpty()) {
                    val startDate: Long = datum.startDate.toLong() - 19800000
                    binding.scoreToolbar.liveMatchStartIn.text = convertDate(startDate)
                } else {
                    binding.scoreToolbar.liveMatchStartIn.text = "TBA"
                }
            }

            if (datum.matchStatus == "completed"){

                binding.scoreToolbar.matchStatusLive.text = datum.matchResult
                binding.RRTop.pinBtn.visibility = View.GONE
                binding.scoreToolbar.liveFinishedMatchView.visibility = View.VISIBLE
                binding.scoreToolbar.liveMatchView.visibility = View.GONE
                binding.scoreToolbar.liveUpcomingMatchView.visibility = View.GONE

                Glide.with(this)
                    .load(Constants.mTeamLogo + datum.matchScore.first().teamID)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.placeholder)
                            .dontAnimate()
                            .error(R.drawable.placeholder)
                    )
                    .into(binding.scoreToolbar.liveFinishedTeam1Logo)

                Glide.with(this)
                    .load(Constants.mTeamLogo + datum.matchScore.last().teamID)
                    .apply(
                        RequestOptions
                            .placeholderOf(R.drawable.placeholder)
                            .dontAnimate()
                            .error(R.drawable.placeholder)
                    )
                    .into(binding.scoreToolbar.liveFinishedTeam2Logo)

                binding.scoreToolbar.liveFinishedShortTeam1.text = datum.matchScore.first().teamShortName.replace("-", "")
                binding.scoreToolbar.liveFinishedShortTeam2.text = datum.matchScore.last().teamShortName.replace("-", "")

                if (datum.matchScore.first().teamScore.size > 1){
                    binding.scoreToolbar.liveTopDot.visibility = View.VISIBLE
                    binding.scoreToolbar.liveTest1Score.visibility = View.VISIBLE

                    binding.scoreToolbar.liveTest1Score.text = datum.matchScore.first().teamScore.first().runsScored + " - " +
                            datum.matchScore.first().teamScore.first().wickets
                } else {
                    binding.scoreToolbar.liveTopDot.visibility = View.GONE
                    binding.scoreToolbar.liveTest1Score.visibility = View.GONE
                }
                if (datum.matchScore.last().teamScore.size > 1){
                    binding.scoreToolbar.liveTopDotTeam2.visibility = View.VISIBLE
                    binding.scoreToolbar.liveTest1ScoreTeam2.visibility = View.VISIBLE

                    binding.scoreToolbar.liveTest1ScoreTeam2.text = datum.matchScore.last().teamScore.first().runsScored + " - " +
                            datum.matchScore.last().teamScore.first().wickets
                } else {
                    binding.scoreToolbar.liveTopDotTeam2.visibility = View.GONE
                    binding.scoreToolbar.liveTest1ScoreTeam2.visibility = View.GONE
                }

                binding.scoreToolbar.liveFinishedScore.text = datum.matchScore.first().teamScore.last().runsScored + " - " +
                        datum.matchScore.first().teamScore.last().wickets

                binding.scoreToolbar.liveFinishedScore2.text = datum.matchScore.last().teamScore.last().runsScored + " - " +
                        datum.matchScore.last().teamScore.last().wickets

                binding.scoreToolbar.liveFinishedOver.text = datum.matchScore.first().teamScore.last().overs
                binding.scoreToolbar.liveFinishedOver2.text = datum.matchScore.last().teamScore.last().overs

                binding.scoreToolbar.winningCommentText.text = datum.matchResult

                if (datum.winningTeamID == datum.matchScore.first().teamID){
                    binding.scoreToolbar.winningTrophyTeam1.visibility = View.VISIBLE
                }

                if (datum.winningTeamID == datum.matchScore.last().teamID){
                    binding.scoreToolbar.winningTrophyTeam2.visibility = View.VISIBLE
                }

                binding.RRTop.liveTitleToolbarFinished.visibility = View.VISIBLE
                binding.RRTop.liveTitleToolbarFinished.text = datum.matchNumber + " , " + datum.seriesName

                binding.RRTop.liveTeam1NameToolbar.visibility = View.GONE
                binding.RRTop.liveTeam1BattingTxtToolbar.visibility = View.GONE
                binding.RRTop.liveVsIconToolbar.visibility = View.GONE
                binding.RRTop.liveTeam2NameToolbar.visibility = View.GONE
                binding.RRTop.liveTeam2ScoreToolbar.visibility = View.GONE
            }
        }
    }
    private fun createFloatingWidget() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(this)) {
            startActivity(Intent(this, ActivityDrawPermissionDemo::class.java))
        } else {
            if (SharedHelper.getBoolKey(this, Constants.isShowInterstitialAdsOnPin)){
                val bottomSheet = DialogPinMatchTimerFree().newInstance(matchID, status, innings)
                bottomSheet.show(supportFragmentManager, "ModalBottomSheet")
            } else {
                startFloatingWidgetService()
            }
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private fun askPermission() {
        val intent = Intent(
            Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
            Uri.parse("package:$packageName")
        )
        startActivityForResult(intent, 2084)
    }
    private fun startFloatingWidgetService() {
        val intent = Intent(this@ActivityLiveMatch, FloatingScoreWidgetService::class.java)
        intent.putExtra("matchID", matchID)
        intent.putExtra("status", status)
        intent.putExtra("innings", innings)
        this.startService(intent)
        this.moveTaskToBack(true)
    }

    private fun convertDate(startDate: Long): String {
        val sdf = SimpleDateFormat("dd LLL yyyy hh:mm a", Locale.getDefault())
        return sdf.format(Date(startDate))
    }

    @SuppressLint("SetTextI18n")
    override fun onSuccessCommentary(commentary: List<CommentaryModel>?) {

        if (datum.matchStatus == "live" && commentary != null){


            if (commentary.isNotEmpty()){

                if (lastCommentaryID != commentary.first().id && commentary.first().ballType == "ball"){
                    binding.scoreToolbar.liveCurrentBall.text = "Ball"
                }
                lastCommentaryID = commentary.first().id


                binding.scoreToolbar.liveCurrentBall.textSize = 25f
                if (commentary.first().ballType == "summary"){
                    binding.scoreToolbar.liveCurrentBall.text = "Over"
                } else if (commentary.first().ballType == "IS" && datum.matchStatus == "live"){
                    binding.scoreToolbar.liveCurrentBall.text = "Innings Break!"
                    binding.scoreToolbar.liveCurrentBall.textSize = 20f
                } else if (commentary.first().ballType == "extra" && datum.matchStatus == "live" && !datum.winningTeamID.isNullOrEmpty()){
                    binding.scoreToolbar.liveCurrentBall.text = "Finished!"
                } else if (datum.matchStatus == "live" && datum.statusMessage.toString().contains("Stumps")){
                    binding.scoreToolbar.liveCurrentBall.text = "Stumps!"
                } else if (datum.matchStatus == "live" && datum.statusMessage.toString().contains("Innings Break")){
                    binding.scoreToolbar.liveCurrentBall.text = "Innings Break!"
                    binding.scoreToolbar.liveCurrentBall.textSize = 20f
                } else if (datum.matchStatus == "live" && datum.statusMessage.toString().contains("Drinks Break")){
                    binding.scoreToolbar.liveCurrentBall.text = "Drinks Break!"
                    binding.scoreToolbar.liveCurrentBall.textSize = 20f
                } else if (datum.matchStatus == "live" && datum.statusMessage.toString().contains("Tea Break")){
                    binding.scoreToolbar.liveCurrentBall.text = "Tea Break!"
                    binding.scoreToolbar.liveCurrentBall.textSize = 20f
                } else if (datum.matchStatus == "live" && datum.statusMessage.toString().contains("Lunch Break")){
                    binding.scoreToolbar.liveCurrentBall.text = "Lunch Break!"
                    binding.scoreToolbar.liveCurrentBall.textSize = 20f
               /* } else if (datum.matchStatus == "live" && commentary.first().runs.isNullOrEmpty() && datum.statusMessage.toString().contains("opted")){
                    binding.scoreToolbar.liveCurrentBall.text = datum.statusMessage
                    binding.scoreToolbar.liveCurrentBall.textSize = 18f */
                } else if (commentary.first().ballType == "wicketWidget"){
                    binding.scoreToolbar.liveCurrentBall.text = "Out!"
                } else {
                    var currentLiveLine: String = ""

                    if (commentary.first().type == "wd"){
                        currentLiveLine = "Wide"
                    } else if (commentary.first().type == "lb"){
                        currentLiveLine = "Leg Bye"
                    } else if (commentary.first().type == "nb"){
                        currentLiveLine = "No Ball"
                    } else if (commentary.first().type == "" && commentary.first().runs == "6"){
                        currentLiveLine = "Six"
                    } else if (commentary.first().type == "" && commentary.first().runs == "4"){
                        currentLiveLine = "Four"
                    } else {
                        if (!commentary.first().runs.isNullOrEmpty()){
                            currentLiveLine = commentary.first().runs + " Run"
                        } else if (commentary.first().runs.isNullOrEmpty() && commentary.first().ballType == "extra" && commentary.first().commentary == "... SUPER FIVE ...") {
                            currentLiveLine = "SUPER FIVE!"
                            binding.scoreToolbar.liveCurrentBall.textSize = 20f
                        } else if (commentary.first().runs.isNullOrEmpty() && commentary.first().ballType == "extra") {
                            currentLiveLine = "Starting.."
                            binding.scoreToolbar.liveCurrentBall.textSize = 20f
                        }
                    }

                    val handler = Handler(Looper.getMainLooper())
                    handler.postDelayed({
                        binding.scoreToolbar.liveCurrentBall.text = currentLiveLine
                    }, 2000)
                }



            }
        }


        if (!commentary.isNullOrEmpty()){
            fragmentMatchLive.setCommentary(commentary, matchOverType)
        }
    }

    override fun onSuccessInfo(details: MatchDetailsModel?) {
        if (details != null){
            fragmentMatchDetails.setData(details)
        }
    }

    override fun onSuccessScoreCard(list: MutableList<ScorecardModel>?) {
        if (!list.isNullOrEmpty()){
            fragmentMatchScorecard.setScorecard(list)
        }
    }

    override fun onSuccessGraph(graph: GraphModel?) {
        if (graph != null){
            fragmentMatchGraph.setGraph(graph)
        }
    }


    inner class MyFragmentStateAdapter(
        fragmentActivity: FragmentActivity,
        private val fragmentList: MutableList<Fragment>?
    ) :
        FragmentStateAdapter(fragmentActivity) {
        override fun createFragment(position: Int): Fragment {
            return fragmentList!![position]
        }

        override fun getItemCount(): Int {
            return fragmentList!!.size
        }

        fun addFragment(fragment: Fragment) {
            fragmentList!!.add(fragment)
            notifyItemInserted(fragmentList!!.size - 1)
        }
    }

    private fun String.capitalized(): String {
        return this.replaceFirstChar {
            if (it.isLowerCase())
                it.titlecase(Locale.getDefault())
            else it.toString()
        }
    }

    fun dominantColor(dominantColor: Int) {
        if (SharedHelper.getNightMode(this) == 1) {
            val color = resources.getColor(R.color.live_match_bg)
            binding.scoreBoardBackground.background =
                GradientDrawable(
                    GradientDrawable.Orientation.TOP_BOTTOM,
                    intArrayOf(ColorUtils.blendARGB(color, dominantColor, 0.15f), color)
                )
        } else {
            binding.scoreBoardBackground.setBackgroundColor(
                ColorUtils.blendARGB(
                    resources.getColor(R.color.live_match_bg), dominantColor, 0.15f
                )
            )
        }
    }

    inner class PaletteAsyncListener(private val arrayList: ArrayList<Int>) : Palette.PaletteAsyncListener {
        private var colorPalette: Int = Int.MIN_VALUE

        override fun onGenerated(palette: Palette?) {
            palette?.let {
                val swatches = it.swatches
                var maxPopulation = Int.MIN_VALUE
                for (swatch in swatches) {
                    val rgb = swatch.rgb
                    val population = swatch.population
                    arrayList.add(colorPalette)
                    if (population > maxPopulation) {
                        colorPalette = rgb
                        maxPopulation = population
                    }
                }
                dominantColor(colorPalette)
            }
        }
    }

    private fun runCommand() {
        handler!!.postDelayed(object : Runnable {
            override fun run() {
                if (status == "live") {
                    presenter.getLiveScorecard(matchID, innings)
                    presenter.getMatchScoreCard(matchID)
                    handler!!.postDelayed(this, delay.toLong())
                }
            }
        }, delay.toLong())
    }

    override fun onResume() {
        super.onResume()
        presenter.getLiveScorecard(matchID, innings)
        presenter.getMatchScoreCard(matchID)
        presenter.getMatchInfo(matchID)
        presenter.getMatchGraph(matchID)
        runCommand()
    }

    public override fun onPause() {
        super.onPause()
        handler!!.removeCallbacksAndMessages(null)
    }

    public override fun onDestroy() {
        super.onDestroy()
        handler!!.removeCallbacksAndMessages(null)

        if (interstitialAdManager != null){
            interstitialAdManager?.destroyAd()
        }
    }
}