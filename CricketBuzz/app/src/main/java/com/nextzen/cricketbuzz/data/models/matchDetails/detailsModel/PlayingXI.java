
package com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class PlayingXI {

    @SerializedName("captain")
    private Boolean mCaptain;
    @SerializedName("playerClubName")
    private String mPlayerClubName;
    @SerializedName("playerID")
    private String mPlayerID;
    @SerializedName("playerImage")
    private String mPlayerImage;
    @SerializedName("playerName")
    private String mPlayerName;
    @SerializedName("playerRole")
    private String mPlayerRole;

    public Boolean getCaptain() {
        return mCaptain;
    }

    public void setCaptain(Boolean captain) {
        mCaptain = captain;
    }

    public String getPlayerClubName() {
        return mPlayerClubName;
    }

    public void setPlayerClubName(String playerClubName) {
        mPlayerClubName = playerClubName;
    }

    public String getPlayerID() {
        return mPlayerID;
    }

    public void setPlayerID(String playerID) {
        mPlayerID = playerID;
    }

    public String getPlayerImage() {
        return mPlayerImage;
    }

    public void setPlayerImage(String playerImage) {
        mPlayerImage = playerImage;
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
