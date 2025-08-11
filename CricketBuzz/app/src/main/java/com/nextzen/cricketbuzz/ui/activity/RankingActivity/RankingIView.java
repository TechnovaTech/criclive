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

package com.nextzen.cricketbuzz.ui.activity.RankingActivity;


import com.nextzen.cricketbuzz.base.MvpView;
import com.nextzen.cricketbuzz.data.models.ranking.menRanking.MenRankingModel;
import com.nextzen.cricketbuzz.data.models.ranking.teamRanking.TeamRankingModel;
import com.nextzen.cricketbuzz.data.models.ranking.womenRanking.WomenRankingModel;

public interface RankingIView extends MvpView {

    void onSuccess(MenRankingModel menRanking);
    void onSuccessWomen(WomenRankingModel womenRanking);
    void onSuccessTeam(TeamRankingModel teamRanking);

    void onError(Throwable e);
}
