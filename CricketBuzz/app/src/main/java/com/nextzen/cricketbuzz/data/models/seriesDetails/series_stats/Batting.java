
package com.nextzen.cricketbuzz.data.models.seriesDetails.series_stats;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Batting {

    @SerializedName("Best_Batting_Average")
    private List<BestBattingAverage> mBestBattingAverage;
    @SerializedName("Best_Strike_Rate")
    private List<BestStrikeRate> mBestStrikeRate;
    @SerializedName("Highest_Score")
    private List<HighestScore> mHighestScore;
    @SerializedName("Most_4s")
    private List<Most4> mMost4S;
    @SerializedName("Most_6s")
    private List<Most6> mMost6S;
    @SerializedName("Most_Fifties")
    private List<MostFifty> mMostFifties;
    @SerializedName("Most_Hundreds")
    private List<MostHundred> mMostHundreds;
    @SerializedName("Most_Runs")
    private List<MostRun> mMostRuns;

    public List<BestBattingAverage> getBestBattingAverage() {
        return mBestBattingAverage;
    }

    public void setBestBattingAverage(List<BestBattingAverage> bestBattingAverage) {
        mBestBattingAverage = bestBattingAverage;
    }

    public List<BestStrikeRate> getBestStrikeRate() {
        return mBestStrikeRate;
    }

    public void setBestStrikeRate(List<BestStrikeRate> bestStrikeRate) {
        mBestStrikeRate = bestStrikeRate;
    }

    public List<HighestScore> getHighestScore() {
        return mHighestScore;
    }

    public void setHighestScore(List<HighestScore> highestScore) {
        mHighestScore = highestScore;
    }

    public List<Most4> getMost4S() {
        return mMost4S;
    }

    public void setMost4S(List<Most4> most4S) {
        mMost4S = most4S;
    }

    public List<Most6> getMost6S() {
        return mMost6S;
    }

    public void setMost6S(List<Most6> most6S) {
        mMost6S = most6S;
    }

    public List<MostFifty> getMostFifties() {
        return mMostFifties;
    }

    public void setMostFifties(List<MostFifty> mostFifties) {
        mMostFifties = mostFifties;
    }

    public List<MostHundred> getMostHundreds() {
        return mMostHundreds;
    }

    public void setMostHundreds(List<MostHundred> mostHundreds) {
        mMostHundreds = mostHundreds;
    }

    public List<MostRun> getMostRuns() {
        return mMostRuns;
    }

    public void setMostRuns(List<MostRun> mostRuns) {
        mMostRuns = mostRuns;
    }

}
