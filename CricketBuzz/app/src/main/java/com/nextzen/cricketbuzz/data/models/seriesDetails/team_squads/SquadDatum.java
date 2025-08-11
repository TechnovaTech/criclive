
package com.nextzen.cricketbuzz.data.models.seriesDetails.team_squads;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class SquadDatum {

    @SerializedName("name")
    private String mName;
    @SerializedName("squad")
    private List<Squad> mSquad;
    @SerializedName("teamID")
    private String mTeamID;

    public String getName() {
        return mName;
    }

    public void setName(String name) {
        mName = name;
    }

    public List<Squad> getSquad() {
        return mSquad;
    }

    public void setSquad(List<Squad> squad) {
        mSquad = squad;
    }

    public String getTeamID() {
        return mTeamID;
    }

    public void setTeamID(String teamID) {
        mTeamID = teamID;
    }

}
