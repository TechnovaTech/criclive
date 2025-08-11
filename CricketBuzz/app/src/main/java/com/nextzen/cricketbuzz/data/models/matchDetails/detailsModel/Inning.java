
package com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Inning {

    @SerializedName("batting_team")
    private String mBattingTeam;
    @SerializedName("bowling_team")
    private String mBowlingTeam;
    @SerializedName("is_declared")
    private Boolean mIsDeclared;
    @SerializedName("number")
    private String mNumber;
    @SerializedName("overs")
    private String mOvers;
    @SerializedName("total")
    private String mTotal;
    @SerializedName("wickets")
    private String mWickets;

    public String getBattingTeam() {
        return mBattingTeam;
    }

    public void setBattingTeam(String battingTeam) {
        mBattingTeam = battingTeam;
    }

    public String getBowlingTeam() {
        return mBowlingTeam;
    }

    public void setBowlingTeam(String bowlingTeam) {
        mBowlingTeam = bowlingTeam;
    }

    public Boolean getIsDeclared() {
        return mIsDeclared;
    }

    public void setIsDeclared(Boolean isDeclared) {
        mIsDeclared = isDeclared;
    }

    public String getNumber() {
        return mNumber;
    }

    public void setNumber(String number) {
        mNumber = number;
    }

    public String getOvers() {
        return mOvers;
    }

    public void setOvers(String overs) {
        mOvers = overs;
    }

    public String getTotal() {
        return mTotal;
    }

    public void setTotal(String total) {
        mTotal = total;
    }

    public String getWickets() {
        return mWickets;
    }

    public void setWickets(String wickets) {
        mWickets = wickets;
    }

}
