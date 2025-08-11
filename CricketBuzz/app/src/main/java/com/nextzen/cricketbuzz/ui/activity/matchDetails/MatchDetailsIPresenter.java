/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.ui.activity.matchDetails;

import com.nextzen.cricketbuzz.base.MvpPresenter;
public interface MatchDetailsIPresenter<V extends MatchDetailsIView> extends MvpPresenter<V> {

    void getLiveScorecard(String matchId, String innings);
    void getLiveCommentary(String matchId, String innings, int stamp);
    void getMatchInfo(String matchId);
    void getMatchScoreCard(String matchId);
    void getMatchGraph(String matchId);

}
