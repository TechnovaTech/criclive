/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.ui.activity.PlayerProfile;


import com.nextzen.cricketbuzz.base.BasePresenter;
import com.nextzen.cricketbuzz.data.network.APIClient;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class PlayerProfilePresenter<V extends PlayerProfileIView> extends BasePresenter<V> implements PlayerProfileIPresenter<V> {


    @Override
    public void getPlayerProfile(String playerId) {
        getCompositeDisposable().add(APIClient
                .getAPIClient()
                .getPlayerProfile(playerId)
                .subscribeOn(Schedulers.computation())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(getMvpView()::onSuccess, getMvpView()::onError));
    }

    @Override
    public void getPlayerRecent(String playerId) {
        getCompositeDisposable().add(APIClient
                .getAPIClient()
                .getPlayerRecent(playerId)
                .subscribeOn(Schedulers.computation())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(getMvpView()::onSuccessRecent, getMvpView()::onError));
    }
}