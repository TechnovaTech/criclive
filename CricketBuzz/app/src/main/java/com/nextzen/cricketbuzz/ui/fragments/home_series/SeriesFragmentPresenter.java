/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.ui.fragments.home_series;


import com.nextzen.cricketbuzz.base.BasePresenter;
import com.nextzen.cricketbuzz.data.network.APIClient;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class SeriesFragmentPresenter<V extends SeriesFragmentIView> extends BasePresenter<V> implements SeriesFragmentIPresenter<V> {

    @Override
    public void getSeriesListFinished(String filter) {
        getCompositeDisposable().add(
                APIClient
                        .getAPIClient()
                        .getSeriesHome("completed", filter)
                        .subscribeOn(Schedulers.computation())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(response -> getMvpView().onSuccessFinished(response),
                                throwable -> getMvpView().onError(throwable)
                        )
        );
    }
    @Override
    public void getSeriesListOngoing(String filter) {
        getCompositeDisposable().add(
                APIClient
                        .getAPIClient()
                        .getSeriesHome("live", filter)
                        .subscribeOn(Schedulers.computation())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(response -> getMvpView().onSuccessOngoing(response),
                                throwable -> getMvpView().onError(throwable)
                        )
        );
    }
    @Override
    public void getSeriesListUpcoming(String filter) {
        getCompositeDisposable().add(
                APIClient
                        .getAPIClient()
                        .getSeriesHome("upcoming", filter)
                        .subscribeOn(Schedulers.computation())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(response -> getMvpView().onSuccessUpcoming(response),
                                throwable -> getMvpView().onError(throwable)
                        )
        );
    }
}