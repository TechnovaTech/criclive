
package com.nextzen.cricketbuzz.data.models.seriesDetails.series_stats;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class MostRuns {

    @SerializedName("player_id")
    private String mPlayerId;
    @SerializedName("player_name")
    private String mPlayerName;
    @SerializedName("runs_scored")
    private String mRunsScored;
    @SerializedName("team_id")
    private String mTeamId;
    @SerializedName("team_name")
    private String mTeamName;
    @SerializedName("team_short_name")
    private String mTeamShortName;

    public String getPlayerId() {
        return mPlayerId;
    }

    public void setPlayerId(String playerId) {
        mPlayerId = playerId;
    }

    public String getPlayerName() {
        return mPlayerName;
    }

    public void setPlayerName(String playerName) {
        mPlayerName = playerName;
    }

    public String getRunsScored() {
        return mRunsScored;
    }

    public void setRunsScored(String runsScored) {
        mRunsScored = runsScored;
    }

    public String getTeamId() {
        return mTeamId;
    }

    public void setTeamId(String teamId) {
        mTeamId = teamId;
    }

    public String getTeamName() {
        return mTeamName;
    }

    public void setTeamName(String teamName) {
        mTeamName = teamName;
    }

    public String getTeamShortName() {
        return mTeamShortName;
    }

    public void setTeamShortName(String teamShortName) {
        mTeamShortName = teamShortName;
    }

}
