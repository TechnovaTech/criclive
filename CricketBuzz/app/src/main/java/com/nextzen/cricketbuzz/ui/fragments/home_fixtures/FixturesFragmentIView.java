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

package com.nextzen.cricketbuzz.ui.fragments.home_fixtures;


import com.nextzen.cricketbuzz.base.MvpView;
import com.nextzen.cricketbuzz.data.models.scheduleModel.ScheduleModel;

import java.util.List;

public interface FixturesFragmentIView extends MvpView {

    void onSuccessLive(List<ScheduleModel> list);
    void onSuccessUpcoming(List<ScheduleModel> list);
    void onSuccessFinished(List<ScheduleModel> list);
    void onError(Throwable e);
}
