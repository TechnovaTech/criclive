
package com.nextzen.cricketbuzz.data.models.matchDetails.liveModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Batting {

    @SerializedName("battingStyle")
    private String mBattingStyle;
    @SerializedName("fours")
    private String mFours;
    @SerializedName("matchID")
    private String mMatchID;
    @SerializedName("playerDismissalInfo")
    private String mPlayerDismissalInfo;
    @SerializedName("playerFeedID")
    private Object mPlayerFeedID;
    @SerializedName("playerID")
    private String mPlayerID;
    @SerializedName("playerMatchBalls")
    private String mPlayerMatchBalls;
    @SerializedName("playerMatchStrikeRate")
    private String mPlayerMatchStrikeRate;
    @SerializedName("playerName")
    private String mPlayerName;
    @SerializedName("playerOnStrike")
    private Boolean mPlayerOnStrike;
    @SerializedName("runs")
    private String mRuns;
    @SerializedName("sixes")
    private String mSixes;

    public String getBattingStyle() {
        return mBattingStyle;
    }

    public void setBattingStyle(String battingStyle) {
        mBattingStyle = battingStyle;
    }

    public String getFours() {
        return mFours;
    }

    public void setFours(String fours) {
        mFours = fours;
    }

    public String getMatchID() {
        return mMatchID;
    }

    public void setMatchID(String matchID) {
        mMatchID = matchID;
    }

    public String getPlayerDismissalInfo() {
        return mPlayerDismissalInfo;
    }

    public void setPlayerDismissalInfo(String playerDismissalInfo) {
        mPlayerDismissalInfo = playerDismissalInfo;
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

    public String getPlayerMatchBalls() {
        return mPlayerMatchBalls;
    }

    public void setPlayerMatchBalls(String playerMatchBalls) {
        mPlayerMatchBalls = playerMatchBalls;
    }

    public String getPlayerMatchStrikeRate() {
        return mPlayerMatchStrikeRate;
    }

    public void setPlayerMatchStrikeRate(String playerMatchStrikeRate) {
        mPlayerMatchStrikeRate = playerMatchStrikeRate;
    }

    public String getPlayerName() {
        return mPlayerName;
    }

    public void setPlayerName(String playerName) {
        mPlayerName = playerName;
    }

    public Boolean getPlayerOnStrike() {
        return mPlayerOnStrike;
    }

    public void setPlayerOnStrike(Boolean playerOnStrike) {
        mPlayerOnStrike = playerOnStrike;
    }

    public String getRuns() {
        return mRuns;
    }

    public void setRuns(String runs) {
        mRuns = runs;
    }

    public String getSixes() {
        return mSixes;
    }

    public void setSixes(String sixes) {
        mSixes = sixes;
    }

}
