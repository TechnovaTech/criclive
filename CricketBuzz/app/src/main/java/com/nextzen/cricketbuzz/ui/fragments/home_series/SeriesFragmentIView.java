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

package com.nextzen.cricketbuzz.ui.fragments.home_series;


import com.nextzen.cricketbuzz.base.MvpView;
import com.nextzen.cricketbuzz.data.models.seriesModel.SeriesModel;

import java.util.List;

public interface SeriesFragmentIView extends MvpView {

    void onSuccessFinished(List<SeriesModel> list);
    void onSuccessOngoing(List<SeriesModel> list);
    void onSuccessUpcoming(List<SeriesModel> list);
    void onError(Throwable e);
}
