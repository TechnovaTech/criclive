/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.ui.fragments.home_fixtures;


import com.nextzen.cricketbuzz.base.BasePresenter;
import com.nextzen.cricketbuzz.data.network.APIClient;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class FixturesFragmentPresenter<V extends FixturesFragmentIView> extends BasePresenter<V> implements FixturesFragmentIPresenter<V> {

    @Override
    public void getScheduleMatchLive(String type, int page) {
        getCompositeDisposable().add(
                APIClient.getAPIClient()
                        .getScheduleMatch(type, "live", page)
                        .subscribeOn(Schedulers.computation())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(response -> {if (getMvpView() != null) {getMvpView().onSuccessLive(response);}},
                                throwable -> {if (getMvpView() != null) {getMvpView().onError(throwable);}})
        );
    }


    @Override
    public void getScheduleMatchUpcoming(String type, int page) {
        getCompositeDisposable().add(
                APIClient.getAPIClient()
                        .getScheduleMatch(type, "upcoming", page)
                        .subscribeOn(Schedulers.computation())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(response -> {if (getMvpView() != null) {getMvpView().onSuccessUpcoming(response);}},
                                throwable -> {if (getMvpView() != null) {getMvpView().onError(throwable);}})
        );
    }


    @Override
    public void getScheduleMatchFinished(String type, int page) {
        getCompositeDisposable().add(
                APIClient.getAPIClient()
                        .getScheduleMatch(type, "completed", page)
                        .subscribeOn(Schedulers.computation())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(response -> {if (getMvpView() != null) {getMvpView().onSuccessFinished(response);}},
                                throwable -> {if (getMvpView() != null) {getMvpView().onError(throwable);}})
        );
    }


}