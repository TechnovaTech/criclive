
package com.nextzen.cricketbuzz.data.models.matchDetails.graph;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class GraphModel {

    @SerializedName("runRate")
    private RunRate mRunRate;
    @SerializedName("scoreChart")
    private ScoreChart mScoreChart;
    @SerializedName("wormChart")
    private WormChart mWormChart;

    public RunRate getRunRate() {
        return mRunRate;
    }

    public void setRunRate(RunRate runRate) {
        mRunRate = runRate;
    }

    public ScoreChart getScoreChart() {
        return mScoreChart;
    }

    public void setScoreChart(ScoreChart scoreChart) {
        mScoreChart = scoreChart;
    }

    public WormChart getWormChart() {
        return mWormChart;
    }

    public void setWormChart(WormChart wormChart) {
        mWormChart = wormChart;
    }

}
