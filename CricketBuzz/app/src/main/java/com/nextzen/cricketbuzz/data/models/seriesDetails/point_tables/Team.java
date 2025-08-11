
package com.nextzen.cricketbuzz.data.models.seriesDetails.point_tables;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Team {

    @SerializedName("all")
    private String mAll;
    @SerializedName("isQualified")
    private Boolean mIsQualified;
    @SerializedName("lost")
    private String mLost;
    @SerializedName("noResult")
    private String mNoResult;
    @SerializedName("nrr")
    private String mNrr;
    @SerializedName("points")
    private String mPoints;
    @SerializedName("pos")
    private Long mPos;
    @SerializedName("teamID")
    private String mTeamID;
    @SerializedName("teamName")
    private String mTeamName;
    @SerializedName("teamShortName")
    private String mTeamShortName;
    @SerializedName("wins")
    private String mWins;

    public String getAll() {
        return mAll;
    }

    public void setAll(String all) {
        mAll = all;
    }

    public Boolean getIsQualified() {
        return mIsQualified;
    }

    public void setIsQualified(Boolean isQualified) {
        mIsQualified = isQualified;
    }

    public String getLost() {
        return mLost;
    }

    public void setLost(String lost) {
        mLost = lost;
    }

    public String getNoResult() {
        return mNoResult;
    }

    public void setNoResult(String noResult) {
        mNoResult = noResult;
    }

    public String getNrr() {
        return mNrr;
    }

    public void setNrr(String nrr) {
        mNrr = nrr;
    }

    public String getPoints() {
        return mPoints;
    }

    public void setPoints(String points) {
        mPoints = points;
    }

    public Long getPos() {
        return mPos;
    }

    public void setPos(Long pos) {
        mPos = pos;
    }

    public String getTeamID() {
        return mTeamID;
    }

    public void setTeamID(String teamID) {
        mTeamID = teamID;
    }

    public String getTeamName() {
        return mTeamName;
    }

    public void setTeamName(String teamName) {
        mTeamName = teamName;
    }

    public String getTeamShortName() {
        return mTeamShortName;
    }

    public void setTeamShortName(String teamShortName) {
        mTeamShortName = teamShortName;
    }

    public String getWins() {
        return mWins;
    }

    public void setWins(String wins) {
        mWins = wins;
    }

}
