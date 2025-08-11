
package com.nextzen.cricketbuzz.data.models.matchDetails.scorecard;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class ScorecardModel {

    @SerializedName("batting")
    private List<Batting> mBatting;
    @SerializedName("battingTeamID")
    private String mBattingTeamID;
    @SerializedName("battingTeamName")
    private String mBattingTeamName;
    @SerializedName("battingTeamShortName")
    private String mBattingTeamShortName;
    @SerializedName("bowling")
    private List<Bowling> mBowling;
    @SerializedName("extras")
    private Extras mExtras;
    @SerializedName("fow")
    private List<Fow> mFow;
    @SerializedName("impactPlayer")
    private List<String> mImpactPlayer;
    @SerializedName("nextBatsmans")
    private List<NextBatsman> mNextBatsmans;
    @SerializedName("overs")
    private Object mOvers;
    @SerializedName("runRate")
    private Object mRunRate;
    @SerializedName("runRateProjection")
    private List<Object> mRunRateProjection;
    @SerializedName("runsScored")
    private Object mRunsScored;
    @SerializedName("Substitutes")
    private List<Substitute> mSubstitutes;
    @SerializedName("total")
    private Total mTotal;
    @SerializedName("wickets")
    private Object mWickets;

    public List<Batting> getBatting() {
        return mBatting;
    }

    public void setBatting(List<Batting> batting) {
        mBatting = batting;
    }

    public String getBattingTeamID() {
        return mBattingTeamID;
    }

    public void setBattingTeamID(String battingTeamID) {
        mBattingTeamID = battingTeamID;
    }

    public String getBattingTeamName() {
        return mBattingTeamName;
    }

    public void setBattingTeamName(String battingTeamName) {
        mBattingTeamName = battingTeamName;
    }

    public String getBattingTeamShortName() {
        return mBattingTeamShortName;
    }

    public void setBattingTeamShortName(String battingTeamShortName) {
        mBattingTeamShortName = battingTeamShortName;
    }

    public List<Bowling> getBowling() {
        return mBowling;
    }

    public void setBowling(List<Bowling> bowling) {
        mBowling = bowling;
    }

    public Extras getExtras() {
        return mExtras;
    }

    public void setExtras(Extras extras) {
        mExtras = extras;
    }

    public List<Fow> getFow() {
        return mFow;
    }

    public void setFow(List<Fow> fow) {
        mFow = fow;
    }

    public List<String> getImpactPlayer() {
        return mImpactPlayer;
    }

    public void setImpactPlayer(List<String> impactPlayer) {
        mImpactPlayer = impactPlayer;
    }

    public List<NextBatsman> getNextBatsmans() {
        return mNextBatsmans;
    }

    public void setNextBatsmans(List<NextBatsman> nextBatsmans) {
        mNextBatsmans = nextBatsmans;
    }

    public Object getOvers() {
        return mOvers;
    }

    public void setOvers(Object overs) {
        mOvers = overs;
    }

    public Object getRunRate() {
        return mRunRate;
    }

    public void setRunRate(Object runRate) {
        mRunRate = runRate;
    }

    public List<Object> getRunRateProjection() {
        return mRunRateProjection;
    }

    public void setRunRateProjection(List<Object> runRateProjection) {
        mRunRateProjection = runRateProjection;
    }

    public Object getRunsScored() {
        return mRunsScored;
    }

    public void setRunsScored(Object runsScored) {
        mRunsScored = runsScored;
    }

    public List<Substitute> getSubstitutes() {
        return mSubstitutes;
    }

    public void setSubstitutes(List<Substitute> substitutes) {
        mSubstitutes = substitutes;
    }

    public Total getTotal() {
        return mTotal;
    }

    public void setTotal(Total total) {
        mTotal = total;
    }

    public Object getWickets() {
        return mWickets;
    }

    public void setWickets(Object wickets) {
        mWickets = wickets;
    }

}
