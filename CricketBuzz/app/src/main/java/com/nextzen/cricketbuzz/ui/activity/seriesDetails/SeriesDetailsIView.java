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

package com.nextzen.cricketbuzz.ui.activity.seriesDetails;

import com.nextzen.cricketbuzz.base.MvpView;
import com.nextzen.cricketbuzz.data.models.seriesDetails.point_tables.PointTableModel;
import com.nextzen.cricketbuzz.data.models.seriesDetails.series_matches.SeriesMatchModel;
import com.nextzen.cricketbuzz.data.models.seriesDetails.series_stats.SeriesStatsModel;
import com.nextzen.cricketbuzz.data.models.seriesDetails.team_squads.TeamSquadModel;

import java.util.List;

public interface SeriesDetailsIView extends MvpView {

    void onSuccessMatches(List<SeriesMatchModel> list);
    void onSuccessPointTable(List<PointTableModel> list);
    void onSuccessTeamSquad(TeamSquadModel list);
    void onSuccessStats(SeriesStatsModel statsModel);
    void onError(Throwable e);
}
