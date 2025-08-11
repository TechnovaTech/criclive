
package com.nextzen.cricketbuzz.data.models.seriesDetails.series_matches;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class TeamsWinProbability {

    @SerializedName("awayTeamPercentage")
    private String mAwayTeamPercentage;
    @SerializedName("awayTeamShortName")
    private String mAwayTeamShortName;
    @SerializedName("homeTeamPercentage")
    private String mHomeTeamPercentage;
    @SerializedName("homeTeamShortName")
    private String mHomeTeamShortName;
    @SerializedName("tiePercentage")
    private String mTiePercentage;

    public String getAwayTeamPercentage() {
        return mAwayTeamPercentage;
    }

    public void setAwayTeamPercentage(String awayTeamPercentage) {
        mAwayTeamPercentage = awayTeamPercentage;
    }

    public String getAwayTeamShortName() {
        return mAwayTeamShortName;
    }

    public void setAwayTeamShortName(String awayTeamShortName) {
        mAwayTeamShortName = awayTeamShortName;
    }

    public String getHomeTeamPercentage() {
        return mHomeTeamPercentage;
    }

    public void setHomeTeamPercentage(String homeTeamPercentage) {
        mHomeTeamPercentage = homeTeamPercentage;
    }

    public String getHomeTeamShortName() {
        return mHomeTeamShortName;
    }

    public void setHomeTeamShortName(String homeTeamShortName) {
        mHomeTeamShortName = homeTeamShortName;
    }

    public String getTiePercentage() {
        return mTiePercentage;
    }

    public void setTiePercentage(String tiePercentage) {
        mTiePercentage = tiePercentage;
    }

}
