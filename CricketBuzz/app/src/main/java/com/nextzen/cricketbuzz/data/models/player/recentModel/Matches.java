
package com.nextzen.cricketbuzz.data.models.player.recentModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Matches {

    @SerializedName("awayTeamID")
    private String mAwayTeamID;
    @SerializedName("awayTeamShortName")
    private String mAwayTeamShortName;
    @SerializedName("battingStats")
    private String mBattingStats;
    @SerializedName("bowlingStats")
    private String mBowlingStats;
    @SerializedName("homeTeamID")
    private String mHomeTeamID;
    @SerializedName("homeTeamShortName")
    private String mHomeTeamShortName;
    @SerializedName("matchDate")
    private String mMatchDate;
    @SerializedName("matchID")
    private String mMatchID;
    @SerializedName("matchType")
    private String mMatchType;
    @SerializedName("opposition")
    private String mOpposition;

    public String getAwayTeamID() {
        return mAwayTeamID;
    }

    public void setAwayTeamID(String awayTeamID) {
        mAwayTeamID = awayTeamID;
    }

    public String getAwayTeamShortName() {
        return mAwayTeamShortName;
    }

    public void setAwayTeamShortName(String awayTeamShortName) {
        mAwayTeamShortName = awayTeamShortName;
    }

    public String getBattingStats() {
        return mBattingStats;
    }

    public void setBattingStats(String battingStats) {
        mBattingStats = battingStats;
    }

    public String getBowlingStats() {
        return mBowlingStats;
    }

    public void setBowlingStats(String bowlingStats) {
        mBowlingStats = bowlingStats;
    }

    public String getHomeTeamID() {
        return mHomeTeamID;
    }

    public void setHomeTeamID(String homeTeamID) {
        mHomeTeamID = homeTeamID;
    }

    public String getHomeTeamShortName() {
        return mHomeTeamShortName;
    }

    public void setHomeTeamShortName(String homeTeamShortName) {
        mHomeTeamShortName = homeTeamShortName;
    }

    public String getMatchDate() {
        return mMatchDate;
    }

    public void setMatchDate(String matchDate) {
        mMatchDate = matchDate;
    }

    public String getMatchID() {
        return mMatchID;
    }

    public void setMatchID(String matchID) {
        mMatchID = matchID;
    }

    public String getMatchType() {
        return mMatchType;
    }

    public void setMatchType(String matchType) {
        mMatchType = matchType;
    }

    public String getOpposition() {
        return mOpposition;
    }

    public void setOpposition(String opposition) {
        mOpposition = opposition;
    }

}
