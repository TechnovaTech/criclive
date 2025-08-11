
package com.nextzen.cricketbuzz.data.models.seriesDetails.series_stats;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class MostDismissal {

    @SerializedName("matches_played")
    private String mMatchesPlayed;
    @SerializedName("most_dismissals")
    private String mMostDismissals;
    @SerializedName("player_id")
    private String mPlayerId;
    @SerializedName("player_name")
    private String mPlayerName;
    @SerializedName("team_id")
    private String mTeamId;
    @SerializedName("team_short_name")
    private String mTeamShortName;

    public String getMatchesPlayed() {
        return mMatchesPlayed;
    }

    public void setMatchesPlayed(String matchesPlayed) {
        mMatchesPlayed = matchesPlayed;
    }

    public String getMostDismissals() {
        return mMostDismissals;
    }

    public void setMostDismissals(String mostDismissals) {
        mMostDismissals = mostDismissals;
    }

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

    public String getTeamId() {
        return mTeamId;
    }

    public void setTeamId(String teamId) {
        mTeamId = teamId;
    }

    public String getTeamShortName() {
        return mTeamShortName;
    }

    public void setTeamShortName(String teamShortName) {
        mTeamShortName = teamShortName;
    }

}
