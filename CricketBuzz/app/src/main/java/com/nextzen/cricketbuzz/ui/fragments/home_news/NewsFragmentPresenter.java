/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/19/24, 11:46 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/19/24, 11:46 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.fragments.home_news;

import com.nextzen.cricketbuzz.base.BasePresenter;
import com.nextzen.cricketbuzz.data.network.APIClient;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class NewsFragmentPresenter <V extends NewsFragmentIView> extends BasePresenter<V> implements NewsFragmentIPresenter<V> {


    @Override
    public void getShortNews(int nextItem, int limit) {
        getCompositeDisposable().add(APIClient
                .getAPIClient()
                .getShortNews(nextItem, limit)
                .subscribeOn(Schedulers.computation())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(getMvpView()::onSuccess, getMvpView()::onError));
    }
    @Override
    public void getNewsDetails(String id) {
        getCompositeDisposable().add(APIClient
                .getAPIClient()
                .getNewsDetails(id)
                .subscribeOn(Schedulers.computation())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(getMvpView()::onSuccessDetails, getMvpView()::onError));
    }
}
