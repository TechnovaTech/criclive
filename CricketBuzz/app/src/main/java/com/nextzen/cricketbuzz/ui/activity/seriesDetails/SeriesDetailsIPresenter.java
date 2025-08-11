/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.ui.activity.seriesDetails;

import com.nextzen.cricketbuzz.base.MvpPresenter;

public interface SeriesDetailsIPresenter<V extends SeriesDetailsIView> extends MvpPresenter<V> {
    void getSeriesMatches(String id);
    void getSeriesPointsTable(String id);
    void getSeriesTeamSquad(String id);
    void getSeriesStats(String id);
}
