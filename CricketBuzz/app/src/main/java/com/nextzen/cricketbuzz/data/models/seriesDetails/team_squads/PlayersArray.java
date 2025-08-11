
package com.nextzen.cricketbuzz.data.models.seriesDetails.team_squads;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class PlayersArray {

    @SerializedName("iscap")
    private Boolean mIscap;
    @SerializedName("iswk")
    private Boolean mIswk;
    @SerializedName("playerID")
    private String mPlayerID;
    @SerializedName("playerName")
    private String mPlayerName;
    @SerializedName("playerRole")
    private String mPlayerRole;

    public Boolean getIscap() {
        return mIscap;
    }

    public void setIscap(Boolean iscap) {
        mIscap = iscap;
    }

    public Boolean getIswk() {
        return mIswk;
    }

    public void setIswk(Boolean iswk) {
        mIswk = iswk;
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

    public String getPlayerRole() {
        return mPlayerRole;
    }

    public void setPlayerRole(String playerRole) {
        mPlayerRole = playerRole;
    }

}
