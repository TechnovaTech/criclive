/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.ui.activity.PlayerProfile;

import com.nextzen.cricketbuzz.base.MvpPresenter;

public interface PlayerProfileIPresenter<V extends PlayerProfileIView> extends MvpPresenter<V> {
    void getPlayerProfile(String playerId);
    void getPlayerRecent(String playerId);
}
