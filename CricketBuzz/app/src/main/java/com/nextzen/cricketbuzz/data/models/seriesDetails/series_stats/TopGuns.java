
package com.nextzen.cricketbuzz.data.models.seriesDetails.series_stats;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class TopGuns {

    @SerializedName("Best_figures")
    private BestFigures mBestFigures;
    @SerializedName("Highest_Score")
    private HighestScore mHighestScore;
    @SerializedName("Most_Runs")
    private MostRuns mMostRuns;
    @SerializedName("Most_Wickets")
    private MostWickets mMostWickets;

    public BestFigures getBestFigures() {
        return mBestFigures;
    }

    public void setBestFigures(BestFigures bestFigures) {
        mBestFigures = bestFigures;
    }

    public HighestScore getHighestScore() {
        return mHighestScore;
    }

    public void setHighestScore(HighestScore highestScore) {
        mHighestScore = highestScore;
    }

    public MostRuns getMostRuns() {
        return mMostRuns;
    }

    public void setMostRuns(MostRuns mostRuns) {
        mMostRuns = mostRuns;
    }

    public MostWickets getMostWickets() {
        return mMostWickets;
    }

    public void setMostWickets(MostWickets mostWickets) {
        mMostWickets = mostWickets;
    }

}
