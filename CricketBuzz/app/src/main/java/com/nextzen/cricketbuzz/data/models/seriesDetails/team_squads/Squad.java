
package com.nextzen.cricketbuzz.data.models.seriesDetails.team_squads;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Squad {

    @SerializedName("matchType")
    private String mMatchType;
    @SerializedName("playersArray")
    private List<PlayersArray> mPlayersArray;

    public String getMatchType() {
        return mMatchType;
    }

    public void setMatchType(String matchType) {
        mMatchType = matchType;
    }

    public List<PlayersArray> getPlayersArray() {
        return mPlayersArray;
    }

    public void setPlayersArray(List<PlayersArray> playersArray) {
        mPlayersArray = playersArray;
    }

}
