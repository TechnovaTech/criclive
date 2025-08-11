
package com.nextzen.cricketbuzz.data.models.ranking.teamRanking;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Rank {

    @SerializedName("position")
    private String mPosition;
    @SerializedName("Rating")
    private String mRating;
    @SerializedName("teamID")
    private String mTeamID;
    @SerializedName("teamName")
    private String mTeamName;

    public String getPosition() {
        return mPosition;
    }

    public void setPosition(String position) {
        mPosition = position;
    }

    public String getRating() {
        return mRating;
    }

    public void setRating(String rating) {
        mRating = rating;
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
