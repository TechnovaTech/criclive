
package com.nextzen.cricketbuzz.data.models.ranking.teamRanking;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Women {

    @SerializedName("team")
    private Team mTeam;

    public Team getTeam() {
        return mTeam;
    }

    public void setTeam(Team team) {
        mTeam = team;
    }

}
