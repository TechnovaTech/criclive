
package com.nextzen.cricketbuzz.data.models.matchDetails.scorecard;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Substitute {

    @SerializedName("playerInID")
    private String mPlayerInID;
    @SerializedName("playerInName")
    private String mPlayerInName;
    @SerializedName("playerOutID")
    private String mPlayerOutID;
    @SerializedName("playerOutName")
    private String mPlayerOutName;
    @SerializedName("teamID")
    private String mTeamID;

    public String getPlayerInID() {
        return mPlayerInID;
    }

    public void setPlayerInID(String playerInID) {
        mPlayerInID = playerInID;
    }

    public String getPlayerInName() {
        return mPlayerInName;
    }

    public void setPlayerInName(String playerInName) {
        mPlayerInName = playerInName;
    }

    public String getPlayerOutID() {
        return mPlayerOutID;
    }

    public void setPlayerOutID(String playerOutID) {
        mPlayerOutID = playerOutID;
    }

    public String getPlayerOutName() {
        return mPlayerOutName;
    }

    public void setPlayerOutName(String playerOutName) {
        mPlayerOutName = playerOutName;
    }

    public String getTeamID() {
        return mTeamID;
    }

    public void setTeamID(String teamID) {
        mTeamID = teamID;
    }

}
