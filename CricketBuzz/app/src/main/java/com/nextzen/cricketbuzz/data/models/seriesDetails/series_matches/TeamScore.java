
package com.nextzen.cricketbuzz.data.models.seriesDetails.series_matches;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class TeamScore {

    @SerializedName("battingSide")
    private String mBattingSide;
    @SerializedName("battingTeam")
    private String mBattingTeam;
    @SerializedName("battingTeamShortName")
    private String mBattingTeamShortName;
    @SerializedName("declared")
    private Boolean mDeclared;
    @SerializedName("folowOn")
    private Boolean mFolowOn;
    @SerializedName("inning")
    private Long mInning;
    @SerializedName("inningNumber")
    private String mInningNumber;
    @SerializedName("overs")
    private String mOvers;
    @SerializedName("runRate")
    private String mRunRate;
    @SerializedName("runsScored")
    private String mRunsScored;
    @SerializedName("teamID")
    private String mTeamID;
    @SerializedName("wickets")
    private String mWickets;

    public String getBattingSide() {
        return mBattingSide;
    }

    public void setBattingSide(String battingSide) {
        mBattingSide = battingSide;
    }

    public String getBattingTeam() {
        return mBattingTeam;
    }

    public void setBattingTeam(String battingTeam) {
        mBattingTeam = battingTeam;
    }

    public String getBattingTeamShortName() {
        return mBattingTeamShortName;
    }

    public void setBattingTeamShortName(String battingTeamShortName) {
        mBattingTeamShortName = battingTeamShortName;
    }

    public Boolean getDeclared() {
        return mDeclared;
    }

    public void setDeclared(Boolean declared) {
        mDeclared = declared;
    }

    public Boolean getFolowOn() {
        return mFolowOn;
    }

    public void setFolowOn(Boolean folowOn) {
        mFolowOn = folowOn;
    }

    public Long getInning() {
        return mInning;
    }

    public void setInning(Long inning) {
        mInning = inning;
    }

    public String getInningNumber() {
        return mInningNumber;
    }

    public void setInningNumber(String inningNumber) {
        mInningNumber = inningNumber;
    }

    public String getOvers() {
        return mOvers;
    }

    public void setOvers(String overs) {
        mOvers = overs;
    }

    public String getRunRate() {
        return mRunRate;
    }

    public void setRunRate(String runRate) {
        mRunRate = runRate;
    }

    public String getRunsScored() {
        return mRunsScored;
    }

    public void setRunsScored(String runsScored) {
        mRunsScored = runsScored;
    }

    public String getTeamID() {
        return mTeamID;
    }

    public void setTeamID(String teamID) {
        mTeamID = teamID;
    }

    public String getWickets() {
        return mWickets;
    }

    public void setWickets(String wickets) {
        mWickets = wickets;
    }

}
