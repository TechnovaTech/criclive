
package com.nextzen.cricketbuzz.data.models.seriesDetails.series_stats;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class BestFigure {

    @SerializedName("best_bowling_figures")
    private String mBestBowlingFigures;
    @SerializedName("overs")
    private String mOvers;
    @SerializedName("player_id")
    private String mPlayerId;
    @SerializedName("player_name")
    private String mPlayerName;
    @SerializedName("team_id")
    private String mTeamId;
    @SerializedName("team_short_name")
    private String mTeamShortName;
    @SerializedName("vs_team_short_name")
    private String mVsTeamShortName;

    public String getBestBowlingFigures() {
        return mBestBowlingFigures;
    }

    public void setBestBowlingFigures(String bestBowlingFigures) {
        mBestBowlingFigures = bestBowlingFigures;
    }

    public String getOvers() {
        return mOvers;
    }

    public void setOvers(String overs) {
        mOvers = overs;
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

    public String getVsTeamShortName() {
        return mVsTeamShortName;
    }

    public void setVsTeamShortName(String vsTeamShortName) {
        mVsTeamShortName = vsTeamShortName;
    }

}
