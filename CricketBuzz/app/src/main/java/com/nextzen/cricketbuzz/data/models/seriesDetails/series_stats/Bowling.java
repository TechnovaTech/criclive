
package com.nextzen.cricketbuzz.data.models.seriesDetails.series_stats;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Bowling {

    @SerializedName("Best_Bowling_Average")
    private List<BestBowlingAverage> mBestBowlingAverage;
    @SerializedName("Best_Bowling_Strike_Rate")
    private List<BestBowlingStrikeRate> mBestBowlingStrikeRate;
    @SerializedName("Best_Economy_Rates")
    private List<BestEconomyRate> mBestEconomyRates;
    @SerializedName("Best_figures")
    private List<BestFigure> mBestFigures;
    @SerializedName("Five_Wicket_Haul")
    private List<FiveWicketHaul> mFiveWicketHaul;
    @SerializedName("Most_Wickets")
    private List<MostWicket> mMostWickets;

    public List<BestBowlingAverage> getBestBowlingAverage() {
        return mBestBowlingAverage;
    }

    public void setBestBowlingAverage(List<BestBowlingAverage> bestBowlingAverage) {
        mBestBowlingAverage = bestBowlingAverage;
    }

    public List<BestBowlingStrikeRate> getBestBowlingStrikeRate() {
        return mBestBowlingStrikeRate;
    }

    public void setBestBowlingStrikeRate(List<BestBowlingStrikeRate> bestBowlingStrikeRate) {
        mBestBowlingStrikeRate = bestBowlingStrikeRate;
    }

    public List<BestEconomyRate> getBestEconomyRates() {
        return mBestEconomyRates;
    }

    public void setBestEconomyRates(List<BestEconomyRate> bestEconomyRates) {
        mBestEconomyRates = bestEconomyRates;
    }

    public List<BestFigure> getBestFigures() {
        return mBestFigures;
    }

    public void setBestFigures(List<BestFigure> bestFigures) {
        mBestFigures = bestFigures;
    }

    public List<FiveWicketHaul> getFiveWicketHaul() {
        return mFiveWicketHaul;
    }

    public void setFiveWicketHaul(List<FiveWicketHaul> fiveWicketHaul) {
        mFiveWicketHaul = fiveWicketHaul;
    }

    public List<MostWicket> getMostWickets() {
        return mMostWickets;
    }

    public void setMostWickets(List<MostWicket> mostWickets) {
        mMostWickets = mostWickets;
    }

}
