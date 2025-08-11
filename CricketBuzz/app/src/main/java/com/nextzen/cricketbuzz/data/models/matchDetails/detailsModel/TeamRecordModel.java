
package com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel;

import com.google.gson.annotations.SerializedName;

import javax.annotation.Generated;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class TeamRecordModel {

    @SerializedName("compType")
    private String mCompType;
    @SerializedName("matchID")
    private String mMatchID;
    @SerializedName("teamRecords")
    private TeamRecords mTeamRecords;

    public String getCompType() {
        return mCompType;
    }

    public void setCompType(String compType) {
        mCompType = compType;
    }

    public String getMatchID() {
        return mMatchID;
    }

    public void setMatchID(String matchID) {
        mMatchID = matchID;
    }

    public TeamRecords getTeamRecords() {
        return mTeamRecords;
    }

    public void setTeamRecords(TeamRecords teamRecords) {
        mTeamRecords = teamRecords;
    }

}
