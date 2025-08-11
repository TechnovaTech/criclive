/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.ui.activity.matchDetails;


import com.nextzen.cricketbuzz.base.BasePresenter;
import com.nextzen.cricketbuzz.data.network.APIClient;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class MatchDetailsPresenter<V extends MatchDetailsIView> extends BasePresenter<V> implements MatchDetailsIPresenter<V> {


    @Override
    public void getLiveScorecard(String matchId, String innings) {
        getCompositeDisposable().add(APIClient
                .getAPIClient()
                .getLiveScorecard(matchId, innings)
                .subscribeOn(Schedulers.computation())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(getMvpView()::onSuccessLive, getMvpView()::onError));
    }
    @Override
    public void getLiveCommentary(String matchId, String innings, int timestamp) {
        getCompositeDisposable().add(APIClient
                .getAPIClient()
                .getLiveCommentary(matchId, innings, timestamp)
                .subscribeOn(Schedulers.computation())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(getMvpView()::onSuccessCommentary, getMvpView()::onError));
    }
    @Override
    public void getMatchInfo(String matchId) {
        getCompositeDisposable().add(APIClient
                .getAPIClient()
                .getMatchInfo(matchId)
                .subscribeOn(Schedulers.computation())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(getMvpView()::onSuccessInfo, getMvpView()::onError));
    }
    @Override
    public void getMatchScoreCard(String matchId) {
        getCompositeDisposable().add(APIClient
                .getAPIClient()
                .getMatchScoreCard(matchId)
                .subscribeOn(Schedulers.computation())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(getMvpView()::onSuccessScoreCard, getMvpView()::onError));
    }
    @Override
    public void getMatchGraph(String matchId) {
        getCompositeDisposable().add(APIClient
                .getAPIClient()
                .getMatchGraph(matchId)
                .subscribeOn(Schedulers.computation())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(getMvpView()::onSuccessGraph, getMvpView()::onError));
    }
}