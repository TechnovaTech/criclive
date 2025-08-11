
package com.nextzen.cricketbuzz.data.models.matchDetails.graph;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Datum {

    @SerializedName("innings")
    private String mInnings;
    @SerializedName("o")
    private String mO;
    @SerializedName("overNumber")
    private Long mOverNumber;
    @SerializedName("r")
    private String mR;
    @SerializedName("runs")
    private Long mRuns;
    @SerializedName("score")
    private String mScore;
    @SerializedName("teamID")
    private String mTeamID;
    @SerializedName("teamShortName")
    private String mTeamShortName;
    @SerializedName("wickets")
    private Integer mWickets;

    public String getInnings() {
        return mInnings;
    }

    public void setInnings(String innings) {
        mInnings = innings;
    }

    public String getO() {
        return mO;
    }

    public void setO(String o) {
        mO = o;
    }

    public Long getOverNumber() {
        return mOverNumber;
    }

    public void setOverNumber(Long overNumber) {
        mOverNumber = overNumber;
    }

    public String getR() {
        return mR;
    }

    public void setR(String r) {
        mR = r;
    }

    public Long getRuns() {
        return mRuns;
    }

    public void setRuns(Long runs) {
        mRuns = runs;
    }

    public String getScore() {
        return mScore;
    }

    public void setScore(String score) {
        mScore = score;
    }

    public String getTeamID() {
        return mTeamID;
    }

    public void setTeamID(String teamID) {
        mTeamID = teamID;
    }

    public String getTeamShortName() {
        return mTeamShortName;
    }

    public void setTeamShortName(String teamShortName) {
        mTeamShortName = teamShortName;
    }

    public Integer getWickets() {
        return mWickets;
    }

    public void setWickets(Integer wickets) {
        mWickets = wickets;
    }

}
