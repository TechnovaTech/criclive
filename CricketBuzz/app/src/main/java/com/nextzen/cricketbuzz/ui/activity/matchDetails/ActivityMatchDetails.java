/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/13/24, 11:31 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/13/24, 11:31 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.activity.matchDetails;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;

import com.nextzen.cricketbuzz.R;
import com.nextzen.cricketbuzz.base.BaseActivity;
import com.nextzen.cricketbuzz.data.models.matchDetails.commentary.CommentaryModel;
import com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel.MatchDetailsModel;
import com.nextzen.cricketbuzz.data.models.matchDetails.graph.GraphModel;
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.Datum;
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.MatchLiveModel;
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.MiniScoreCard;
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.TeamScore;
import com.nextzen.cricketbuzz.data.models.matchDetails.scorecard.ScorecardModel;
import com.nextzen.cricketbuzz.databinding.ActivityLiveMatchBinding;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class ActivityMatchDetails extends BaseActivity<ActivityLiveMatchBinding> implements MatchDetailsIView {


    private final MatchDetailsPresenter<MatchDetailsIView> presenter = new MatchDetailsPresenter<>();

    String matchID;
    String status = "";
    String innings = "0";
    String toolbarTitle;
    Handler handler;
    int delay = 5000;
    @Override
    public ActivityLiveMatchBinding getViewBinding() {
        return ActivityLiveMatchBinding.inflate(getLayoutInflater());
    }

    @Override
    public void initView() {
        setStatusBarTransparent();
        presenter.attachView(this);
        handler = new Handler();
        Intent intent = getIntent();
        Bundle bundle = intent.getExtras();
        if(bundle != null){
            matchID = bundle.getString("matchID");
        }

    }

    @Override
    public void onSuccessLive(MatchLiveModel liveModel) {

        if (liveModel != null){
            MiniScoreCard scoreCard = liveModel.getMiniScoreCard();
            Datum datum = liveModel.getMiniScoreCard().getData().get(0);
            innings = datum.getCurrentinningsNo();
            status = datum.getMatchStatus();
            List<TeamScore> homeScore = datum.getMatchScore().get(0).getTeamScore();
            List<TeamScore> awayScore = datum.getMatchScore().get(1).getTeamScore();



            if (Objects.equals(datum.getMatchStatus(), "live")){
                binding.scoreToolbar.liveMatchView.setVisibility(View.VISIBLE);
                binding.scoreToolbar.liveUpcomingMatchView.setVisibility(View.GONE);
                binding.scoreToolbar.liveFinishedMatchView.setVisibility(View.GONE);

              //  if (datum.getMatchScore().stream().filter())

                if (Objects.equals(datum.getCurrentInningteamID(), datum.getHomeTeamID())){
                    binding.scoreToolbar.liveShortTeam1.setText(datum.getMatchScore().get(0).getTeamShortName());
                  //  binding.scoreToolbar.liveMain1Score.setText(homeScore.get(0).getRunsScored());
                } else if (Objects.equals(datum.getCurrentInningteamID(), datum.getAwayTeamID())) {
                    binding.scoreToolbar.liveShortTeam1.setText(datum.getMatchScore().get(1).getTeamShortName());
                 //   binding.scoreToolbar.liveMain1Score.setText(awayScore.get(0).getRunsScored());
                }


            }


        }

    }
    @SuppressLint("DefaultLocale")
    public void j1() {
        String str;
        String str2 = "";
        String str3;
        try {
            @SuppressLint("SimpleDateFormat")
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(Objects.requireNonNull(simpleDateFormat.parse("N0")));
            long timeInMillis = calendar.getTimeInMillis() - Calendar.getInstance().getTimeInMillis();
            try {
                if (timeInMillis > 0) {
                    long j10 = (timeInMillis / 1000) % 60;
                    long j11 = (timeInMillis / 60000) % 60;
                    long j12 = (timeInMillis / 3600000) % 24;
                    long days = TimeUnit.MILLISECONDS.toDays(timeInMillis);
                    if (days > 1) {
                        str3 = days + " " + "Day";
                    } else if (days == 1 && j12 == 0) {
                        str3 = "1 " + "Day";
                    } else if (days == 1 && j12 == 1) {
                        str3 = "1 " + "Day" + " & 1 " + "hours";
                    } else if (days > 0) {
                        str3 = days + " " + "Day" + " & " + j12 + " " + "hours";
                    } else {
                        if (j12 <= 0 && j11 <= 0 && j10 <= 0) {
                            str3 = "";
                        }
                        str3 = String.format("%02d", j12) + " : " + String.format("%02d", j11) + " : " + String.format("%02d", j10);
                    }
                    d1(str3);
                    return;
                }
                str = "";
                try {
                    d1(str);
                } catch (Exception e10) {
                    d1(str);
                    e10.printStackTrace();
                }
            } catch (Exception e11) {
                str = str2;
            }
        } catch (Exception e12) {
            str = "";
        }
    }

    private void d1(String str) {
        try {
            binding.scoreToolbar.liveMatchStartIn.setText(str);
        } catch (Exception unused) {
        }
    }
    @Override
    public void onSuccessCommentary(List<CommentaryModel> commentary) {

    }

    @Override
    public void onSuccessInfo(MatchDetailsModel details) {

    }

    @Override
    public void onSuccessScoreCard(List<ScorecardModel> list) {

    }

    @Override
    public void onSuccessGraph(GraphModel graph) {

    }


    private void runCommand(){
        handler.postDelayed(new Runnable() {
            public void run() {
                if (status.equals("live")){
                    presenter.getLiveScorecard(matchID, innings);
                    handler.postDelayed(this, delay);
                }
            }
        }, delay);

    }
    @Override
    protected void onResume() {
        super.onResume();
        presenter.getLiveScorecard(matchID, innings);
        runCommand();
    }
    @Override
    public void onPause() {
        super.onPause();
        handler.removeCallbacksAndMessages(null);
    }
    @Override
    public void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }

}
