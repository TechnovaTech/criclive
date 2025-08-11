
package com.nextzen.cricketbuzz.data.models.matchDetails.scorecard;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Batting {

    @SerializedName("battingStyle")
    private String mBattingStyle;
    @SerializedName("isCaptain")
    private Boolean mIsCaptain;
    @SerializedName("isKeeper")
    private Boolean mIsKeeper;
    @SerializedName("isSubstitutePlayer")
    private Boolean mIsSubstitutePlayer;
    @SerializedName("matchID")
    private String mMatchID;
    @SerializedName("playerBattingNumber")
    private String mPlayerBattingNumber;
    @SerializedName("playerDismissalInfo")
    private String mPlayerDismissalInfo;
    @SerializedName("playerHowOut")
    private String mPlayerHowOut;
    @SerializedName("playerID")
    private String mPlayerID;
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
    @SerializedName("playingStatus")
    private Boolean mPlayingStatus;
    @SerializedName("zad")
    private List<Zad> mZad;

    public String getBattingStyle() {
        return mBattingStyle;
    }

    public void setBattingStyle(String battingStyle) {
        mBattingStyle = battingStyle;
    }

    public Boolean getIsCaptain() {
        return mIsCaptain;
    }

    public void setIsCaptain(Boolean isCaptain) {
        mIsCaptain = isCaptain;
    }

    public Boolean getIsKeeper() {
        return mIsKeeper;
    }

    public void setIsKeeper(Boolean isKeeper) {
        mIsKeeper = isKeeper;
    }

    public Boolean getIsSubstitutePlayer() {
        return mIsSubstitutePlayer;
    }

    public void setIsSubstitutePlayer(Boolean isSubstitutePlayer) {
        mIsSubstitutePlayer = isSubstitutePlayer;
    }

    public String getMatchID() {
        return mMatchID;
    }

    public void setMatchID(String matchID) {
        mMatchID = matchID;
    }

    public String getPlayerBattingNumber() {
        return mPlayerBattingNumber;
    }

    public void setPlayerBattingNumber(String playerBattingNumber) {
        mPlayerBattingNumber = playerBattingNumber;
    }

    public String getPlayerDismissalInfo() {
        return mPlayerDismissalInfo;
    }

    public void setPlayerDismissalInfo(String playerDismissalInfo) {
        mPlayerDismissalInfo = playerDismissalInfo;
    }

    public String getPlayerHowOut() {
        return mPlayerHowOut;
    }

    public void setPlayerHowOut(String playerHowOut) {
        mPlayerHowOut = playerHowOut;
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

    public Boolean getPlayingStatus() {
        return mPlayingStatus;
    }

    public void setPlayingStatus(Boolean playingStatus) {
        mPlayingStatus = playingStatus;
    }

    public List<Zad> getZad() {
        return mZad;
    }

    public void setZad(List<Zad> zad) {
        mZad = zad;
    }

}
