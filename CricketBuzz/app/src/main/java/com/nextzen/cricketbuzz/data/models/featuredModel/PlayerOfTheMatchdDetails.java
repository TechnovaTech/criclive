
package com.nextzen.cricketbuzz.data.models.featuredModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class PlayerOfTheMatchdDetails {

    @SerializedName("batsmanTab")
    private Boolean mBatsmanTab;
    @SerializedName("playerID")
    private String mPlayerID;
    @SerializedName("playerTeamID")
    private String mPlayerTeamID;

    public Boolean getBatsmanTab() {
        return mBatsmanTab;
    }

    public void setBatsmanTab(Boolean batsmanTab) {
        mBatsmanTab = batsmanTab;
    }

    public String getPlayerID() {
        return mPlayerID;
    }

    public void setPlayerID(String playerID) {
        mPlayerID = playerID;
    }

    public String getPlayerTeamID() {
        return mPlayerTeamID;
    }

    public void setPlayerTeamID(String playerTeamID) {
        mPlayerTeamID = playerTeamID;
    }

}
