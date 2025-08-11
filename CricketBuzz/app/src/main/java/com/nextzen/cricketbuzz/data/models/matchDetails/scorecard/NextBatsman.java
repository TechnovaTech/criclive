
package com.nextzen.cricketbuzz.data.models.matchDetails.scorecard;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class NextBatsman {

    @SerializedName("isNotOut")
    private Boolean mIsNotOut;
    @SerializedName("playerBattingNumber")
    private String mPlayerBattingNumber;
    @SerializedName("playerID")
    private String mPlayerID;
    @SerializedName("playerMatchAvg")
    private String mPlayerMatchAvg;
    @SerializedName("playerMatchBalls")
    private String mPlayerMatchBalls;
    @SerializedName("playerMatchFours")
    private String mPlayerMatchFours;
    @SerializedName("playerMatchRuns")
    private String mPlayerMatchRuns;
    @SerializedName("playerMatchSixes")
    private String mPlayerMatchSixes;
    @SerializedName("playerMatchStrikeRate")
    private String mPlayerMatchStrikeRate;
    @SerializedName("playerName")
    private String mPlayerName;
    @SerializedName("playerTeam")
    private String mPlayerTeam;
    @SerializedName("zad")
    private Zad mZad;

    public Boolean getIsNotOut() {
        return mIsNotOut;
    }

    public void setIsNotOut(Boolean isNotOut) {
        mIsNotOut = isNotOut;
    }

    public String getPlayerBattingNumber() {
        return mPlayerBattingNumber;
    }

    public void setPlayerBattingNumber(String playerBattingNumber) {
        mPlayerBattingNumber = playerBattingNumber;
    }

    public String getPlayerID() {
        return mPlayerID;
    }

    public void setPlayerID(String playerID) {
        mPlayerID = playerID;
    }

    public String getPlayerMatchAvg() {
        return mPlayerMatchAvg;
    }

    public void setPlayerMatchAvg(String playerMatchAvg) {
        mPlayerMatchAvg = playerMatchAvg;
    }

    public String getPlayerMatchBalls() {
        return mPlayerMatchBalls;
    }

    public void setPlayerMatchBalls(String playerMatchBalls) {
        mPlayerMatchBalls = playerMatchBalls;
    }

    public String getPlayerMatchFours() {
        return mPlayerMatchFours;
    }

    public void setPlayerMatchFours(String playerMatchFours) {
        mPlayerMatchFours = playerMatchFours;
    }

    public String getPlayerMatchRuns() {
        return mPlayerMatchRuns;
    }

    public void setPlayerMatchRuns(String playerMatchRuns) {
        mPlayerMatchRuns = playerMatchRuns;
    }

    public String getPlayerMatchSixes() {
        return mPlayerMatchSixes;
    }

    public void setPlayerMatchSixes(String playerMatchSixes) {
        mPlayerMatchSixes = playerMatchSixes;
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

    public String getPlayerTeam() {
        return mPlayerTeam;
    }

    public void setPlayerTeam(String playerTeam) {
        mPlayerTeam = playerTeam;
    }

    public Zad getZad() {
        return mZad;
    }

    public void setZad(Zad zad) {
        mZad = zad;
    }

}
