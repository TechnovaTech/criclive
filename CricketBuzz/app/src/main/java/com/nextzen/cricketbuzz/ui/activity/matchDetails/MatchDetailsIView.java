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

package com.nextzen.cricketbuzz.ui.activity.matchDetails;


import com.nextzen.cricketbuzz.base.MvpView;
import com.nextzen.cricketbuzz.data.models.matchDetails.commentary.CommentaryModel;
import com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel.MatchDetailsModel;
import com.nextzen.cricketbuzz.data.models.matchDetails.graph.GraphModel;
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.MatchLiveModel;
import com.nextzen.cricketbuzz.data.models.matchDetails.scorecard.ScorecardModel;

import java.util.List;

public interface MatchDetailsIView extends MvpView {

    void onSuccessLive(MatchLiveModel liveModel);
    void onSuccessCommentary(List<CommentaryModel> commentary);
    void onSuccessInfo(MatchDetailsModel details);
    void onSuccessScoreCard(List<ScorecardModel> list);
    void onSuccessGraph(GraphModel graph);

    void onError(Throwable e);
}
