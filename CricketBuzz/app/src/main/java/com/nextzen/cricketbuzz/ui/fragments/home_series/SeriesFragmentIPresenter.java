/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.ui.fragments.home_series;

import com.nextzen.cricketbuzz.base.MvpPresenter;

public interface SeriesFragmentIPresenter<V extends SeriesFragmentIView> extends MvpPresenter<V> {
    void getSeriesListFinished(String status);
    void getSeriesListOngoing(String status);
    void getSeriesListUpcoming(String status);
}
