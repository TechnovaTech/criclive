
package com.nextzen.cricketbuzz.data.models.matchDetails.liveModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Bowling {

    @SerializedName("economy")
    private String mEconomy;
    @SerializedName("maiden")
    private String mMaiden;
    @SerializedName("matchID")
    private String mMatchID;
    @SerializedName("overs")
    private String mOvers;
    @SerializedName("playerFeedID")
    private Object mPlayerFeedID;
    @SerializedName("playerID")
    private String mPlayerID;
    @SerializedName("playerName")
    private String mPlayerName;
    @SerializedName("playerTeam")
    private String mPlayerTeam;
    @SerializedName("RunsConceeded")
    private String mRunsConceeded;
    @SerializedName("wickets")
    private String mWickets;

    public String getEconomy() {
        return mEconomy;
    }

    public void setEconomy(String economy) {
        mEconomy = economy;
    }

    public String getMaiden() {
        return mMaiden;
    }

    public void setMaiden(String maiden) {
        mMaiden = maiden;
    }

    public String getMatchID() {
        return mMatchID;
    }

    public void setMatchID(String matchID) {
        mMatchID = matchID;
    }

    public String getOvers() {
        return mOvers;
    }

    public void setOvers(String overs) {
        mOvers = overs;
    }

    public Object getPlayerFeedID() {
        return mPlayerFeedID;
    }

    public void setPlayerFeedID(Object playerFeedID) {
        mPlayerFeedID = playerFeedID;
    }

    public String getPlayerID() {
        return mPlayerID;
    }

    public void setPlayerID(String playerID) {
        mPlayerID = playerID;
    }

    public String getPlayerName() {
        return mPlayerName;
    }

    public void setPlayerName(String playerName) {
        mPlayerName = playerName;
    }

    public String getPlayerTeam() {
        return mPlayerTeam;
    }

    public void setPlayerTeam(String playerTeam) {
        mPlayerTeam = playerTeam;
    }

    public String getRunsConceeded() {
        return mRunsConceeded;
    }

    public void setRunsConceeded(String runsConceeded) {
        mRunsConceeded = runsConceeded;
    }

    public String getWickets() {
        return mWickets;
    }

    public void setWickets(String wickets) {
        mWickets = wickets;
    }

}
