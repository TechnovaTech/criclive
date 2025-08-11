
package com.nextzen.cricketbuzz.data.models.matchDetails.scorecard;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Fow {

    @SerializedName("isCaptain")
    private Boolean mIsCaptain;
    @SerializedName("isKeeper")
    private Boolean mIsKeeper;
    @SerializedName("order")
    private Long mOrder;
    @SerializedName("over_ball")
    private String mOverBall;
    @SerializedName("playerID")
    private String mPlayerID;
    @SerializedName("playerName")
    private String mPlayerName;
    @SerializedName("runs")
    private String mRuns;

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

    public Long getOrder() {
        return mOrder;
    }

    public void setOrder(Long order) {
        mOrder = order;
    }

    public String getOverBall() {
        return mOverBall;
    }

    public void setOverBall(String overBall) {
        mOverBall = overBall;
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

    public String getRuns() {
        return mRuns;
    }

    public void setRuns(String runs) {
        mRuns = runs;
    }

}
