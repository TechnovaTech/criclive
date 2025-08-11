
package com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel;

import com.google.gson.annotations.SerializedName;

import javax.annotation.Generated;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class TeamRecords {

    @SerializedName("awayTeamID")
    private String mAwayTeamID;
    @SerializedName("awayTeamShortName")
    private String mAwayTeamShortName;
    @SerializedName("battingFirst")
    private BattingFirst mBattingFirst;
    @SerializedName("battingSecond")
    private BattingSecond mBattingSecond;
    @SerializedName("homeTeamID")
    private String mHomeTeamID;
    @SerializedName("homeTeamShortName")
    private String mHomeTeamShortName;
    @SerializedName("matchType")
    private String mMatchType;
    @SerializedName("overAllRecord")
    private OverAllRecord mOverAllRecord;

    public String getAwayTeamID() {
        return mAwayTeamID;
    }

    public void setAwayTeamID(String awayTeamID) {
        mAwayTeamID = awayTeamID;
    }

    public String getAwayTeamShortName() {
        return mAwayTeamShortName;
    }

    public void setAwayTeamShortName(String awayTeamShortName) {
        mAwayTeamShortName = awayTeamShortName;
    }

    public BattingFirst getBattingFirst() {
        return mBattingFirst;
    }

    public void setBattingFirst(BattingFirst battingFirst) {
        mBattingFirst = battingFirst;
    }

    public BattingSecond getBattingSecond() {
        return mBattingSecond;
    }

    public void setBattingSecond(BattingSecond battingSecond) {
        mBattingSecond = battingSecond;
    }

    public String getHomeTeamID() {
        return mHomeTeamID;
    }

    public void setHomeTeamID(String homeTeamID) {
        mHomeTeamID = homeTeamID;
    }

    public String getHomeTeamShortName() {
        return mHomeTeamShortName;
    }

    public void setHomeTeamShortName(String homeTeamShortName) {
        mHomeTeamShortName = homeTeamShortName;
    }

    public String getMatchType() {
        return mMatchType;
    }

    public void setMatchType(String matchType) {
        mMatchType = matchType;
    }

    public OverAllRecord getOverAllRecord() {
        return mOverAllRecord;
    }

    public void setOverAllRecord(OverAllRecord overAllRecord) {
        mOverAllRecord = overAllRecord;
    }

}
