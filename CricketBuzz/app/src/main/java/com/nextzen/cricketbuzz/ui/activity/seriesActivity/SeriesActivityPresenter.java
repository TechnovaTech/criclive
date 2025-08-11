/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.ui.activity.seriesActivity;


import com.nextzen.cricketbuzz.base.BasePresenter;
import com.nextzen.cricketbuzz.data.network.APIClient;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class SeriesActivityPresenter<V extends SeriesActivityIView> extends BasePresenter<V> implements SeriesActivityIPresenter<V> {

    @Override
    public void getSeries(String filter) {
        getCompositeDisposable().add(
                APIClient.getAPIClient()
                        .getSeries(filter)
                        .subscribeOn(Schedulers.computation())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(response -> getMvpView().onSuccess(response),
                                throwable -> getMvpView().onError(throwable)
                        )
        );
    }
}