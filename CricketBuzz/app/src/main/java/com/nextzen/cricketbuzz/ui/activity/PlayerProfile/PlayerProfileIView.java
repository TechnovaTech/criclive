/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

/**
 * @Author: Pronab Sen Gupta
 * @Company: Nextzen Limited
 * @Website: www.nextzen.com.bd
 *
 */

package com.nextzen.cricketbuzz.ui.activity.PlayerProfile;


import com.nextzen.cricketbuzz.base.MvpView;
import com.nextzen.cricketbuzz.data.models.player.recentModel.PlayerRecentModel;
import com.nextzen.cricketbuzz.data.models.playerModel.PlayerModel;

public interface PlayerProfileIView extends MvpView {

    void onSuccess(PlayerModel player);
    void onSuccessRecent(PlayerRecentModel playerRecent);
    void onError(Throwable e);
}
