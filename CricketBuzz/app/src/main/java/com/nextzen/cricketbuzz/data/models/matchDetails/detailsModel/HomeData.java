
package com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel;

import com.google.gson.annotations.SerializedName;

import javax.annotation.Generated;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class HomeData {

    @SerializedName("avgTeamRuns")
    private String mAvgTeamRuns;
    @SerializedName("avgWickets")
    private String mAvgWickets;
    @SerializedName("highestScore")
    private String mHighestScore;
    @SerializedName("lowestScore")
    private String mLowestScore;
    @SerializedName("teamRuns")
    private String mTeamRuns;
    @SerializedName("totalMatches")
    private String mTotalMatches;
    @SerializedName("wins")
    private String mWins;

    public String getAvgTeamRuns() {
        return mAvgTeamRuns;
    }

    public void setAvgTeamRuns(String avgTeamRuns) {
        mAvgTeamRuns = avgTeamRuns;
    }

    public String getAvgWickets() {
        return mAvgWickets;
    }

    public void setAvgWickets(String avgWickets) {
        mAvgWickets = avgWickets;
    }

    public String getHighestScore() {
        return mHighestScore;
    }

    public void setHighestScore(String highestScore) {
        mHighestScore = highestScore;
    }

    public String getLowestScore() {
        return mLowestScore;
    }

    public void setLowestScore(String lowestScore) {
        mLowestScore = lowestScore;
    }

    public String getTeamRuns() {
        return mTeamRuns;
    }

    public void setTeamRuns(String teamRuns) {
        mTeamRuns = teamRuns;
    }

    public String getTotalMatches() {
        return mTotalMatches;
    }

    public void setTotalMatches(String totalMatches) {
        mTotalMatches = totalMatches;
    }

    public String getWins() {
        return mWins;
    }

    public void setWins(String wins) {
        mWins = wins;
    }

}
