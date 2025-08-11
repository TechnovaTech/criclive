/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.ui.activity.RankingActivity;


import com.nextzen.cricketbuzz.base.BasePresenter;
import com.nextzen.cricketbuzz.data.network.APIClient;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class RankingPresenter<V extends RankingIView> extends BasePresenter<V> implements RankingIPresenter<V> {


    @Override
    public void getMenPlayerRanking() {
        getCompositeDisposable().add(APIClient
                .getAPIClient().getMenPlayerRanking()
                .subscribeOn(Schedulers.computation())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(getMvpView()::onSuccess, getMvpView()::onError));
    }
    @Override
    public void getWomenPlayerRanking() {
        getCompositeDisposable().add(APIClient
                .getAPIClient().getWomenPlayerRanking()
                .subscribeOn(Schedulers.computation())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(getMvpView()::onSuccessWomen, getMvpView()::onError));
    }
    @Override
    public void getTeamRanking() {
        getCompositeDisposable().add(APIClient
                .getAPIClient().getTeamRanking()
                .subscribeOn(Schedulers.computation())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(getMvpView()::onSuccessTeam, getMvpView()::onError));
    }
}