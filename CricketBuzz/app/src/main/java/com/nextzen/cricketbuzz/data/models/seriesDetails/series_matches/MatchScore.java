
package com.nextzen.cricketbuzz.data.models.seriesDetails.series_matches;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class MatchScore {

    @SerializedName("teamFullName")
    private String mTeamFullName;
    @SerializedName("teamID")
    private String mTeamID;
    @SerializedName("teamScore")
    private List<TeamScore> mTeamScore;
    @SerializedName("teamShortName")
    private String mTeamShortName;

    public String getTeamFullName() {
        return mTeamFullName;
    }

    public void setTeamFullName(String teamFullName) {
        mTeamFullName = teamFullName;
    }

    public String getTeamID() {
        return mTeamID;
    }

    public void setTeamID(String teamID) {
        mTeamID = teamID;
    }

    public List<TeamScore> getTeamScore() {
        return mTeamScore;
    }

    public void setTeamScore(List<TeamScore> teamScore) {
        mTeamScore = teamScore;
    }

    public String getTeamShortName() {
        return mTeamShortName;
    }

    public void setTeamShortName(String teamShortName) {
        mTeamShortName = teamShortName;
    }

}
