/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.ui.fragments.home_fixtures;

import com.nextzen.cricketbuzz.base.MvpPresenter;

public interface FixturesFragmentIPresenter<V extends FixturesFragmentIView> extends MvpPresenter<V> {
    void getScheduleMatchLive(String type, int page);
    void getScheduleMatchUpcoming(String type, int page);
    void getScheduleMatchFinished(String type, int page);
}
