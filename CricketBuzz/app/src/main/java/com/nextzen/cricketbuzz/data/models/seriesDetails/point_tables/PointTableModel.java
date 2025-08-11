
package com.nextzen.cricketbuzz.data.models.seriesDetails.point_tables;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class PointTableModel {

    @SerializedName("name")
    private String mName;
    @SerializedName("teams")
    private List<Team> mTeams;

    public String getName() {
        return mName;
    }

    public void setName(String name) {
        mName = name;
    }

    public List<Team> getTeams() {
        return mTeams;
    }

    public void setTeams(List<Team> teams) {
        mTeams = teams;
    }

}
