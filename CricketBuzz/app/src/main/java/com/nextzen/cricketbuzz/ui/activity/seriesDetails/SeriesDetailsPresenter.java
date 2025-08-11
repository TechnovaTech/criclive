/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.ui.activity.seriesDetails;


import com.nextzen.cricketbuzz.base.BasePresenter;
import com.nextzen.cricketbuzz.data.network.APIClient;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class SeriesDetailsPresenter<V extends SeriesDetailsIView> extends BasePresenter<V> implements SeriesDetailsIPresenter<V> {

    @Override
    public void getSeriesMatches(String id) {
        getCompositeDisposable().add(
                APIClient
                        .getAPIClient()
                        .getSeriesMatches(id)
                        .subscribeOn(Schedulers.computation())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(response -> getMvpView().onSuccessMatches(response),
                                throwable -> getMvpView().onError(throwable)
                        )
        );
    }

    @Override
    public void getSeriesPointsTable(String id) {
        getCompositeDisposable().add(
                APIClient
                        .getAPIClient()
                        .getSeriesPointsTable(id)
                        .subscribeOn(Schedulers.computation())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(response -> getMvpView().onSuccessPointTable(response),
                                throwable -> getMvpView().onError(throwable)
                        )
        );
    }

    @Override
    public void getSeriesTeamSquad(String id) {
        getCompositeDisposable().add(
                APIClient
                        .getAPIClient()
                        .getSeriesTeamSquad(id)
                        .subscribeOn(Schedulers.computation())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(response -> getMvpView().onSuccessTeamSquad(response),
                                throwable -> getMvpView().onError(throwable)
                        )
        );
    }

    @Override
    public void getSeriesStats(String id) {
        getCompositeDisposable().add(
                APIClient
                        .getAPIClient()
                        .getSeriesStats(id)
                        .subscribeOn(Schedulers.computation())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(response -> getMvpView().onSuccessStats(response),
                                throwable -> getMvpView().onError(throwable)
                        )
        );
    }
}