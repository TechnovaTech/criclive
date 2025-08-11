
package com.nextzen.cricketbuzz.data.models.ranking.womenRanking;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Rank {

    @SerializedName("playerID")
    private String mPlayerID;
    @SerializedName("playerName")
    private String mPlayerName;
    @SerializedName("Points")
    private String mPoints;
    @SerializedName("position")
    private Long mPosition;
    @SerializedName("teamID")
    private String mTeamID;
    @SerializedName("teamName")
    private String mTeamName;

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

    public String getPoints() {
        return mPoints;
    }

    public void setPoints(String points) {
        mPoints = points;
    }

    public Long getPosition() {
        return mPosition;
    }

    public void setPosition(Long position) {
        mPosition = position;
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

}
